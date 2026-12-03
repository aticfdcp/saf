package com.fdcp.saf.dto;

import lombok.Data;

public class TramiteDto {
	
	@Data
	public static class Request{
		private String tipo;
		private Long idEntidad;
	}

}
