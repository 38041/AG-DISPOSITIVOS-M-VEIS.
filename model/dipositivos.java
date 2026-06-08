package model;

import enums.FaixaPreco;
import enums.SistemaOperacional;

public abstract class Dispositivo {

    private String marca;
    private String modelo;
    private int anoLancamento;

    private SistemaOperacional sistemaOperacional;
    private FaixaPreco faixaPreco;
    
    public Dispositivo(String marca, String modelo, int anoLancamento,
                       SistemaOperacional sistemaOperacional,
                       FaixaPreco faixaPreco) {

        this.marca = marca;
        this.modelo = modelo;
        this.anoLancamento = anoLancamento;
        this.sistemaOperacional = sistemaOperacional;
        this.faixaPreco = faixaPreco;
    }

    public abstract void inicializar();

    public void exibirFicha() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano de lançamento: " + anoLancamento);
        System.out.println("Sistema Operacional: " + sistemaOperacional);
        System.out.println("Faixa de Preço: " + faixaPreco);
    }

    public void desligar() {
        System.out.println("Dispositivo desligado.");
    }

    // Getters

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public SistemaOperacional getSistemaOperacional() {
        return sistemaOperacional;
    }

    public FaixaPreco getFaixaPreco() {
        return faixaPreco;
    }
}