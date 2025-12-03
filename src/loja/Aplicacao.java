package loja;

import java.util.Scanner;

public class Aplicacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Loja loja = new Loja();
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n=== MENU LOJA ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Vender produto");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1 -> {
                        try {
                            System.out.print("Nome do produto: ");
                            String nome = sc.nextLine();

                            System.out.print("Preço: ");
                            double preco = Double.parseDouble(sc.nextLine());

                            System.out.print("Quantidade: ");
                            int qtd = Integer.parseInt(sc.nextLine());

                            System.out.print("Categoria: ");
                            String cat = sc.nextLine();
                            Categoria categoria = new Categoria(cat);

                            Produto p = new Produto(nome, preco, qtd, categoria);
                            loja.cadastrarProduto(p);

                        } catch (NumberFormatException e) {
                            System.out.println("Erro: valores numéricos inválidos!");
                        } catch (PrecoInvalidoException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                    }

                    case 2 -> loja.listarProdutos();

                    case 3 -> {
                        System.out.print("Nome do produto para venda: ");
                        String nomeVenda = sc.nextLine();

                        Produto encontrado = loja.buscarProduto(nomeVenda);

                        if (encontrado == null) {
                            System.out.println("Produto não encontrado.");
                            break;
                        }

                        try {
                            System.out.print("Quantidade a vender: ");
                            int qtd = Integer.parseInt(sc.nextLine());

                            encontrado.vender(qtd);
                            System.out.println("Venda realizada com sucesso!");

                        } catch (NumberFormatException e) {
                            System.out.println("Quantidade inválida!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                    }

                    case 4 -> System.out.println("Saindo...");

                    default -> System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido para o menu!");
            }
        }
        sc.close();
    }
}
