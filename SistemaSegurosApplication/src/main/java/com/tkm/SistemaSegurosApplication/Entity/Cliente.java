package com.tkm.SistemaSegurosApplication.Entity;

import java.util.List;

public class Cliente {

    private int id;
    private String nome;
    private String tipo;
    private List<Seguro> seguros;

    public Cliente() {
    }

    public Cliente(int id, String nome, String tipo, List<Seguro> seguros) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.seguros = seguros;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Seguro> getSeguros() {
        return seguros;
    }

    public void setSeguros(List<Seguro> seguros) {
        this.seguros = seguros;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", tipo='" + tipo + '\'' +
                ", seguros=" + seguros +
                '}';
    }
}
