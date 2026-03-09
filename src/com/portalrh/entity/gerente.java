package com.portalrh.entity;

public class gerente extends Funcionarios {
    public gerente(String nome) {
        super(nome);
        this.PodeRegistrar = false;
        this.cargo = "Gerente";
    }
}