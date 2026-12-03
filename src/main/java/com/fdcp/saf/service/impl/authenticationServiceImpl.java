package com.fdcp.saf.service.impl;

import java.util.Date;
import java.util.HashMap;

import org.springframework.stereotype.Service;

import com.fdcp.saf.config.Personalizer;
import com.fdcp.saf.dao.UsuarioDao;
import com.fdcp.saf.dto.UserDto;
import com.fdcp.saf.dto.UsuarioDto;
import com.fdcp.saf.enums.Rol;
import com.fdcp.saf.model.UsuarioModel;
import com.fdcp.saf.service.authenticationService;
import com.fdcp.saf.service.jwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class authenticationServiceImpl implements authenticationService{
	
	private final UsuarioDao usuarioDao;
	private final jwtService jwtService;
	private Personalizer personalizer = new Personalizer();
	
	public UsuarioDto.Response login(UsuarioDto.Login request){
		String password ="";
		try {
			password = this.personalizer.getPass(request.getPass());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		UsuarioDto.Response response = new UsuarioDto.Response();
		response.setCorreo("0");
		
		String idp = this.personalizer.normalizer(request.getUser()); 
		
		UsuarioModel usuario = this.usuarioDao.getLogin(request.getUser(), password)
				.orElseGet(()->{
					UsuarioModel nuevo = new UsuarioModel();
					nuevo.setEstado(false);
					return nuevo;
				});
		
		
		if(usuario.getEstado()) {
			response.setIdUsuario(usuario.getId());
			response.setCorreo(usuario.getCorreo());
			response.setNombre(usuario.getNombre());
			
			UserDto user = new UserDto();
			
			user.setUsername(response.getCorreo());
			user.setPassword(password);
			user.setRol(Rol.USER);
			
			var jwt = jwtService.generateToken(user);
			var refresh = jwtService.generateRefreshToken(new HashMap<>(),user);
			
			Date expiration = jwtService.extractExpiration(jwt);

			long expiresAt = expiration.getTime();
			long expiresIn = expiresAt - System.currentTimeMillis();

			response.setToken(jwt);
			response.setRefresh(refresh);
			response.setExpiresAt(expiresAt);
			response.setExpiresIn(expiresIn);
		}
		else {
			response.setNombre("El Usuario NO Existe");
		}
		return response;
	}
}
