package operacoes;

public class Subtracao implements Operacao {

    @Override
    public double calcular(double a, double b) {
        return a - b;
    }

    @Override
    public String getNome() {
        return "Subtração";
    }
}