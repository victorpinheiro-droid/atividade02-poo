package model;

import exceptions.CorInvalidaException;
import exceptions.DimensaoInvalidaException;

public class Retangulo extends Forma {

    private double largura;
    private double altura;

    public Retangulo(String cor, double largura, double altura) 
            throws CorInvalidaException, DimensaoInvalidaException {
        
        super(cor);

        if (cor == null || cor.trim().isEmpty()) {
            throw new CorInvalidaException(cor);
        }

        if (largura <= 0) {
            throw new DimensaoInvalidaException("largura", largura);
        }
        if (altura <= 0) {
            throw new DimensaoInvalidaException("altura", altura);
        }

        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return this.largura * this.altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (this.largura + this.altura);
    }
    
    @Override
    public String toString() {
        return "Retangulo [cor=" + cor + ", largura=" + largura + ", altura=" + altura + "]";
    }
}