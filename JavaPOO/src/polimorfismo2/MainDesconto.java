package polimorfismo2;

public class MainDesconto {

    public static void main(String[] args) {
        
        // Objeto
        DescontoPadrao obj = new DescontoPadrao();

        System.out.println("\\n==================== Desconto Padrão ==========================");

        System.out.println("Imposto de renda: " + obj.impostoRenda(1000));
        System.out.println("Vale transporte: " + obj.valeTransporte(1000));


           // Objeto
        DescontoPadrao obj1 = new DescontoGerente();

        System.out.println("\n==================== Desconto Gerente ==========================");

        System.out.println("Imposto de renda: " + obj1.impostoRenda(1000));
        System.out.println("Vale transporte: " + obj1.valeTransporte(1000));



            // Objeto
        DescontoPadrao obj2 = new DescontoDesenvolvedor();

        System.out.println("\n==================== Desconto Gerente ==========================");

        System.out.println("Imposto de renda: " + obj2.impostoRenda(1000));
        System.out.println("Vale transporte: " + obj2.valeTransporte(1000));


    }

}
