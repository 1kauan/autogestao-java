package autogestao;

import java.time.LocalDate;
import java.util.Objects;

public class Manutencao {
    private final String descricao;
    private final double custo;
    private final LocalDate data;
    private final TipoManutencao tipo;
    // Quilometragem registrada pelo veículo no momento da manutenção.
    private double quilometragemNaManutencao;

    public Manutencao(String descricao, double custo, LocalDate data, TipoManutencao tipo) {
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("A descrição é obrigatória.");
        if (!Double.isFinite(custo) || custo < 0) throw new IllegalArgumentException("O custo deve ser finito e não negativo.");
        this.descricao = descricao;
        this.custo = custo;
        this.data = Objects.requireNonNull(data, "A data é obrigatória.");
        this.tipo = Objects.requireNonNull(tipo, "O tipo é obrigatório.");
    }

    void registrarNaQuilometragem(double km) { this.quilometragemNaManutencao = km; }
    public String getDescricao() { return descricao; }
    public double getCusto() { return custo; }
    public LocalDate getData() { return data; }
    public TipoManutencao getTipo() { return tipo; }
    public double getQuilometragemNaManutencao() { return quilometragemNaManutencao; }
}
