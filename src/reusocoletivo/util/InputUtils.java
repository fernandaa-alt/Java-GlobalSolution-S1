package reusocoletivo.util;

import reusocoletivo.model.Categoria;

import java.util.Scanner;

public class InputUtils {
    private static final Scanner SC = new Scanner(System.in);

    public static String nextLine(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    public static int nextInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.println("Entrada inválida. Digite um número.");
            }
        }
    }

    public static Integer nextIntOptional(String prompt) {
        System.out.print(prompt + " (enter para manter): ");
        String s = SC.nextLine().trim();
        if (s.isEmpty()) return null;
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            System.out.println("Entrada inválida. Valor ignorado.");
            return null;
        }
    }

    public static Categoria selectCategoria() {
        while (true) {
            System.out.println("Escolha a categoria:");
            System.out.println(Categoria.listOptions());
            System.out.print("Opção: ");
            String s = SC.nextLine().trim();
            try {
                int opt = Integer.parseInt(s);
                Categoria c = Categoria.fromOrdinal(opt);
                if (c != null) return c;
            } catch (Exception ignored) {}
            System.out.println("Opção inválida.");
        }
    }

    public static Categoria selectCategoriaOptional() {
        System.out.println("Escolha a categoria (enter para manter):");
        System.out.println(Categoria.listOptions());
        System.out.print("Opção: ");
        String s = SC.nextLine().trim();
        if (s.isEmpty()) return null;
        try {
            int opt = Integer.parseInt(s);
            return Categoria.fromOrdinal(opt);
        } catch (Exception e) {
            System.out.println("Entrada inválida. Mantendo valor anterior.");
            return null;
        }
    }

    public static boolean confirm(String prompt) {
        System.out.print(prompt + " (s/n): ");
        String s = SC.nextLine().trim().toLowerCase();
        return s.equals("s") || s.equals("y");
    }
}
