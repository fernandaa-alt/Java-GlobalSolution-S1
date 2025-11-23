package reusocoletivo.service;

import reusocoletivo.model.Categoria;
import reusocoletivo.model.Item;
import reusocoletivo.model.Usuario;

import java.util.*;
import java.util.stream.Collectors;

public class ItemService {
    private int nextId = 1;

    public Item criarItem(String nome, Categoria categoria, String descricao, int quantidade) {
        Item i = new Item(nextId++, nome, categoria, descricao, quantidade);
        return i;
    }

    public void cadastrarItem(Usuario usuario, Item item) {
        usuario.adicionarItem(item);
    }

    public boolean editarItem(Usuario usuario, int id, String novoNome, Categoria novaCategoria, String novaDescricao, Integer novaQuantidade) {
        Optional<Item> oi = usuario.encontrarPorId(id);
        if (oi.isEmpty()) return false;
        Item it = oi.get();
        if (novoNome != null && !novoNome.isBlank()) it.setNome(novoNome);
        if (novaCategoria != null) it.setCategoria(novaCategoria);
        if (novaDescricao != null) it.setDescricao(novaDescricao);
        if (novaQuantidade != null) it.setQuantidade(novaQuantidade);
        return true;
    }

    public boolean removerItem(Usuario usuario, int id) {
        return usuario.removerPorId(id);
    }

    public List<Item> listarItens(Usuario usuario) {
        return new ArrayList<>(usuario.getItens());
    }

    public List<Item> filtrarPorCategoria(Usuario usuario, Categoria categoria) {
        return usuario.getItens().stream()
                .filter(i -> i.getCategoria() == categoria)
                .collect(Collectors.toList());
    }

    public Map<Categoria, Long> contarPorCategoria(Usuario usuario) {
        return usuario.getItens().stream()
                .collect(Collectors.groupingBy(Item::getCategoria, Collectors.counting()));
    }
}
