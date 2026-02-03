package Ex2;

//Herança
public class Caminhao extends Veiculo{
    public Caminhao(String marca, String modelo){
        super(marca,modelo);
    }

    //Polimorfismo(Sobrecarga)
    @Override
    public void informacoes(){
        System.out.println("Tipo: Caminhao");
        super.informacoes();
    }

    //Polimorfismo(Sobrescrita)
    @Override
    public void ligar(){
        System.out.println("Caminhao Ligado");
    }
}
