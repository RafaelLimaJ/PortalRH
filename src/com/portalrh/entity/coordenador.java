package com.portalrh.entity;

import java.time.Duration;

public class coordenador extends Funcionarios {
    public coordenador(String nome) {
        super(nome);
        this.PodeRegistrar = true;
        this.cargo = "Coordenador";
        this.horaExtraMax = 5;
    }
}
