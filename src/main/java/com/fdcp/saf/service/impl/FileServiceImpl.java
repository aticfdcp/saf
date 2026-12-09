package com.fdcp.saf.service.impl;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fdcp.saf.service.FileService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.coobird.thumbnailator.Thumbnails;
import net.coobird.thumbnailator.geometry.Positions;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

	@Value("${app.upload.dir}")
	private String uploadDir;

	@Value("${app.ocr.tessdata-path:./tessdata}")
	private String tessdataPath;

	@Value("${app.ocr.language:spa+eng}")
	private String ocrLanguage;

	@Transactional
	public String createProfile(MultipartFile file) throws IOException {

		if (file.isEmpty())
			throw new RuntimeException("Archivo vacío");

		// 1. Validar tipo y extensión
		String contentType = file.getContentType();
		String extension = "jpg"; // default
		if ("image/png".equals(contentType))
			extension = "png";
		else if (!"image/jpeg".equals(contentType))
			throw new RuntimeException("Tipo no permitido");

		// 2. Definir nombre único para el archivo (será el mismo en todas las carpetas)
		String nombreArchivo = System.currentTimeMillis() + "." + extension;

		// 3. Tamaños a procesar
		int[] anchos = { 800, 200, 100, 50 };

		// 4. Directorio base de usuarios
		Path rutaBase = Paths.get(this.uploadDir).resolve("usuarios");

		for (int ancho : anchos) {
			// Creamos la ruta de la subcarpeta específica: ej. "uploads/usuarios/200"
			Path carpetaDimension = rutaBase.resolve(String.valueOf(ancho));

			// Crear la carpeta si no existe
			if (!Files.exists(carpetaDimension)) {
				Files.createDirectories(carpetaDimension);
			}

			// Definir la ruta completa del archivo final: ej.
			// "uploads/usuarios/200/12345.jpg"
			Path rutaDestino = carpetaDimension.resolve(nombreArchivo);

			// Procesar y guardar con Thumbnailator
			Thumbnails.of(file.getInputStream()).size(ancho, ancho).crop(Positions.CENTER).keepAspectRatio(true)
					.outputFormat(extension).toFile(rutaDestino.toFile());
		}

		// Retornamos solo el nombre del archivo
		return nombreArchivo;
	}
	
	public record ResultadoDocumento(String baseName, String textoPrimeraPagina) {
	}
	
	@Override
	@Transactional
	public ResultadoDocumento createDocument(MultipartFile file) throws IOException {

		if (file.isEmpty())
			throw new RuntimeException("Archivo vacío");

		String contentType = file.getContentType();
		String textoExtraido = "";
		
		String baseName = String.valueOf(System.currentTimeMillis());
		
		Path rutaBase = Paths.get(this.uploadDir).resolve("document");
		
		Path rutaImage = Paths.get(this.uploadDir).resolve("document\\image");
		
		//Path rutaImage = Paths.get(this.uploadDir).resolve("document/image");
		
		int[] anchos = { 1020, 800, 200, 100, 50 };

		if ("application/pdf".equals(contentType)) {
			// =================================================================
			// PIPELINE A: PDF -> Guardar Original -> Convertir a JPG -> Tamaños
			// =================================================================

			// 1. Guardar el PDF original
			Path carpetaPdf = rutaBase.resolve("pdf");
			Files.createDirectories(carpetaPdf);
			Path rutaPdfOriginal = carpetaPdf.resolve(baseName + ".pdf");
			file.transferTo(rutaPdfOriginal.toFile());
			

			// 2. Renderizar la primera página del PDF a BufferedImage
			try (PDDocument document = Loader.loadPDF(rutaPdfOriginal.toFile())) {
				PDFRenderer pdfRenderer = new PDFRenderer(document);
				// Renderiza la página 0 a 300 DPI para buena calidad de conversión
				BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(0, 300);

				// 3. Procesar y guardar en los diferentes tamaños (como JPG)
				procesarYGuardarImagenesPdf(bufferedImage, anchos, baseName, "jpg", rutaImage);
				
				// Intento A: texto embebido en la página 1 (PDFBox usa numeración 1-based en
				// PDFTextStripper)
				
				PDFTextStripper stripper = new PDFTextStripper();
				stripper.setStartPage(1);
				stripper.setEndPage(1);
				textoExtraido = stripper.getText(document);
				
				if (textoExtraido == null || textoExtraido.trim().length() < 10) {
					textoExtraido = extraerTextoConOcr(bufferedImage);
				}
			}

			String textoLimpio = (textoExtraido != null) ? textoExtraido.trim() : "";
			return new ResultadoDocumento(baseName, textoLimpio);

		} else {
			throw new RuntimeException("Tipo de archivo no permitido (Solo PDF)");
		}
	}

	private void procesarYGuardarImagenesPdf(Object source, int[] anchos, String baseName, String extension, Path rutaBase) throws IOException {
	    for (int ancho : anchos) {
	        Path carpetaDimension = rutaBase.resolve(String.valueOf(ancho));
	        Files.createDirectories(carpetaDimension);
	        Path rutaDestino = carpetaDimension.resolve(baseName + "." + extension);

	        var builder = (source instanceof BufferedImage) ? 
	                Thumbnails.of((BufferedImage) source) : Thumbnails.of((InputStream) source);

	        builder.size(ancho, ancho)
	               .keepAspectRatio(true)
	               .outputFormat(extension)
	               .toFile(rutaDestino.toFile());
	    }
	}
	
	private String extraerTextoConOcr(BufferedImage image) {
		try {
			Tesseract tesseract = new Tesseract();
			tesseract.setDatapath(tessdataPath);
			tesseract.setLanguage(ocrLanguage);
			return tesseract.doOCR(image);
		} catch (TesseractException e) {
			throw new RuntimeException("Error al ejecutar OCR en la primera página del PDF", e);
		}
	}

}
