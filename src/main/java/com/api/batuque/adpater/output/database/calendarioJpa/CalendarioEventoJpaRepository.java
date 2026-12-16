package com.api.batuque.adpater.output.database.calendarioJpa;

import com.api.batuque.adpater.output.database.calendarioJpa.entity.CalendarioEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CalendarioEventoJpaRepository extends JpaRepository<CalendarioEventoEntity, Long>, JpaSpecificationExecutor<CalendarioEventoEntity> {
}