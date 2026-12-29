package com.api.batuque.adpater.output.database.calendarioJpa;

import com.api.batuque.adpater.output.database.calendarioJpa.entity.CalendarioEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface CalendarioEventoJpaRepository extends JpaRepository<CalendarioEventoEntity, Long>, JpaSpecificationExecutor<CalendarioEventoEntity> {

    @Query(value = """ 
            SELECT * FROM calendario_evento 
            WHERE (data_evento >= :inicio AND data_evento < :fim) 
                OR (recorrente_anual = TRUE AND MONTH(data_evento) = :mes) 
            ORDER BY DAY(data_evento) ASC, TIME(data_evento) ASC, id ASC""", nativeQuery = true)
    List<CalendarioEventoEntity> findByMesAno(@Param("inicio") LocalDateTime inicio,
                                                  @Param("fim") LocalDateTime fim,
                                                  @Param("mes") int mes );
}