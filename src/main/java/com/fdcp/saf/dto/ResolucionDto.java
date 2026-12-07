package com.fdcp.saf.dto;

import lombok.Data;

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

}
