package com.tkm.SistemaSegurosApplication.Entity;

public class Automovel {

    private String placa;
    private String modelo;
    private double valor;

    public Automovel() {
    }

    public Automovel(String placa, String modelo, double valor) {
        this.placa = placa;
        this.modelo = modelo;
        this.valor = valor;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double calcularRisco()
    {
        return getValor() * 0.02;
    }

    @Override
    public String toString() {
        return "Automovel{" +
                "placa='" + placa + '\'' +
                ", modelo='" + modelo + '\'' +
                ", valor=" + valor +
                '}';
    }
}
