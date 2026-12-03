package com.fdcp.saf.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fdcp.saf.model.TramiteModel;

public interface TramiteDao extends JpaRepository<TramiteModel,Long>{
	
	@Query(value = "select * from tramite where tipo=?",nativeQuery=true)
	Optional<TramiteModel> findByTipo(String tipo);

}
