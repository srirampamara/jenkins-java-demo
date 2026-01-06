public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from Java inside Docker!");
        while (true) {
            try {
                Thread.sleep(5000);
                System.out.println("Java app is running...");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
