package com.api.batuque.adpater.output.database.calendarioJpa;

import com.api.batuque.adpater.output.database.calendarioJpa.entity.CalendarioEventoEntity;
import com.api.batuque.domain.model.CalendarioEventoFiltro;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class CalendarioEventoSpecifications {
    private CalendarioEventoSpecifications() {}

    public static Specification<CalendarioEventoEntity> comFiltro(CalendarioEventoFiltro filtro) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filtro == null) {
                return cb.conjunction();
            }

            if (filtro.getAno() != null && filtro.getMes() != null) {
                YearMonth anoMes = YearMonth.of(filtro.getAno(), filtro.getMes());
                LocalDate inicio = anoMes.atDay(1);
                LocalDate fim = anoMes.atEndOfMonth();

                Predicate noPeriodo = cb.between(root.get("dataEvento"), inicio, fim);
                Predicate recorrenteNoMes = cb.and(
                        cb.isTrue(root.get("recorrenteAnual")),
                        cb.equal(cb.function("month", Integer.class, root.get("dataEvento")), filtro.getMes())
                );
                predicates.add(cb.or(noPeriodo, recorrenteNoMes));
            } else if (filtro.getAno() != null) {
                LocalDate inicioAno = LocalDate.of(filtro.getAno(), 1, 1);
                LocalDate fimAno = LocalDate.of(filtro.getAno(), 12, 31);

                Predicate noAno = cb.between(root.get("dataEvento"), inicioAno, fimAno);
                Predicate recorrente = cb.isTrue(root.get("recorrenteAnual"));
                predicates.add(cb.or(noAno, recorrente));
            } else if (filtro.getMes() != null) {
                predicates.add(
                        cb.equal(cb.function("month", Integer.class, root.get("dataEvento")), filtro.getMes())
                );
            }

            if (filtro.getTipo() != null) {
                predicates.add(cb.equal(root.get("tipo"), filtro.getTipo()));
            }

            if (filtro.getTitulo() != null && !filtro.getTitulo().isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("nomeEvento")),
                        "%" + filtro.getTitulo().trim().toLowerCase() + "%"
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
