package Creation;

public class Singleton {

    private static  Singleton instance;

    public String name;

    private Singleton(String name){
        this.name = name;
    }

    public static Singleton getInstance(){
        if (instance == null) instance = new Singleton("Me ! One and only ! ");
        return instance;
    }

    public void showMessage(){
        System.out.println("This is a singleton --> " + name);
    }



}
