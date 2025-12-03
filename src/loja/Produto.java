package loja;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    private Categoria categoria;

    public Produto(String nome, double preco, int quantidade, Categoria categoria) throws PrecoInvalidoException {
        if (preco < 0) {
            throw new PrecoInvalidoException("Preço não pode ser negativo!");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa!");
        }

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }
    public Categoria getCategoria() { return categoria; }

    public void vender(int qtd) {
        if (qtd > quantidade) {
            throw new IllegalArgumentException("Quantidade insuficiente em estoque!");
        }
        quantidade -= qtd;
    }

    @Override
    public String toString() {
        return nome + " | Preço: R$ " + preco + " | Estoque: " + quantidade +
               " | Categoria: " + categoria.getNome();
    }
}
