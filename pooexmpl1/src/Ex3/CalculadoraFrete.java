package Ex3;

    public abstract class CalculadoraFrete {
        public static double calcular(String tipo, double peso) {
            if (tipo.equals("SEDEX")) {
                return peso * 10;
            } else if (tipo.equals("PAC")) {
                return peso * 5;
            }else if (tipo.equals("Correios")) {
                    return peso * 20;
                }
             else if (tipo.equals("RETIRADA")) {
                return 0;

        }
            return 0;
        }

        public static void main(String[] args) {
            System.out.println(calcular("SEDEX", 5));
            System.out.println(calcular("PAC", 15));
            System.out.println(calcular("Correios", 20));
        }

    }
