public class Main {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Maria", 30);

        System.out.println(pessoa); // Exibe a referência do objeto
        pessoa.apresentar(); // Exibe os dados de forma formatada
    }
}
