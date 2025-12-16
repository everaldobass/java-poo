package polimorfismo2;

public class DescontoGerente extends DescontoPadrao {

    // Imposto de renda
    @Override
    public double impostoRenda(double salario){
        return salario * 0.15;
    }

}
