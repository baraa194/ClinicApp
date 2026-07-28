package com.netpoint.session2.repository;

import com.netpoint.session2.model.Specializtions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpecializationRepo  extends JpaRepository<Specializtions, Long> {
}
