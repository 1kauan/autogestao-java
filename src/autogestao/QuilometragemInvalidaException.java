package autogestao;

public class QuilometragemInvalidaException extends Exception {
    public QuilometragemInvalidaException(double km) {
        super("A distância da viagem deve ser maior que zero. Valor recebido: " + km);
    }
}
