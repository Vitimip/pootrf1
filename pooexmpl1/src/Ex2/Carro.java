package Ex2;

//Herança
public class Carro extends Veiculo {
    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    //Polimorfismo(Sobrecarga)
    @Override
    public void informacoes(){
        System.out.println("Tipo: Carro");
        super.informacoes();
    }

    //Polimorfismo(Sobrescrita)
    @Override
    public void ligar(){
        System.out.println("Carro Ligado");
    }
}
