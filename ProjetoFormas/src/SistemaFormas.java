import model.Circulo;
import model.Forma;
import model.Retangulo;
import exceptions.CorInvalidaException;
import exceptions.DimensaoInvalidaException;
import exceptions.ExcecaoSimuladaDoSistema;

public class SistemaFormas {

    public static void main(String[] args) {

        System.out.println("--- Teste 1: Instanciando Forma Válida (e Asserção) ---");
        try {
            Forma f1 = new Retangulo("Azul", 10.0, 5.0);
            System.out.println("Forma criada: " + f1);
            System.out.println("Área: " + f1.calcularArea());
            System.out.println("Perímetro: " + f1.calcularPerimetro());
            
            f1.verificarAreaPositiva();

        } catch (CorInvalidaException | DimensaoInvalidaException e) {
            System.err.println("Erro inesperado na criação da forma válida: " + e.getMessage());
        }
        System.out.println("------------------------------------------------------\n");


        System.out.println("--- Teste 2: Tratando DimensaoInvalidaException (Checked) ---");
        try {
            System.out.println("Tentando criar Circulo com raio -5...");
            Forma f2 = new Circulo("Vermelho", -5.0);
            System.out.println("Forma criada: " + f2);

        } catch (CorInvalidaException | DimensaoInvalidaException e) {
            System.err.println("ERRO CAPTURADO: " + e.getMessage());

        } finally {
            System.out.println("Tentativa de criação de forma concluída (bloco finally).");
        }
        System.out.println("------------------------------------------------------\n");


        System.out.println("--- Teste 3: Tratando CorInvalidaException (Checked) ---");
        try {
            System.out.println("Tentando criar Retangulo com cor nula...");
            Forma f3 = new Retangulo(null, 5.0, 5.0);
            System.out.println("Forma criada: " + f3);

        } catch (Exception e) {
            System.err.println("ERRO CAPTURADO: " + e.getMessage());

        } finally {
            System.out.println("Tentativa de criação de forma concluída (bloco finally).");
        }
        System.out.println("------------------------------------------------------\n");
        

        System.out.println("--- Teste 4: Tratando ExcecaoSimuladaDoSistema (Unchecked) ---");
        try {
            System.out.println("Simulando uma falha interna do sistema...");
            simularFalha();
            System.out.println("Esta linha não será impressa.");

        } catch (ExcecaoSimuladaDoSistema e) {
            System.err.println("FALHA DE RUNTIME CAPTURADA: " + e.getMessage());
        }
        System.out.println("O programa continua executando após a falha de runtime.");
        System.out.println("------------------------------------------------------\n");
    }

    public static void simularFalha() {
        throw new ExcecaoSimuladaDoSistema("Falha crítica no subsistema de renderização.");
    }
}