package com.fdcp.saf.dto;

import java.util.List;

import com.fdcp.saf.enums.Estado;
import com.fdcp.saf.model.CarpetaModel;
import com.fdcp.saf.model.TramiteModel;

import lombok.Data;

public class EntidadDto {
	
	@Data
	public static class Response{
		private Long idEntidad;
		private String nombre;
		private String sigla;
		private Estado tipo;
		private String token;
		private List<EntidadDto.Tramite>tramites;
	}
	
	@Data
	public static class Request{
		private String nombre;
		private String sigla;
		private Estado tipo;
	}
	
	@Data
	public static class Tramite{
		private Long idCarpeta;
		private Long idTramite;
		private Long idEntidad;
		private String nombre;
		private String token;
		private Estado tipo;
		private List<EntidadDto.Tramite>carpetas;
	}

}
