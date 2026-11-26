package autogestao;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FrotaService {
    private final Map<String, Veiculo> veiculos = new LinkedHashMap<>();

    public void cadastrarVeiculo(Veiculo veiculo) {
        if (veiculo == null) throw new IllegalArgumentException("O veículo é obrigatório.");
        String placa = veiculo.getPlaca();
        if (veiculos.putIfAbsent(placa, veiculo) != null) throw new IllegalArgumentException("Já existe veículo cadastrado com a placa " + placa + ".");
    }

    public List<Veiculo> listarVeiculosParaRevisao() {
        return veiculos.values().stream().filter(Veiculo::precisaRevisao).toList();
    }

    public double calcularCustoTotalManutencao(String placa) {
        Veiculo veiculo = buscarVeiculo(placa);
        return veiculo.getManutencoes().stream().mapToDouble(Manutencao::getCusto).sum();
    }

    public Veiculo buscarVeiculo(String placa) {
        if (placa == null || placa.isBlank()) throw new IllegalArgumentException("A placa é obrigatória.");
        Veiculo veiculo = veiculos.get(placa.trim().toUpperCase());
        if (veiculo == null) throw new IllegalArgumentException("Veículo não encontrado: " + placa);
        return veiculo;
    }

    public List<Veiculo> listarVeiculos() { return List.copyOf(veiculos.values()); }
}
