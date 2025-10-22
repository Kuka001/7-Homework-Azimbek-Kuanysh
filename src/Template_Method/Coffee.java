package Template_Method;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Coffee extends Beverage {
    @Override
    void brew() {
        System.out.println("Завариваем кофе");
    }

    @Override
    void addCondiments() {
        System.out.println("Добавляем сахар и молоко");
    }

    @Override
    boolean customerWantsCondiments() {
        String answer = getUserInput();
        return answer.toLowerCase().startsWith("д");
    }

    private String getUserInput() {
        System.out.print("Хотите добавить сахар и молоко? (да/нет): ");
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        try {
            return in.readLine();
        } catch (IOException e) {
            e.printStackTrace();
            return "нет";
        }
    }
}