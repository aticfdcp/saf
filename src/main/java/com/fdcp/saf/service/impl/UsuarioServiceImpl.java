package com.fdcp.saf.service.impl;

import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.fdcp.saf.config.Personalizer;
import com.fdcp.saf.dao.UsuarioDao;
import com.fdcp.saf.dto.UserDto;
import com.fdcp.saf.dto.UsuarioDto;
import com.fdcp.saf.enums.Rol;
import com.fdcp.saf.model.UsuarioModel;
import com.fdcp.saf.service.UsuarioService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{
	private final UsuarioDao usuarioDao;
	private final ModelMapper modelMapper;
	private Personalizer personalizer = new Personalizer(); 
	
	@Override
	public UserDetailsService userDetailsService() {
		return new UserDetailsService() {
			@Override
			public UserDetails loadUserByUsername(String correo) {
				UserDto user = new UserDto();
				UsuarioModel usuario = usuarioDao.getUsuario(correo)
						.orElseGet(()->{
							UsuarioModel us = new UsuarioModel();
							us.setEstado(false);
							return us;
						});
				if(usuario.getEstado()) {
					user.setUsername(usuario.getCorreo());
					user.setPassword(usuario.getPass());
					user.setRol(Rol.USER);
				}
				return user;
				/*return userRepository.findByEmail(username)
						.orElseThrow(()-> new UsernameNotFoundException("User not Found"));*/
			}
		};
	}
	
	@Transactional
	public UsuarioModel createOrGet(UsuarioDto.Response usuario) throws Exception {
		String password ="";
		String token = UUID.randomUUID().toString();
		try {
			password = this.personalizer.getPass(usuario.getCorreo());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		UsuarioModel nuevo = this.usuarioDao.getUsuario(usuario.getCorreo())
				.orElseGet(()->{
					UsuarioModel n = new UsuarioModel();
					n.setCorreo(usuario.getCorreo());
					n.setNombre(usuario.getNombre());
					n.setRol(Rol.USER);
					return (n);
				});
		nuevo.setPass(password);
		nuevo.setToken(token);
		
		this.usuarioDao.save(nuevo);
		
			return nuevo;
	}

}
