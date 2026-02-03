package Ex2;

public class Main {
    public static void main(String[] args) {
        Veiculo Carro = new Carro("Fiat", "Uno");
        Carro.informacoes();
        Carro.ligar();

        Veiculo Moto = new Moto("Honda", "Adv");
        Moto.informacoes();
        Moto.ligar();
        
        Veiculo Caminhao = new Caminhao("Mercedes", "Accelo");
        Caminhao.informacoes();
        Caminhao.ligar();
    }
}
