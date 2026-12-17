package com.api.batuque.domain.enums;

import lombok.Getter;

@Getter
public enum EventoCalendarioEnum {

    AVISO(1, "Aviso"),
    ANIVERSARIO(2, "Aniversario"),
    EVENTO(3, "Evento");

    private final int code;
    private final String descrition;

    EventoCalendarioEnum(int code, String descrition) {
        this.code = code;
        this.descrition = descrition;
    }

    public static EventoCalendarioEnum fromCode(int code) {
        for (EventoCalendarioEnum entidade : EventoCalendarioEnum.values()) {
            if (entidade.getCode() == code) {
                return entidade;
            }
        }
        throw new IllegalArgumentException("Código inválido para EventoCalendarioEnum: " + code);
    }

    public static EventoCalendarioEnum fromDescrition(String descrition) {
        for (EventoCalendarioEnum entidade : EventoCalendarioEnum.values()) {
            if (entidade.getDescrition().equals(descrition)) {
                return entidade;
            }
        }
        throw new IllegalArgumentException("Código inválido para EventoCalendarioEnum: " + descrition);
    }
}