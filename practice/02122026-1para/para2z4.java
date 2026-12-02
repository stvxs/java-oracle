public class para2z4 {

    public static void main(String[] args) {

        Person1 tom = new Person1();
        System.out.println(tom.sayHello());

        String message = tom.sayHello();
        System.out.println(message);
    }
}
class Person1{

    String sayHello(){
        return "Hello";
    }
}
