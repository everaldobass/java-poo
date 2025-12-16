package heranca;

public class Pessoa {

    // Atributos
    protected String nome;
    protected int idade;

    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }


    // Método
    protected void menssagemPessoa(){
        System.out.println("\n ======== Dados Pessoais ========= ");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

    }

}
