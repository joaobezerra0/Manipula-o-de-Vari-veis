
public class manipulacaodevariaveis {

    public static void main(String[] args) {

        int idade = 25;
        double altura = 1.75;
        String nome = "João";
        boolean estudante = true;

        int idade2 = 30;
        int somaIdades = idade + idade2;
        double alturaDuplicada = altura * 2;
        String saudacao = "Olá, " + nome + "!";

        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Nome: " + nome);
        System.out.println("É estudante: " + estudante);
        System.out.println("Soma das idades: " + somaIdades);
        System.out.println("Altura duplicada: " + alturaDuplicada);
        System.out.println(saudacao);
    }
}
