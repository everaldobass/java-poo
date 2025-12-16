import conceitos.Pessoa;

public class App {
    public static void main(String[] args)  {
        // Criando um objeto
        Pessoa p = new Pessoa();
        p.nome = "Everaldo";
        p.idade = 30;
        
        p.apresentacao();

        String situacao = p.situacaoIdade();
        System.out.println("Situacao idade: " + situacao);
        
    }
}
