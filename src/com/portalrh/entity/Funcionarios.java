package com.portalrh.entity;

import java.time.Duration;

public class Funcionarios {
    private static int contadorId = 1;

    public boolean PodeRegistrar;
    private int id;
    private String nome;
    private Duration horastrabalhadas;
    protected String cargo = "Funcionário Genérico";
    public long horaExtraMax;

    public Funcionarios(String nome) {
        this.nome = nome;
        this.id = contadorId;
        contadorId++;
    }
    public String getCargo() {
        return this.cargo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public Duration getHorastrabalhadas() {
        return horastrabalhadas;
    }

    public void setHorastrabalhadas(Duration horastrabalhadas) {
        this.horastrabalhadas = horastrabalhadas;
    }
}