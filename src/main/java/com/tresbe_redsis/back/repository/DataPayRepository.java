package com.tresbe_redsis.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tresbe_redsis.back.entity.DataPayEntityDTO;

@Repository
public interface DataPayRepository extends JpaRepository<DataPayEntityDTO, Long>{
	
	@Query("SELECT e FROM DataPayEntityDTO e WHERE e.idBcp = :idBcp")
	DataPayEntityDTO getStatusQRById(@Param("idBcp") Integer idBcp);
	
	@Query("SELECT COUNT(e) > 0 FROM DataPayEntityDTO e WHERE e.idBcp = :idBcp")
	boolean findByIdBcp(@Param("idBcp") Integer idBcp);

}
