import java.util.Scanner;
class Car { // Пользовался ИИшкой. Ниже распишу где и зачем.
    private String name;
    private int speed;
    public Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }
    public String getName() {
        return name;
    }
    public int getSpeed() {
        return speed;
    }
}
class Race {
    private Car leader;
    private int leaderDistance;

    public Race(Car[] list) {
        for (Car car : list) {
            int distance = car.getSpeed() * 24;
        if (leader == null || distance > leaderDistance) { // Подзабыл что такое null. ИИ помогла паравильно написать.
            leader = car;
            leaderDistance = distance;
        }
        }
    }
    public Car getLeader() {
        return leader;
    }
    public int getLeaderDistance() {
        return leaderDistance;
    }
}
public class Main {  //Некоторые мелкие ошибки исправила. Например солучайно написал Car[i] в место Car[].
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car[] cars = new Car[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Введите название машины №" + (i + 1) + ":");
        String name = readName(scanner); // Не до конца понял как работает scanner, но разобрался. Тут тоже помогла.

        System.out.println("Введите скорость машины №" + (i + 1) + ":");
        int speed = readSpeed(scanner);

        cars[i] = new Car(name, speed);
    }
        Race race = new Race(cars);
        System.out.println("Самая быстрая машина: " + race.getLeader().getName());
        scanner.close();
    }
    private static String readName(Scanner scanner) {
        while (true) {
            String name = scanner.nextLine().trim();
        if (!name.isEmpty()) { // Тут была ошибка (!name.isEmpty() = false), тоже подсмотрел у ИИ.
            return name;
        }
        System.out.println("Название не может быть пустым!");
        }
    }
    private static int readSpeed(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Скорость не может быть пустой!");
            continue;
        }
        int speed;
        try {
            speed = Integer.parseInt(input);
        }
        catch (NumberFormatException e) { // Тут пытался и через if и else, но самый логичный вариант оставил этот. Тоже ИИ. Понял как работает catch.
            System.out.println("Скорость должна быть целым числом!");
            continue;
        }
        if (speed > 0 && speed <= 250) {
            return speed;
        }
        System.out.println("Неправильная скорость!");
        }
    }
}
