package model;

public abstract class Forma {

    protected String cor;

    public Forma(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return this.cor;
    }

    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    public final void verificarAreaPositiva() {
        double area = this.calcularArea();
        
        assert area > 0 : "Erro de implementação: A área calculada (" + area + ") não é positiva.";
        
        System.out.println("Asserção de área positiva verificada com sucesso.");
    }
}