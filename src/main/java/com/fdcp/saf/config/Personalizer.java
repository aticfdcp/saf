package com.fdcp.saf.config;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Locale;

public class Personalizer {

	/**
	 * Normaliza textos: - Convierte a mayúsculas - Elimina espacios en blanco al
	 * inicio y final
	 */
	public String normalizer(String value) {
		return value != null ? value.toUpperCase().trim().replaceAll("\\s+", " ") : null;
	}

	public String normalizerLower(String value) {
		return value != null ? value.toLowerCase().trim().replaceAll("\\s+", "") : null;
	}

	public String normalizerName(String value) {
		return value.trim().toUpperCase();
	}

	private String name(String value) {
		String name = value.trim().replaceAll("\\s+", " ");
		return (name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase());
	}

	/**
	 * 📌 prefijos de codigo
	 */
	public String generatePrefijo(String codigo, int n) {
		codigo = normalizer(codigo);
		return (codigo != null && codigo.length() >= n) ? codigo.substring(0, n) : codigo;
	}

	public String normalizerIdp(String value) {
		return value != null ? value.toUpperCase().trim().replaceAll("\\s+", "") : null;
	}

	/**
	 * funsion de creacion de password
	 * 
	 * @param value dato para contrasena
	 * @return value decodificado
	 * @throws Exception
	 */
	public String password(String value) throws Exception {
		MessageDigest md = MessageDigest.getInstance("SHA-256");
		byte[] digest = md.digest(value.getBytes(StandardCharsets.UTF_8));
		StringBuilder hexString = new StringBuilder();
		for (byte b : digest) {
			hexString.append(String.format("%02x", b));
		}
		return hexString.toString();
	}

	public String getPass(String password) throws Exception {

		MessageDigest md = MessageDigest.getInstance("SHA-256");
		byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));
		StringBuilder hexString = new StringBuilder();
		for (byte b : digest) {
			hexString.append(String.format("%02x", b));
		}
		return hexString.toString();
	}

	public String getNunero(int numero) {
		numero++;
		return String.format("%06d", numero);
	}

	public String getFecha(String fecha) {
		DateTimeFormatter formateador = new DateTimeFormatterBuilder()
				.appendOptional(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
				.appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd")).toFormatter();

		LocalDate fechaBase = LocalDate.parse(fecha, formateador);
		LocalDateTime fechaFinal = fechaBase.atStartOfDay();
		return fechaFinal.toString().split("T")[0];
	}
	
	public String getFechaLiteral (String fechaTexto ) {
		LocalDate fecha = LocalDate.parse(fechaTexto);

        // 2. Definir el patrón de salida y el idioma español
        Locale espanol = new Locale("es", "ES");
        DateTimeFormatter formatoLiteral = DateTimeFormatter.ofPattern("d 'de' MMMM 'del' yyyy", espanol);

        // 3. Aplicar el formato
        String fechaResultado = fecha.format(formatoLiteral);
        
        return fechaResultado;
	}

}
