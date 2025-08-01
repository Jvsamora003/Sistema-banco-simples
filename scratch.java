class Conta{

String numeroDaConta;
String titularDaConta;
protected double saldo;

Conta(String numeroDaConta, String titularDaConta, double saldo){
this.numeroDaConta = numeroDaConta;
this.titularDaConta = titularDaConta;
this.saldo = saldo;
}
    void sacar(double valor){
    if(valor > saldo ){
        System.out.println("Erro. Saldo atual: " + this.saldo);
    }
    else {
        System.out.println("Seu novo saldo" + (this.saldo -= valor));
    }
    }
    void depositar(double valor){
        System.out.println("Novo saldo " + (this.saldo += valor));
    }
    void consultarSaldo(){
        System.out.println("Seu saldo: " + this.saldo);
    }

}

class ContaCorrente extends Conta {
    double limiteChequeEspecial;

    public ContaCorrente(String numerodaConta, String titularDaConta, double saldo, double limiteChequeEspecial
    ){
        super(numerodaConta, titularDaConta,saldo);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    void sacar(double valor) {
        if(valor > this.saldo + limiteChequeEspecial){
            System.out.println("error");
        }
        else{
            this.saldo -= valor;
            System.out.println("Novo saldo: " + this.saldo);
        }
    }

}
class ContaPoupanca extends Conta{
    ContaPoupanca(String numerodaConta, String titulaDaConta, double saldo){
    super(numerodaConta, titulaDaConta, saldo);
    }
    void renderJuros(double taxa){
        double rendimento;
        rendimento = this.saldo * taxa / 100;
        this.saldo += rendimento;
        System.out.println("Saldo mais redimento " + this.saldo);
    }
}
class BancoTeste{
    public static void main(String[] args) {

     ContaCorrente contaCorrente = new ContaCorrente("123456",
                   "Joao victor", 200.0, 100);

     ContaPoupanca contaPoupanca = new ContaPoupanca("123456",
                   "Joao Victor", 200.0);

     //ContaCorrente
        System.out.println("Conta corrente");
        contaCorrente.depositar(100);
        contaCorrente.consultarSaldo();
        contaCorrente.sacar(100);
        contaCorrente.sacar(10);

     //ContaPoupança
        System.out.println("Conta poupanca");
        contaPoupanca.renderJuros(10);



    }
}