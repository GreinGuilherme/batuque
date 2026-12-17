package com.api.batuque.adpater.output.database.calendarioJpa;

import com.api.batuque.adpater.output.database.calendarioJpa.entity.CalendarioEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CalendarioEventoJpaRepository extends JpaRepository<CalendarioEventoEntity, Long>, JpaSpecificationExecutor<CalendarioEventoEntity> {

    @Query(value = """ 
            SELECT * FROM calendario_evento 
            WHERE (data_evento BETWEEN :inicio AND :fim) 
                OR (recorrente_anual = TRUE AND MONTH(data_evento) = :mes) 
            ORDER BY DAY(data_evento) ASC, id ASC """, nativeQuery = true)
    List<CalendarioEventoEntity> findByMesAno(@Param("inicio") LocalDate inicio,
                                                  @Param("fim") LocalDate fim,
                                                  @Param("mes") int mes );
}