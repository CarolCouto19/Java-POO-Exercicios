import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Produto> produtos = new ArrayList<>();

        produtos.add(new Livro("Fallen", 30));
        produtos.add(new Eletronico("Notebook", 3500));
        produtos.add(new Alimento("Farofa", 25));

        System.out.println("=== LISTA DE PRODUTOS ===\n");

        for (Produto p : produtos) {

            double desconto = p.calcularDesconto();
            double precoFinal = p.getPreco() - desconto;

            System.out.println("Produto: " + p.getNome());
            System.out.println("Categoria: " + p.getCategoria());
            System.out.println("Preço original: R$ " + p.getPreco());
            System.out.println("Desconto aplicado: R$ " + desconto);
            System.out.println("Preço com desconto: R$ " + precoFinal);
            System.out.println("-----------------------------");
        }
    }
}