package autogestao;

public class Caminhao extends Veiculo {
    private final double capacidadeCargaToneladas;
    private final int quantidadeEixos;

    public Caminhao(String placa, String modelo, int ano, double quilometragemInicial,
                    double capacidadeCargaToneladas, int quantidadeEixos) {
        super(placa, modelo, ano, quilometragemInicial);
        if (!Double.isFinite(capacidadeCargaToneladas) || capacidadeCargaToneladas <= 0) throw new IllegalArgumentException("A capacidade de carga deve ser positiva.");
        if (quantidadeEixos <= 0) throw new IllegalArgumentException("A quantidade de eixos deve ser positiva.");
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
        this.quantidadeEixos = quantidadeEixos;
    }

    @Override public boolean precisaRevisao() {
        return getQuilometragemDesdeUltimaPreventiva() >= 15_000 || getSomaCustosCorretivos() > 5_000.00;
    }
    @Override public double calcularCustoOperacionalPorKm() { return 1.20 * (0.15 * quantidadeEixos); }
    public double getCapacidadeCargaToneladas() { return capacidadeCargaToneladas; }
    public int getQuantidadeEixos() { return quantidadeEixos; }
}
