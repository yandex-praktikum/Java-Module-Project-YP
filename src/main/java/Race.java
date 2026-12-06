public class Race {//класс помог написать ИИ
    String winnerName = "";
    int winnerDistance = 0;

    public void checkNewLeader(Car car) {
        int distance = 24 * car.speed;

        if (distance > winnerDistance) {
            winnerName = car.name;
            winnerDistance = distance;
        }
    }
}
