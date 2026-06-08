package model;

import enums.FaixaPreco;
import enums.SistemaOperacional;

public class Smartphone extends Dispositivo {

    private int armazenamentoGb;
    private int qtdCameras;

    public Smartphone(String marca, String modelo, int anoLancamento,
                      SistemaOperacional sistemaOperacional,
                      FaixaPreco faixaPreco,
                      int armazenamentoGb,
                      int qtdCameras) {

        super(marca, modelo, anoLancamento,
              sistemaOperacional, faixaPreco);

        this.armazenamentoGb = armazenamentoGb;
        this.qtdCameras = qtdCameras;
    }

    @Override
    public void inicializar() {
        System.out.println("Smartphone iniciado em modo normal.");
    }

    public void inicializar(boolean modoSeguro) {

        if (modoSeguro) {
            System.out.println("Smartphone iniciado em modo seguro.");
        } else {
            inicializar();
        }
    }

    @Override
    public void exibirFicha() {

        super.exibirFicha();

        System.out.println("Armazenamento: " + armazenamentoGb + " GB");
        System.out.println("Quantidade de câmeras: " + qtdCameras);
    }

    public int getArmazenamentoGb() {
        return armazenamentoGb;
    }

    public int getQtdCameras() {
        return qtdCameras;
    }
}