package com.netpoint.session2.repository;

import com.netpoint.session2.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepo extends JpaRepository<Doctor,Long> {
    // get all doctors (iasActive=true,SpecializationsId)

    @Query("select d from Doctor d where d.isActive=:isactive And d.specializtion.id=:id")
  List<Doctor> findallDocsActiveAndspecId( @Param("isactive") Boolean isactive,@Param("id") Long specId);
}
