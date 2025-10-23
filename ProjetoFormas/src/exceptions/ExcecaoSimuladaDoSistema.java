package exceptions;

public class ExcecaoSimuladaDoSistema extends RuntimeException {

    public ExcecaoSimuladaDoSistema(String mensagem) {
        super("ERRO INESPERADO DO SISTEMA: " + mensagem);
    }
}