package reusocoletivo.model;

public enum Categoria {
    MOBILIARIO,
    ELETRONICOS,
    FERRAMENTAS,
    ESCRITORIO,
    OUTROS;

    public static Categoria fromOrdinal(int ord) {
        if (ord < 1 || ord > values().length) return null;
        return values()[ord - 1];
    }

    public static String listOptions() {
        StringBuilder sb = new StringBuilder();
        Categoria[] vals = values();
        for (int i = 0; i < vals.length; i++) {
            sb.append(i + 1).append(") ").append(vals[i].name()).append("\n");
        }
        return sb.toString();
    }
}
