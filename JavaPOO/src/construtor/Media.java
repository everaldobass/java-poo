package construtor;

public class Media {

    // Primeiro Construtor
    public Media(){

        System.out.println("\n========== Média ==================");
        System.out.println("Olá média");
    }

    // Segundo Construtor
    public Media(double nota1, double nota2){
       
        System.out.println( (nota1+nota2) / 2 );
    }

}
