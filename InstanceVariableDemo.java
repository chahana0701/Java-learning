public class InstanceVariableDemo {

    String name = "Sweety";
    int age = 21;

    public void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        InstanceVariableDemo obj = new InstanceVariableDemo();

        obj.display();
    }
}
    

