package Template_Method;

public class Tea extends Beverage {
    @Override
    void brew() {
        System.out.println("Завариваем чай");
    }

    @Override
    void addCondiments() {
        System.out.println("Добавляем лимон");
    }
}