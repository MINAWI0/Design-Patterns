import Creation.Singleton;
import Creation.SingletonWithThreadProblem;

public class Main {
    public static void main(String[] args) {
        /*
        Singleton singleton = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();
        singleton.showMessage();
        singleton2.showMessage();

        System.out.println("singleton = " + singleton);
        System.out.println("singleton2 = " + singleton2);

        System.out.println("singleton == singleton = " + (singleton == singleton2));
        System.out.println("singleton == singleton2 = " + (singleton.equals(singleton2)));

        System.out.println(singleton.hashCode());
        System.out.println(singleton2.hashCode());*/
        singletonWithThreadProblem();
    }

    private static void singletonWithThreadProblem() {
        System.out.println("=== SINGLETON WITH THREAD PROBLEM ===");
        System.out.println("Starting 5 threads simultaneously...\n");

        for(int i = 0; i < 5; i++) {
            Thread thread = new Thread(() -> {
                SingletonWithThreadProblem singleton = SingletonWithThreadProblem.getInstance();
                singleton.showMessage();
            });
            thread.start();
        }

        // Wait a bit to see results
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
