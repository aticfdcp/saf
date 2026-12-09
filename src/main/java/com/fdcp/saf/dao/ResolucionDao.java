package com.fdcp.saf.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdcp.saf.model.ResolucionModel;

public interface ResolucionDao extends JpaRepository<ResolucionModel, Long> {

	@Query(value = "select * from resolucion where gestion=?", nativeQuery = true)
	List<ResolucionModel> findByGestion(int gestion);
	
	@Query(value = "select * from resolucion where numero=? and gestion=?", nativeQuery = true)
	Optional<ResolucionModel> findByNumeroGestion(String numero,int gestion);
	
	@Query(value = "select * from resolucion where token=?", nativeQuery = true)
	Optional<ResolucionModel> findByToken(String token);
	
	@Query(value = """
		    SELECT *
		    FROM resolucion r
		    WHERE
		        LOWER(COALESCE(r.numero, '')) LIKE LOWER(CONCAT('%', :termino, '%'))
		        OR LOWER(COALESCE(r.prefijo, '')) LIKE LOWER(CONCAT('%', :termino, '%'))
		        OR CAST(r.gestion AS CHAR) LIKE CONCAT('%', :termino, '%')
		        OR LOWER(COALESCE(r.descripcion, '')) LIKE LOWER(CONCAT('%', :termino, '%'))
		        OR LOWER(COALESCE(r.descriptor, '')) LIKE LOWER(CONCAT('%', :termino, '%'))
		        OR LOWER(COALESCE(r.detalle, '')) LIKE LOWER(CONCAT('%', :termino, '%'))
		        OR LOWER(COALESCE(r.fisico, '')) LIKE LOWER(CONCAT('%', :termino, '%'))
		    """, nativeQuery = true)
		List<ResolucionModel> buscarPorTermino(@Param("termino") String termino);

}
