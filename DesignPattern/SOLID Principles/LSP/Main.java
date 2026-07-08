

public class Main {
    public static void makeBirdMove(Bird bird) {
        bird.move();
    }
    public static void main(String[] args) {

        Eagle eagle = new Eagle();
        Penguin penguin = new Penguin();
        makeBirdMove(eagle);
        makeBirdMove(penguin);
        eagle.fly();
        penguin.swim();

    }

}