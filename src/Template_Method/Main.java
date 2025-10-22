package Template_Method;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Готовим чай ---");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\n--- Готовим кофе ---");
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();
    }
}