package reusocoletivo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Usuario {
    private String nome;
    private final List<Item> itens = new ArrayList<>();

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public List<Item> getItens() {
        return itens;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public Optional<Item> encontrarPorId(int id) {
        return itens.stream().filter(i -> i.getId() == id).findFirst();
    }

    public boolean removerPorId(int id) {
        return itens.removeIf(i -> i.getId() == id);
    }
}
