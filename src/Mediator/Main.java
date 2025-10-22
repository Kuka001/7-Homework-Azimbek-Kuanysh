package Mediator;

public class Main {
    public static void main(String[] args) {
        ChatMediator mediator = new ChatRoom();

        User user1 = new User(mediator, "Иван");
        User user2 = new User(mediator, "Мария");
        User user3 = new User(mediator, "Петр");
        User user4 = new User(mediator, "Анна");

        mediator.addUser(user1);
        mediator.addUser(user2);
        mediator.addUser(user3);
        mediator.addUser(user4);

        user1.send("Привет всем!");
        System.out.println();
        user3.send("Всем привет! Как дела?");
    }
}