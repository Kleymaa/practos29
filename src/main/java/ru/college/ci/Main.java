package ru.college.ci;

public class Main {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        service.addTask("Настроить Maven");
        service.addTask("Создать workflow GitHub Actions");

        System.out.println("Всего задач: " + service.getTaskCount());
        for (String task : service.getAllTasks()) {
            System.out.println("- " + task);
        }
    }
}