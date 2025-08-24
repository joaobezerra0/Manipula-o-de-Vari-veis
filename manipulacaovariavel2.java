
public class manipulacaovariavel2 {

    public static void main(String[] args) {

        String nome = "João";
        int idade = 28;
        double salarioBrutoMensal = 3000.00;
        int mesesTrabalhados = 12;
        int produtosComprados = 5;

        double salarioAnualBruto = salarioBrutoMensal * mesesTrabalhados;
        double desconto = 2000.00;
        double salarioAnualLiquido = salarioAnualBruto - desconto;
        double valorTotalCompras = 1500.00;
        double mediaGastoPorProduto = valorTotalCompras / produtosComprados;
        String mensagem = "Nome: " + nome + ", Salário Anual Líquido: R$ " + salarioAnualLiquido;

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salário Bruto Mensal: R$ " + salarioBrutoMensal);
        System.out.println("Meses Trabalhados: " + mesesTrabalhados);
        System.out.println("Produtos Comprados: " + produtosComprados);
        System.out.println("Salário Anual Bruto: R$ " + salarioAnualBruto);
        System.out.println("Salário Anual Líquido: R$ " + salarioAnualLiquido);
        System.out.println("Média Gasto por Produto: R$ " + mediaGastoPorProduto);
        System.out.println(mensagem);
    }
}
