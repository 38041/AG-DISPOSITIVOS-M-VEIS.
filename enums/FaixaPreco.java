package enums;

public enum FaixaPreco {

    BASICO(1, 1500.00),
    INTERMEDIARIO(2, 3500.00),
    PREMIUM(3, 10000.00);

    private final int codigo;
    private final double valorMaximo;

    FaixaPreco(int codigo, double valorMaximo) {
        this.codigo = codigo;
        this.valorMaximo = valorMaximo;
    }

    public double getValorMaximo() {
        return valorMaximo;
    }
    public int getCodigo() {
        return codigo;
    }
}