
import java.text.DecimalFormat;

public class manipulacaovariaveis3 {

    public static void main(String[] args) {

        String nomeProduto = "Notebook";
        double precoUnitario = 2500.00;
        int quantidadeComprada = 3;
        double taxaImposto = 0.15;
        double margemLucro = 0.20;

        double valorTotalSemImpostos = precoUnitario * quantidadeComprada;
        double valorImposto = valorTotalSemImpostos * taxaImposto;
        double valorTotalComImpostos = valorTotalSemImpostos + valorImposto;
        double precoVenda = valorTotalComImpostos / (1 - margemLucro);

        DecimalFormat df = new DecimalFormat("R$ #,##0.00");
        precoVenda = Math.round(precoVenda * 100.0) / 100.0;

        String mensagemFinal = "Produto: " + nomeProduto + ", Valor Total com Impostos: " + df.format(valorTotalComImpostos) + ", Preço de Venda Sugerido: " + df.format(precoVenda);

        System.out.println("Nome do Produto: " + nomeProduto);
        System.out.println("Preço Unitário: " + df.format(precoUnitario));
        System.out.println("Quantidade Comprada: " + quantidadeComprada);
        System.out.println("Valor Total Sem Impostos: " + df.format(valorTotalSemImpostos));
        System.out.println("Valor do Imposto: " + df.format(valorImposto));
        System.out.println("Valor Total com Impostos: " + df.format(valorTotalComImpostos));
        System.out.println("Preço de Venda Sugerido: " + df.format(precoVenda));
        System.out.println(mensagemFinal);
    }
}
