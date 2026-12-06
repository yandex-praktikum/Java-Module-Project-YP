import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();
        System.out.println("\nПриветствую участников соревнований!\nПрошу подойти для регистрации...\n");

        for (int i = 1; i <= 3; i = i + 1) {

            System.out.print("Участник №" + i + " ваша машина: ");
            String name = scanner.nextLine();

            while (name.equals("")) {
                System.out.println("Вы не можете быть без машины)\nНапиши свою машину:");
                name = scanner.nextLine();
            }

            System.out.print("Машина \"" + name + "\" разгоняется до: ");

            int speed = 0;

            while (true) {
                if (scanner.hasNextInt()) {
                    speed = scanner.nextInt();

                    if (speed > 0 && speed <= 250) {
                        break;
                    } else {
                        System.out.println("Это нарушение правил!\nСкорость должна быть от 1 до 250!\nНапиши корректное значение: ");
                    }
                } else {
                    System.out.println("Нет. Округли скорость до целого числа:");
                    scanner.next();
                }
            }

            scanner.nextLine();

            Car car = new Car(name, speed);
            race.checkNewLeader(car);

            System.out.println();
        }

        System.out.println("Наш чемпион в этой гонке: " + race.winnerName);
    }
}
