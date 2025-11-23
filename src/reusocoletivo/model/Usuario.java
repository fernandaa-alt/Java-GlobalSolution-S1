package reusocoletivo.model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private final List<Item> itens = new ArrayList<>();

    public List<Item> getItens() {
        return itens;
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public void removerItem(Item item) {
        itens.remove(item);
    }
}
