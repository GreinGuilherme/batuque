package com.api.batuque.adpater.output.database.calendarioJpa;

import com.api.batuque.adpater.output.database.calendarioJpa.entity.CalendarioEventoEntity;
import com.api.batuque.adpater.output.database.calendarioJpa.mapper.CalendarioEventoEntityMapper;
import com.api.batuque.domain.model.CalendarioEvento;
import com.api.batuque.domain.model.CalendarioEventoFiltro;
import com.api.batuque.domain.port.output.CalendarioEventoRepositoryOutputPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class CalendarioEventoAdapter implements CalendarioEventoRepositoryOutputPort {

    private final CalendarioEventoJpaRepository calendarioEventoJpaRepository;
    private final CalendarioEventoEntityMapper calendarioEventoEntityMapper;

    @Override
    public CalendarioEvento cadastrarEvento(CalendarioEvento evento) {
        log.info("[SALVAR CALENDARIO] - Iniciando processo para persistir o evento: {}", evento.getNomeEvento());
        CalendarioEventoEntity entity = calendarioEventoEntityMapper.modelToEntity(evento);
        entity.setDataCriacao(LocalDateTime.now());
        CalendarioEventoEntity entitySave = calendarioEventoJpaRepository.save(entity);
        CalendarioEvento calendarioEventoSalvo = calendarioEventoEntityMapper.entityToModel(entitySave);
        log.info("[SALVAR CALENDARIO] - Evento persistido com sucesso!");
        return calendarioEventoSalvo;
    }

    @Override
    public List<CalendarioEvento> buscarPorMesAno(Integer mes, Integer ano) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para persistir o evento filtrado.");
        YearMonth anoMes = YearMonth.of(ano, mes);
        LocalDateTime inicio = anoMes.atDay(1).atStartOfDay();
        LocalDateTime fim = anoMes.plusMonths(1).atDay(1).atStartOfDay();
        List<CalendarioEventoEntity> entitySave = calendarioEventoJpaRepository.findByMesAno(inicio, fim, mes);
        List<CalendarioEvento> calendarioEventoSalvo = entitySave.stream().map(calendarioEventoEntityMapper::entityToModel).toList();
        log.info("[BUSCAR CALENDARIO] - Evento filtrado persistido com sucesso!");
        return calendarioEventoSalvo;
    }

    @Override
    public Optional<CalendarioEvento> buscarPorId(Long id) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para persistir o evento especifico.");
        Optional<CalendarioEventoEntity> entitySave = calendarioEventoJpaRepository.findById(id);
        Optional<CalendarioEvento> calendarioEventoSalvo = entitySave.map(calendarioEventoEntityMapper::entityToModel);
        log.info("[BUSCAR CALENDARIO] - Evento especifico persistido com sucesso!");
        return calendarioEventoSalvo;
    }

    @Override
    public List<CalendarioEvento> buscarPorFiltro(CalendarioEventoFiltro filtro) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para persistir o evento filtrado.");
        Specification<CalendarioEventoEntity> spec = CalendarioEventoSpecifications.comFiltro(filtro);
        List<CalendarioEventoEntity> entitySave = calendarioEventoJpaRepository.findAll(spec);
        List<CalendarioEvento> calendarioEventoSalvo = entitySave.stream().map(calendarioEventoEntityMapper::entityToModel).toList();
        log.info("[BUSCAR CALENDARIO] - Evento filtrado persistido com sucesso!");
        return calendarioEventoSalvo;
    }

    @Override
    public void deletarPorId(Long id) {
        log.info("[DELETAR CALENDARIO] - Iniciando processo para deleção do evento.");
        calendarioEventoJpaRepository.deleteById(id);
        log.info("[DELETAR CALENDARIO] - Evento deletado e persistido!");
    }

    @Override
    public void atualizarCalendario(CalendarioEvento evento) {
        log.info("[ATUALIZAR CALENDARIO] - Iniciando processo para atualizar do evento.");
        CalendarioEventoEntity entity = calendarioEventoEntityMapper.modelToEntity(evento);
        entity.setDataCriacao(LocalDateTime.now());
        calendarioEventoJpaRepository.save(entity);
        log.info("[ATUALIZAR CALENDARIO] - Evento atualizado e persistido!");
    }
}
