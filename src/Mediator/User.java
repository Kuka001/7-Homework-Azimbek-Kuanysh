package Mediator;

public class User {
    protected ChatMediator mediator;
    protected String name;

    public User(ChatMediator med, String name) {
        this.mediator = med;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void send(String msg) {
        System.out.println(this.name + " отправляет сообщение: " + msg);
        mediator.sendMessage(msg, this);
    }

    public void receive(String msg, User fromUser) {
        System.out.println(this.name + " получил(а) сообщение от " + fromUser.getName() + ": " + msg);
    }
}