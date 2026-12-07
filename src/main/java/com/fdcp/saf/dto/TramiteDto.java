package com.fdcp.saf.dto;

import lombok.Data;

public class TramiteDto {
	
	@Data
	public static class Request{
		private Long idEntidad;
		private Long idTramite;
		private String nombre;
		private String tipo;
		private String detalle;
		private String token;
	}
	
	@Data
	public static class Response{
		private Long idTramite;
		private String nombre;
		private String token;
	}

}
