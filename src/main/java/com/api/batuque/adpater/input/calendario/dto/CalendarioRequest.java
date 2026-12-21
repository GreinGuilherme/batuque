package com.api.batuque.adpater.input.calendario.dto;

import com.api.batuque.domain.enums.EventoCalendarioEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CalendarioRequest (

        @NotBlank(message = "O nome do evento é obrigatório")
        @NotNull(message = "O nome do evento é obrigatório")
        @Size(max = 100, message = "Máximo de 100 caracteres")
        String nomeEvento,

        String descricao,

        @NotNull(message = "A data é obrigatório")
        @NotBlank(message = "A data é obrigatório")
        @Pattern(
                regexp = "^\\\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\\\d|3[01])T([01]\\\\d|2[0-3]):[0-5]\\\\d(:[0-5]\\\\d)?$",
                message = "Formato de data inválido. Use o padrão AAAA-MM-DD (ex: 2027-01-30T12:00)."
        )
        LocalDateTime dataEvento,

        @NotEmpty(message = "A playlist deve conter ao menos um ponto")
        @NotNull(message = "O tipo de evento é obrigatório")
        @Valid
        EventoCalendarioEnum tipoEventoCalendario,

        Boolean eventoRecorrenteAnual,
        LocalDateTime dataCriacao) {}
