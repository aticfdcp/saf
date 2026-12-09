package com.fdcp.saf.dto;

import java.util.List;

import com.fdcp.saf.enums.Estado;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class ResolucionDto {
	@Data
	public static class Request{
		private Long idEntidad;
		private Long idCarpeta;
		private String descriptor;
		private String descripcion;
		private String numero;
		private String prefijo;
		private int hoja;
		private String fecha;
		private String archivo;
		private String fisico;
		private String detalle;
	}
	
	@Data
	public static class Lista{
		private Long idResolucion;
		private String token;
		private String resolucion;
		private String hojaRuta;
		private String fecha;
		private String fechaLiteral;
		private String archivo;
		private String fisico;
		private String entidad;
		private Estado tipo;
		private String tramite;
		private String detalle;
	}
	
	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public static class ResolucionSearchDocument{
		private Long id;

	    private String archivo;
	    private String fecha;
	    private String numero;
	    private Integer gestion;
	    private String prefijo;
	    private Integer hoja;

	    private String descripcion;
	    private String descriptor;
	    private String detalle;
	    private String fisico;
	    private String resolucion;
	    private String hojaRuta;
	    private String entidad;
	    private String token;

	    // Identificación completa para facilitar búsquedas
	    private String numeroCompleto;

	    // Campo auxiliar para buscar números y referencias
	    private String identificadores;
	    
	    private Integer puntuacion;
	    private Integer terminosEncontrados;
	}
	
	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public static class ResolucionSearchResponse {

	    private List<ResolucionSearchDocument> resultados;
	    private long totalResultados;
	    private int pagina;
	    private int limite;
	    private String consulta;
	}

}
