package com.portalrh.entity;

import java.time.Duration;

public class analista extends Funcionarios {
    public analista(String nome) {
        super(nome);
        this.PodeRegistrar = true;
        this.cargo = "Analista";
        this.horaExtraMax = 3;
    }
}
