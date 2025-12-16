package heranca;

public class Colaborador extends Pessoa {

    // Atributos
    private String cargo;
    private double salario;

    // Construtor
    public Colaborador(String nome, int idade, String cargo, double salario){

        //this.nome = nome;
        //this.idade = idade;
        super(nome, idade); // Super tem as informação da classe pessoa

        this.cargo = cargo;
        this.salario = salario;

        menssagemPessoa();
        menssagemColaborador();
    }




    // Método
    private void menssagemColaborador(){
        System.out.println("\n ======== Dados Colaborador ========= ");
        System.out.println("Nome: " + cargo);
        System.out.println("Idade: " + salario);

    }



}
