package exercicio02;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Teste {
    public static void main(String[] args) {
        
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Mouse", 20.00, "Eletrônicos"));
        produtos.add(new Produto("Teclado", 50.00, "Eletrônicos"));
        produtos.add(new Produto("Monitor", 300.00, "Eletrônicos"));
        produtos.add(new Produto("Xbox", 1500.00, "Eletrônicos"));
        produtos.add(new Produto("Playstation", 900.00, "Eletrônicos"));
        produtos.add(new Produto("Nintendo", 700.00, "Eletrônicos"));

        produtos.add(new Produto("O Ladrao de Raios", 30.00, "Livros"));
        produtos.add(new Produto("A Selecao", 50.00, "Livros"));
        produtos.add(new Produto("A Maldicao do Tita", 60.00, "Livros"));
        produtos.add(new Produto("Os 7 Maridos de Evelyn Hugo - Edicao de Colecionador", 600.00, "Livros"));

        produtos.add(new Produto("Guaravita", 3.00, "Bebidas"));
        produtos.add(new Produto("Cafe", 2.00, "Bebidas"));
        produtos.add(new Produto("Coca-cola", 5.00, "Bebidas"));
        

        //a) Use forEach e uma estrutura if tradicional para imprimir o nome de todos os produtos da categoria "Eletrônicos". Em seguida, refaça o mesmo exercício usando stream() e a operação filter().
        System.out.println("letra a):");
        System.out.println("Printando com for each:");
        for(Produto produto : produtos) {
            if(produto.categoria.equals("Eletrônicos")) {
                System.out.println(produto.nome);
            }
        }

        System.out.println("\nPrintando com stream e filter: ");
        produtos.stream()
        .filter(produto -> produto.categoria.equals("Eletrônicos"))
        .forEach(produto -> System.out.println(produto.nome));
        

        //b) Crie uma nova lista contendo apenas os preços de todos os produtos cujo preço seja maior que 500.0. Use as operações filter() e map(). Imprima a lista de preços.

        System.out.println("\nletra b):");

        List<Double> precos = produtos.stream() 
        .filter(produto -> produto.preco > 500) 
        .map(produto -> produto.preco) 
        .collect(Collectors.toList());

        System.out.println("\nPrecos maiores que 500: "); 
        precos.forEach(preco -> System.out.println(preco));

        //c)  Calcule o valor total do estoque de produtos da categoria "Livros". Use filter() para selecionar os produtos da categoria correta e, em seguida, use mapToDouble() e sum() para calcular o total.
        System.out.println("\nletra c):");
        
        System.out.println("Total de Livros: ");
        System.out.println(produtos.stream()
        .filter(produto -> produto.categoria.equals("Livros"))
        .mapToDouble(produto -> produto.preco)
        .sum());


        // e) No seu método main, chame o buscarProdutoPorNome: Primeiro, com um nome de produto que existe. Use ifPresent() para imprimir os detalhes do produto; Depois, com um nome que não existe. Use orElseThrow() para lançar uma RuntimeException com a mensagem "Produto não encontrado!".
        System.out.println("\nletra e):");

        buscarProdutoPorNome(produtos, "Mouse")
            .ifPresent(p -> System.out.println("Produto encontrado: " + p.nome + " Preço: " + p.preco + " Categoria: " + p.categoria));

        try {
            buscarProdutoPorNome(produtos, "geladeira")
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado!"));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        //f) Crie um stream a partir da sua lista de produtos e use .map() para obter uma List<String> contendo apenas os nomes dos produtos. Primeiro, faça isso com uma expressão lambda (p -> p.getNome()) e depois refatore para usar uma referência de método (Produto::getNome).
        System.out.println("\nletra f):");
        List<String> nomes =
        produtos.stream()
        .map(produto -> produto.nome)
        .collect(Collectors.toList());
        System.out.printf("\nLista de nomes por lambda: " + nomes);
        

        List<String> nomes2 =
        produtos.stream()
        .map(Produto::getNome)
        .collect(Collectors.toList());
        System.out.printf("\nLista de nomes por referencia de metodo: " + nomes2); 
        
    }
    //d) Escreva um método buscarProdutoPorNome(List<Produto> produtos, String nome) que retorna um Optional<Produto>. Use a Stream API (filter e findFirst).
    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nome) {
        Optional<Produto> produtoProcurado = produtos.stream()
        .filter(produto -> produto.nome.equals(nome))
        .findFirst();

        return produtoProcurado;
    }
}
