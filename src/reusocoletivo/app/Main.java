package reusocoletivo.app;

import reusocoletivo.model.Usuario;
import reusocoletivo.service.ItemService;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario();
        ItemService itemService = new ItemService();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1 - Cadastrar novo Item");
            System.out.println("2 - Editar Itens");
            System.out.println("3 - Remover Itens");
            System.out.println("4 - Ver meus itens cadastrados");
            System.out.println("5 - Filtrar itens");
            System.out.println("6 - Sair");

            String escolha = System.console() != null ? System.console().readLine() : new java.util.Scanner(System.in).nextLine();

            switch (escolha) {
                case "1" -> itemService.cadastrarItem(usuario);
                case "2" -> itemService.editarItem(usuario);
                case "3" -> itemService.removerItem(usuario);
                case "4" -> itemService.listarItens(usuario);
                case "5" -> itemService.filtrarItens(usuario);
                case "6" -> {
                    System.out.println("Encerrando.");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
