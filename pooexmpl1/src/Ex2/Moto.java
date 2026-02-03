package Ex2;

//Herança
public class Moto extends Veiculo{
    public Moto(String marca, String modelo){
        super(marca,modelo);
    }

    //Polimorfismo(Sobrecarga)
    @Override
    public void informacoes(){
        System.out.println("Tipo: Moto");
        super.informacoes();
    }

    //Polimorfismo(Sobrescrita)
    @Override
    public void ligar(){
        System.out.println("Moto Ligada");
    }
}
