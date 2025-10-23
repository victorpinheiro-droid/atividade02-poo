package exceptions;

public class DimensaoInvalidaException extends Exception {

    public DimensaoInvalidaException(String nomeDimensao, double valor) {
        super("Dimensão inválida. O(a) " + nomeDimensao + " não pode ser menor ou igual a zero. " +
              "Valor fornecido: " + valor);
    }
}