package reusocoletivo.model;

public class Item {
    private final int id;
    private String nome;
    private Categoria categoria;
    private String descricao;
    private int quantidade;

    public Item(int id, String nome, Categoria categoria, String descricao, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | qt: %d\n   %s",
                id, nome, categoria.name(), quantidade, descricao == null ? "" : descricao);
    }
}
