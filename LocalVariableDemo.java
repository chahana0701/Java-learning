public class LocalVariableDemo {

    public void display() {

        int number = 10;

        System.out.println("Local Variable: " + number);
    }

    public static void main(String[] args) {

        LocalVariableDemo obj = new LocalVariableDemo();

        obj.display();
    }
}