package ucu.apps.task3;

public class TryImage {
    public static void main(String[] args) {
        MyImage image = new ProxyImage("lapland.jpg");
        image.display();
    }
}
