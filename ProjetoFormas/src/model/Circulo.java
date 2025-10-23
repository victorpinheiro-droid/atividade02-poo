package model;

import exceptions.CorInvalidaException;
import exceptions.DimensaoInvalidaException;

public class Circulo extends Forma {

    private double raio;

    public Circulo(String cor, double raio) throws CorInvalidaException, DimensaoInvalidaException {
        super(cor);

        if (cor == null || cor.trim().isEmpty()) {
            throw new CorInvalidaException(cor);
        }

        if (raio <= 0) {
            throw new DimensaoInvalidaException("raio", raio);
        }

        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * (this.raio * this.raio);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * this.raio;
    }

    @Override
    public String toString() {
        return "Circulo [cor=" + cor + ", raio=" + raio + "]";
    }
}