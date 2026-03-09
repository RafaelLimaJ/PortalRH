package com.portalrh.entity;

public class estagiario extends Funcionarios {

    public estagiario(String nome) {
        super(nome);
        this.PodeRegistrar = false;
        this.cargo = "Estagiario";
    }
}
