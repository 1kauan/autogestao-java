package autogestao;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws QuilometragemInvalidaException {
        FrotaService frota = new FrotaService();
        CarroPasseio carro = new CarroPasseio("ABC1D23", "Hatch", 2022, 25_000, 4, TipoCombustivel.FLEX);
        Caminhao caminhao = new Caminhao("XYZ9W87", "Carga 12t", 2021, 80_000, 12, 6);
        frota.cadastrarVeiculo(carro);
        frota.cadastrarVeiculo(caminhao);

        carro.registrarViagem(10_000);
        caminhao.registrarManutencao(new Manutencao("Reparo no sistema de freios", 5_200,
                LocalDate.now(), TipoManutencao.CORRETIVA));

        System.out.printf("Custo operacional do carro: R$ %.2f/km%n", carro.calcularCustoOperacionalPorKm());
        System.out.printf("Custo operacional do caminhão: R$ %.2f/km%n", caminhao.calcularCustoOperacionalPorKm());
        System.out.println("Veículos que precisam de revisão: " + frota.listarVeiculosParaRevisao().stream().map(Veiculo::getPlaca).toList());
        System.out.printf("Manutenções do caminhão: R$ %.2f%n", frota.calcularCustoTotalManutencao("XYZ9W87"));
    }
}
