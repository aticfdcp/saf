package com.fdcp.saf.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fdcp.saf.dto.ResolucionDto;
import com.fdcp.saf.enums.Estado;
import com.fdcp.saf.model.ResolucionModel;
import com.fdcp.saf.service.GoogleService;
import com.fdcp.saf.service.ResolucionService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class GoogleServiceImpl implements GoogleService{
	private final ResolucionService resolucionService;
	
	@Transactional
    public ResolucionDto.ResolucionSearchResponse buscar(String consulta) {

		if (consulta == null || consulta.isBlank()) {
	        return respuestaVacia(consulta);
	    }

	    String terminoCompleto = consulta.trim().toLowerCase();

	    List<String> terminos = java.util.Arrays.stream(
	            terminoCompleto.split("[\\s,.;:/-]+"))
	            .filter(t -> !t.isBlank())
	            .distinct()
	            .toList();

	    java.util.Map<Long, ResolucionModel> candidatos =
	            new java.util.LinkedHashMap<>();

	    // Buscar la frase completa
	    resolucionService.buscarPorTermino(terminoCompleto)
	            .forEach(r -> candidatos.put(r.getId(), r));

	    // Buscar cada palabra individualmente
	    for (String termino : terminos) {
	    	resolucionService.buscarPorTermino(termino)
	                .forEach(r -> candidatos.put(r.getId(), r));
	    }

	    List<ResolucionDto.ResolucionSearchDocument> resultados = candidatos.values()
	            .stream()
	            .map(r -> convertirDocumento(r, terminoCompleto, terminos))
	            .filter(r -> r.getPuntuacion() > 0)
	            .sorted(
	                java.util.Comparator
	                    .comparing(ResolucionDto.ResolucionSearchDocument::getPuntuacion)
	                    .reversed()
	                    .thenComparing(
	                    		ResolucionDto.ResolucionSearchDocument::getTerminosEncontrados,
	                        java.util.Comparator.reverseOrder()
	                    )
	            )
	            .toList();

	    return ResolucionDto.ResolucionSearchResponse.builder()
	            .resultados(resultados)
	            .totalResultados(resultados.size())
	            .consulta(consulta)
	            .pagina(0)
	            .limite(resultados.size())
	            .build();
    }

    private ResolucionDto.ResolucionSearchDocument convertirDocumento(ResolucionModel r,String consulta,List<String> terminos) {

    	int puntuacion = 0;
        int encontrados = 0;

        String numero = normalizar(r.getNumero());
        String prefijo = normalizar(r.getPrefijo());
        String gestion = String.valueOf(r.getGestion());

        String descripcion = normalizar(r.getDescripcion());
        String descriptor = normalizar(r.getDescriptor());
        String detalle = normalizar(r.getDetalle());
        String fisico = normalizar(r.getFisico());
        

        String frase = normalizar(consulta);

        if (numero.equals(frase)) puntuacion += 150;
        if (prefijo.equals(frase)) puntuacion += 120;
        if (gestion.equals(frase)) puntuacion += 150;

        if (descripcion.contains(frase)) puntuacion += 100;
        if (descriptor.contains(frase)) puntuacion += 120;
        if (detalle.contains(frase)) puntuacion += 70;
        if (fisico.contains(frase)) puntuacion += 40;

        for (String termino : terminos) {

            boolean encontrado = false;
            String t = normalizar(termino);

            if (numero.contains(t)) {
                puntuacion += 60;
                encontrado = true;
            }

            if (prefijo.contains(t)) {
                puntuacion += 50;
                encontrado = true;
            }

            if (gestion.equals(t)) {
                puntuacion += 60;
                encontrado = true;
            }

            if (descriptor.contains(t)) {
                puntuacion += 30;
                encontrado = true;
            }

            if (descripcion.contains(t)) {
                puntuacion += 25;
                encontrado = true;
            }

            if (detalle.contains(t)) {
                puntuacion += 15;
                encontrado = true;
            }

            if (fisico.contains(t)) {
                puntuacion += 8;
                encontrado = true;
            }

            if (encontrado) encontrados++;
        }

        if (!terminos.isEmpty() && encontrados == terminos.size()) {
            puntuacion += 50;
        }
        String entidad = r.getEntidad().getTipo() == Estado.UNIDAD?"":r.getEntidad().getTipo().toString()+" DE";
        return ResolucionDto.ResolucionSearchDocument.builder()
                .id(r.getId())
                .token(r.getToken())
                .archivo(r.getArchivo())
                .fecha(r.getFecha())
                .entidad(entidad+" "+ r.getEntidad().getNombre())
                .numero(r.getNumero())
                .gestion(r.getGestion())
                .prefijo(r.getPrefijo())
                .hoja(r.getHoja())
                .descripcion(r.getDescripcion().toLowerCase())
                .descriptor(r.getDescriptor().toLowerCase())
                .detalle(r.getDetalle().toLowerCase())
                .fisico(r.getFisico())
                .resolucion("RHCF Nº " + r.getNumero() + "/" + r.getGestion())
                .hojaRuta(r.getPrefijo()+"-"+r.getHoja())
                .numeroCompleto(
                        (r.getPrefijo() != null ? r.getPrefijo() + " " : "")
                        + r.getNumero() + "/" + r.getGestion())
                .identificadores(
                        r.getNumero() + " " + r.getGestion() + " " + r.getHoja())
                .puntuacion(puntuacion)
                .terminosEncontrados(encontrados)
                .build();
    }
    
    private String normalizar(String texto) {
        if (texto == null) return "";

        return java.text.Normalizer.normalize(
                texto.toLowerCase(),
                java.text.Normalizer.Form.NFD
        ).replaceAll("\\p{M}", "");
    }

    private ResolucionDto.ResolucionSearchResponse respuestaVacia(String consulta) {
        return ResolucionDto.ResolucionSearchResponse.builder()
                .resultados(List.of())
                .totalResultados(0)
                .consulta(consulta)
                .pagina(0)
                .limite(10)
                .build();
    }

}
