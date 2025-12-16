package getset;

public class MainPessoa {

   void main(String[] args) {

      // Instanciar um objeto
    Pessoa p = new Pessoa();
    p.setNome("Everaldo");
    p.setIdade(30);
    
    System.out.println("\n===========Dados Pessoais ================");
    System.out.println(p.getNome());
    System.out.println(p.getIdade());
    

  }
    

}
