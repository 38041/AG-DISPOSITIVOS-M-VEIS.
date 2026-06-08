package app;

import enums.FaixaPreco;
import enums.SistemaOperacional;
import model.Smartphone;


public class Main {

    public static void main(String[] args) {

        Smartphone celular1 = new Smartphone(
                "Samsung",
                "Galaxy S25",
                2025,
                SistemaOperacional.ANDROID,
                FaixaPreco.PREMIUM,
                512,
                4
        );

        Smartphone celular2 = new Smartphone(
                "Apple",
                "iPhone 17",
                2025,
                SistemaOperacional.IOS,
                FaixaPreco.INTERMEDIARIO,
                256,
                2
        );

        System.out.println("========== SMARTPHONE 1 ==========");
        celular1.exibirFicha();
        celular1.inicializar();
        celular1.inicializar(true);
        celular1.desligar();

        System.out.println();

        System.out.println("========== SMARTPHONE 2 ==========");
        celular2.exibirFicha();
        celular2.inicializar();
        celular2.inicializar(false);
        celular2.desligar();

        System.out.println();

        System.out.println("========== COMPARAÇÃO ==========");

        if (celular1.getArmazenamentoGb() >
                celular2.getArmazenamentoGb()) {

            System.out.println(
                    celular1.getModelo()
                    + " possui maior armazenamento."
            );

        } else if (celular2.getArmazenamentoGb() >
                   celular1.getArmazenamentoGb()) {

            System.out.println(
                    celular2.getModelo()
                    + " possui maior armazenamento."
            );

        } else {

            System.out.println(
                    "Os dois smartphones possuem o mesmo armazenamento."
            );
        }
    }
}