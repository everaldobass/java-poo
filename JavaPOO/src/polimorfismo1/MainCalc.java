package polimorfismo1;

public class MainCalc {

    public static void main(String[] args) {
        
        Calculadora c1 = new Calculadora();
        System.out.println("\n========= Polimorfismo ===============");
        System.out.println(c1.somar(5, 5));
        System.out.println(c1.somar(5, 5, 5));
    }

}
