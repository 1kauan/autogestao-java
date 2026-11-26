package autogestao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Veiculo implements Inspecionavel {
    private final String placa;
    private final String modelo;
    private final int ano;
    private double quilometragemAtual;
    private final List<Manutencao> manutencoes = new ArrayList<>();

    protected Veiculo(String placa, String modelo, int ano, double quilometragemInicial) {
        if (placa == null || placa.isBlank()) throw new IllegalArgumentException("A placa não pode ser nula ou vazia.");
        if (modelo == null || modelo.isBlank()) throw new IllegalArgumentException("O modelo é obrigatório.");
        if (ano <= 0) throw new IllegalArgumentException("O ano deve ser positivo.");
        if (!Double.isFinite(quilometragemInicial) || quilometragemInicial < 0) throw new IllegalArgumentException("A quilometragem inicial deve ser válida e não negativa.");
        this.placa = placa.trim().toUpperCase();
        this.modelo = modelo;
        this.ano = ano;
        this.quilometragemAtual = quilometragemInicial;
    }

    public final void registrarViagem(double km) throws QuilometragemInvalidaException {
        if (!Double.isFinite(km) || km <= 0) throw new QuilometragemInvalidaException(km);
        quilometragemAtual += km;
    }

    public final void registrarManutencao(Manutencao manutencao) {
        if (manutencao == null) throw new IllegalArgumentException("A manutenção é obrigatória.");
        manutencao.registrarNaQuilometragem(quilometragemAtual);
        manutencoes.add(manutencao);
    }

    public final double getQuilometragemDesdeUltimaPreventiva() {
        double ultimaPreventiva = 0;
        for (Manutencao m : manutencoes) {
            if (m.getTipo() == TipoManutencao.PREVENTIVA) ultimaPreventiva = m.getQuilometragemNaManutencao();
        }
        return quilometragemAtual - ultimaPreventiva;
    }

    public final double getSomaCustosCorretivos() {
        return manutencoes.stream().filter(m -> m.getTipo() == TipoManutencao.CORRETIVA).mapToDouble(Manutencao::getCusto).sum();
    }

    public final String getPlaca() { return placa; }
    public final String getModelo() { return modelo; }
    public final int getAno() { return ano; }
    public final double getQuilometragemAtual() { return quilometragemAtual; }
    public final List<Manutencao> getManutencoes() { return Collections.unmodifiableList(manutencoes); }
}
