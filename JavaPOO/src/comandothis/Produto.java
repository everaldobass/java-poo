package comandothis;

public class Produto {

    // Atributo
    private String nome = "Teclado";

    // Construtor
    public Produto (String nome){
        System.out.println(nome);
        // Para referenciar 
        System.out.println(this.nome);
    }

}
