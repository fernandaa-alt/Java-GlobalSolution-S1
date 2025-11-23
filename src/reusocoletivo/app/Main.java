package reusocoletivo.app;

import reusocoletivo.model.Categoria;
import reusocoletivo.model.Item;
import reusocoletivo.model.Usuario;
import reusocoletivo.service.ItemService;
import reusocoletivo.util.InputUtils;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("EmpresaExemplo");
        ItemService service = new ItemService();
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1) Cadastrar novo Item");
            System.out.println("2) Editar Item");
            System.out.println("3) Remover Item");
            System.out.println("4) Ver meus itens cadastrados");
            System.out.println("5) Filtrar Itens (por categoria) e mostrar quantidade por categoria");
            System.out.println("6) Sair");
            int opt = InputUtils.nextInt("Escolha uma opção: ");
            switch (opt) {
                case 1 -> cadastrar(usuario, service);
                case 2 -> editar(usuario, service);
                case 3 -> remover(usuario, service);
                case 4 -> listar(usuario, service);
                case 5 -> filtrarEMostrarContagem(usuario, service);
                case 6 -> {
                    System.out.println("Encerrando.");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrar(Usuario usuario, ItemService service) {
        String nome = InputUtils.nextLine("Nome do item: ");
        Categoria categoria = InputUtils.selectCategoria();
        String descricao = InputUtils.nextLine("Descrição: ");
        int quantidade = InputUtils.nextInt("Quantidade: ");
        Item it = service.criarItem(nome, categoria, descricao, quantidade);
        service.cadastrarItem(usuario, it);
        System.out.println("Item cadastrado: " + it);
    }

    private static void editar(Usuario usuario, ItemService service) {
        if (usuario.getItens().isEmpty()) {
            System.out.println("Você não tem itens cadastrados.");
            return;
        }
        listar(usuario, service);
        int id = InputUtils.nextInt("ID do item para editar: ");
        var opt = usuario.encontrarPorId(id);
        if (opt.isEmpty()) {
            System.out.println("Item não encontrado.");
            return;
        }
        System.out.println("Deixe em branco para manter o valor atual.");
        String novoNome = InputUtils.nextLine("Novo nome: ");
        if (novoNome.isEmpty()) novoNome = null;
        Categoria novaCategoria = InputUtils.selectCategoriaOptional();
        String novaDescricao = InputUtils.nextLine("Nova descrição: ");
        if (novaDescricao.isEmpty()) novaDescricao = null;
        Integer novaQuantidade = InputUtils.nextIntOptional("Nova quantidade");
        boolean ok = service.editarItem(usuario, id, novoNome, novaCategoria, novaDescricao, novaQuantidade);
        if (ok) System.out.println("Item atualizado.");
        else System.out.println("Falha ao atualizar.");
    }

    private static void remover(Usuario usuario, ItemService service) {
        if (usuario.getItens().isEmpty()) {
            System.out.println("Você não tem itens cadastrados.");
            return;
        }
        listar(usuario, service);
        int id = InputUtils.nextInt("ID do item para remover: ");
        boolean confirma = InputUtils.confirm("Confirmar remoção do item " + id + "?");
        if (!confirma) {
            System.out.println("Remoção cancelada.");
            return;
        }
        boolean rem = service.removerItem(usuario, id);
        System.out.println(rem ? "Item removido." : "Item não encontrado.");
    }

    private static void listar(Usuario usuario, ItemService service) {
        List<Item> items = service.listarItens(usuario);
        if (items.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }
        System.out.println("\nSeus itens:");
        items.forEach(i -> System.out.println(i.toString()));
    }

    private static void filtrarEMostrarContagem(Usuario usuario, ItemService service) {
        System.out.println("Contagem por categoria:");
        Map<Categoria, Long> mapa = service.contarPorCategoria(usuario);
        for (Categoria c : Categoria.values()) {
            long qtd = mapa.getOrDefault(c, 0L);
            System.out.printf("%s: %d\n", c.name(), qtd);
        }
        CategoryFilterMenu(usuario, service);
    }

    private static void CategoryFilterMenu(Usuario usuario, ItemService service) {
        if (usuario.getItens().isEmpty()) {
            System.out.println("Você não tem itens cadastrados.");
            return;
        }
        if (!InputUtils.confirm("Deseja filtrar por categoria agora?")) return;
        Categoria cat = InputUtils.selectCategoria();
        List<Item> filtrados = service.filtrarPorCategoria(usuario, cat);
        if (filtrados.isEmpty()) {
            System.out.println("Nenhum item na categoria " + cat.name());
            return;
        }
        System.out.println("Itens na categoria " + cat.name() + ":");
        filtrados.forEach(i -> System.out.println(i.toString()));
    }
}
