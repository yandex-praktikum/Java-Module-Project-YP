import java.util.Scanner;

class Main {  //Пользовался ИИ чтоб испаравить ошибки.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car[] cars = new Car[3];

        for (int i = 0; i < 3; i++) {
            String name;
            while (true) {

                System.out.println("Введите название машины №" + (i + 1) + ":");
                name = scanner.nextLine();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("Название не может быть пустым!");
            }
            int speed;

            while (true) { //В цикле while ИИ исправила ошибки try и catch.

                System.out.println("Введите скорость машины №" + (i + 1) + ":");
                String input = scanner.nextLine();

                if (input.isEmpty()) {
                    System.out.println("Скорость не может быть пустой!");
                    continue;
                }

                try {
                    speed = Integer.parseInt(input);

                }

                catch (NumberFormatException e) {
                    System.out.println("Скорость должна быть целым числом!");
                    continue;
                }

                if (speed > 0 && speed <= 250) {
                    break;
                }

                System.out.println("Неверная скорость!");
            }

            cars[i] = new Car(name, speed);
        }

        Race race = new Race(cars);
        System.out.println("Самая быстрая машина: " + race.leader.name);

        scanner.close();
    }
}
class Car {
    String name;
    int speed;

    Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }
}

class Race { //Класс Race написала ИИ.
    Car leader;
    int leaderDistance;
    Race(Car[] list) {
        leader = list[0];
        leaderDistance = leader.speed * 24;

        for (int i = 1; i < list.length; i++) {

            Car car = list[i];

            int distance = car.speed * 24;

            if (distance > leaderDistance) {
                leader = car;
                leaderDistance = distance;
            }
        }
    }
}


