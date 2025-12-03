package loja;

public class Categoria {
    private String nome;

    public Categoria(String nome) {
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Categoria não pode ter nome vazio!");
        }
        this.nome = nome;
    }

    public String getNome() { return nome; }

    @Override
    public String toString() {
        return nome;
    }
}
