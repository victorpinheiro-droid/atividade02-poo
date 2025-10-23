package exceptions;

public class CorInvalidaException extends Exception {

    public CorInvalidaException(String corFornecida) {
        super("Cor inválida fornecida. A cor não pode ser nula ou vazia. Valor recebido: " 
              + (corFornecida == null ? "null" : "'" + corFornecida + "'"));
    }
}