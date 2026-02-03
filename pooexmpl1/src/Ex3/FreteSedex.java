package Ex3;

public class FreteSedex extends CalculadoraFrete {


    public static double calcular(String tipo, double peso) {
        tipo.equals("SEDEX");
        return peso * 10;
    }
    public static void main(String[] args) {

    }
}
