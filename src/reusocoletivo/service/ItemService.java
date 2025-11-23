package reusocoletivo.service;

import reusocoletivo.model.Categoria;
import reusocoletivo.model.Item;
import reusocoletivo.model.Usuario;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ItemService {
    private int proximoId = 1;
    private Scanner scanner = new Scanner(System.in);

    public void cadastrarItem(Usuario usuario) {
        System.out.print("Nome do item: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Quantidade: ");
        int quantidade = Integer.parseInt(scanner.nextLine());

        System.out.println("Categoria:");
        for (Categoria c : Categoria.values()) {
            System.out.println("- " + c);
        }
        Categoria categoria = Categoria.valueOf(scanner.nextLine().toUpperCase());

        Item item = new Item(proximoId++, nome, descricao, quantidade, categoria);
        usuario.adicionarItem(item);

        System.out.println("Item cadastrado com sucesso.");
    }

    public void editarItem(Usuario usuario) {
        Item item = selecionarItem(usuario);
        if (item == null) return;

        System.out.print("Novo nome: ");
        item.setNome(scanner.nextLine());

        System.out.print("Nova descrição: ");
        item.setDescricao(scanner.nextLine());

        System.out.print("Nova quantidade: ");
        item.setQuantidade(Integer.parseInt(scanner.nextLine()));

        System.out.println("Nova categoria:");
        for (Categoria c : Categoria.values()) {
            System.out.println("- " + c);
        }
        item.setCategoria(Categoria.valueOf(scanner.nextLine().toUpperCase()));

        System.out.println("Item editado.");
    }

    public void removerItem(Usuario usuario) {
        Item item = selecionarItem(usuario);
        if (item == null) return;

        usuario.removerItem(item);
        System.out.println("Item removido.");
    }

    public void listarItens(Usuario usuario) {
        if (usuario.getItens().isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }

        for (Item i : usuario.getItens()) {
            System.out.println(i.getId() + " - " + i.getNome() + " (" + i.getCategoria() + ")");
        }
    }

    public void filtrarItens(Usuario usuario) {
        if (usuario.getItens().isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }

        Map<Categoria, Integer> contador = new HashMap<>();

        for (Item i : usuario.getItens()) {
            Categoria c = i.getCategoria();
            contador.put(c, contador.getOrDefault(c, 0) + 1);
        }

        System.out.println("Quantidade de itens por categoria:");
        for (Categoria c : contador.keySet()) {
            System.out.println(c + ": " + contador.get(c));
        }
    }

    private Item selecionarItem(Usuario usuario) {
        listarItens(usuario);
        if (usuario.getItens().isEmpty()) return null;

        System.out.print("Digite o ID do item: ");
        int id = Integer.parseInt(scanner.nextLine());

        for (Item i : usuario.getItens()) {
            if (i.getId() == id) return i;
        }

        System.out.println("Item não encontrado.");
        return null;
    }
}
