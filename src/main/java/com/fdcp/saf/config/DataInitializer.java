package com.fdcp.saf.config;

import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fdcp.saf.dao.UsuarioDao;
import com.fdcp.saf.enums.Rol;
import com.fdcp.saf.model.UsuarioModel;

import lombok.Data;

@Data
@Configuration
public class DataInitializer {
	private final UsuarioDao usuarioDAo;
	private Personalizer personalizer = new Personalizer();

    @Bean
    CommandLineRunner initAdmin(UsuarioDao usuario) {
        return args -> {
            if (usuario.getUsuario("admin@umsa.bo").isEmpty()) {
                UsuarioModel admin = new UsuarioModel();
                String token = UUID.randomUUID().toString();
                admin.setEstado(true);
                admin.setNombre("admin");
                admin.setCorreo("admin@umsa.bo");
                admin.setPass(this.personalizer.password("admin"));
                admin.setRol(Rol.ADMIN);
                admin.setToken(token);
        		
        		usuario.save(admin);
                
            }
        };
    }
}