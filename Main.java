class Main {
    private static final String MESSAGE = "Это добавлено в ветке dev";

    public static void main(String[] args) {
        System.out.println("[dev] " + MESSAGE);
        System.out.println("Верхний регистр: " + MESSAGE.toUpperCase(java.util.Locale.ROOT));
    }
}