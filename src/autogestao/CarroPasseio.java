package autogestao;

import java.util.Objects;

public class CarroPasseio extends Veiculo {
    private final int quantidadePortas;
    private final TipoCombustivel tipoCombustivel;

    public CarroPasseio(String placa, String modelo, int ano, double quilometragemInicial,
                        int quantidadePortas, TipoCombustivel tipoCombustivel) {
        super(placa, modelo, ano, quilometragemInicial);
        if (quantidadePortas <= 0) throw new IllegalArgumentException("A quantidade de portas deve ser positiva.");
        this.quantidadePortas = quantidadePortas;
        this.tipoCombustivel = Objects.requireNonNull(tipoCombustivel, "O tipo de combustível é obrigatório.");
    }

    @Override public boolean precisaRevisao() { return getQuilometragemDesdeUltimaPreventiva() >= 10_000; }
    @Override public double calcularCustoOperacionalPorKm() {
        return tipoCombustivel == TipoCombustivel.ELETRICO ? 0.20 : 0.45;
    }
    public int getQuantidadePortas() { return quantidadePortas; }
    public TipoCombustivel getTipoCombustivel() { return tipoCombustivel; }
}
