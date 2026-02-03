package Ex3;

public class FretePAC extends CalculadoraFrete {
    public static void main(String[] args) {

    }

    public static double calcular(String tipo, double peso) {
        tipo.equals("PAC");
        return peso * 5;
    }
}
