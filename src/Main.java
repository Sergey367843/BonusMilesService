public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();

        // Тест 1: обычный билет
        int price1 = 8500;
        int miles1 = service.calculate(price1);
        System.out.println("цена билета: " + price1 + " руб -> миль: " + miles1);

        // Тест 2: дешевый билет
        int price2 = 2500;
        int miles2 = service.calculate(price2);
        System.out.println("Цена билета: " + price2 + " руб -> миль: " + miles2);

        // Тест 3: дорогой билет
        int price3 = 15500;
        int miles3 = service.calculate(price3);
        System.out.println("Цена билета: " + price3 + " руб -> миль: " + miles3);


    }
}