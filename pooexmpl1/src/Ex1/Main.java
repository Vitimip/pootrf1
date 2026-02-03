package Ex1;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main{
    public static void main(String[] args){
        Banco Contanubank = new Banco(1000);
        Contanubank.depositar(500);
        Contanubank.sacar(700);

        System.out.println("Conta nubank tem saldo:" + Contanubank.getSaldo());

        Banco Contabb = new Banco(500);
        Contabb.depositar(1000);
        Contabb.sacar(200);

        System.out.println("Conta Ex1.Banco do Brasil tem saldo:" + Contabb.getSaldo());

        Banco Contaitau = new Banco(700);
        Contaitau.depositar(2000);
        Contaitau.sacar(100);

        System.out.println("Conta do Itaú tem saldo:" + Contaitau.getSaldo());
    }
}




