package com.portalrh.entity;

import java.time.Duration;

public class assistente extends Funcionarios {
    public assistente(String nome) {
        super(nome);
        this.PodeRegistrar = true;
        this.cargo = "Assistente";
        this.horaExtraMax = 3;
    }
}
