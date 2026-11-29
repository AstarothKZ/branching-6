class Main {
    private static final String MAIN_MESSAGE = "Это добавлено в ветке main";
    private static final String DEV_MESSAGE = "Это добавлено в ветке dev";

    public static void main(String[] args) {
        System.out.println("[main] " + MAIN_MESSAGE);
        System.out.println("Длина сообщения: " + MAIN_MESSAGE.length());
        System.out.println("[dev] " + DEV_MESSAGE);
        System.out.println("Верхний регистр: " + DEV_MESSAGE.toUpperCase(java.util.Locale.ROOT));
        System.out.println("Работа программы завершена.");
    }
}