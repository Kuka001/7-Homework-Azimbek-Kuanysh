package Template_Method;

public abstract class Beverage {

    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    abstract void brew();

    abstract void addCondiments();

    void boilWater() {
        System.out.println("Кипятим воду");
    }

    void pourInCup() {
        System.out.println("Наливаем в чашку");
    }

    boolean customerWantsCondiments() {
        return true;
    }
}