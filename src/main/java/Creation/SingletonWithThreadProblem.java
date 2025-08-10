package Creation;

public class SingletonWithThreadProblem {

    private static SingletonWithThreadProblem instance;
    private String name;

    private SingletonWithThreadProblem(String name){
        this.name = name;
        try {
            Thread.sleep(1);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        System.out.println("🔥 NEW INSTANCE CREATED by " + Thread.currentThread().getName() +
                " - HashCode: " + this.hashCode());
    }

    public static SingletonWithThreadProblem getInstance() {
        if (instance == null) {
            // 🚨 DANGER ZONE: Multiple threads can enter here simultaneously!
            System.out.println("⚠️  " + Thread.currentThread().getName() + " found instance = null, creating new one...");
            instance = new SingletonWithThreadProblem("Me ! One and only ! ");
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("This is a singleton --> " + name + " (HashCode: " + this.hashCode() + ")");
    }
}
