package com.fdcp.saf.dto;

import lombok.Data;

public class UsuarioDto {
	
	@Data
	public static class Login{
		private String user;
		private String pass;	
	}
	
	@Data
	public static class Response{
		private Long idUsuario;
		private String correo;
		private String nombre;
		private String token;
		private String refresh;
		private Long expiresIn;
		private Long expiresAt;
	}

}
