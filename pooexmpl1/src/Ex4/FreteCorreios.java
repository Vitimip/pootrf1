package Ex4;

public class FreteCorreios extends CalculadoraFrete {

    public static double calcular(String tipo, double peso) {
        tipo.equals("Correios");
        return peso * 20;
    }
}
