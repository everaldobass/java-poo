package conceitos;

public class Pessoa {
    //Atributos
    public String nome;
    public int idade;


    //Método de apresentação
    public void apresentacao(){
        System.out.println("\n================= Apreseentação =========================");
        System.out.println("\nOlá " + nome + " \nvocê tem " + idade + "anos.");
    }

    // Método para retornar a situacao
    public String situacaoIdade(){
        return idade >= 18? "\nMaior idade " : "\nMenor idade ";
    }

}
