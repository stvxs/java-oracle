public class para1_02122026 {

    public static void main(String[] arg){

        System.out.println("Hello METAIT.COM");
        Person tom = new Person();
        tom.name = "Tom";
        tom.age = 41;

        System.out.println(tom);
        System.out.println(tom.name);
        System.out.println(tom.age);

        tom.print();
        tom.say("Hello work");



    }
}

class Person {

    String name = "Undefined";
    int age = 1;

    void printName() {
        System.out.printf("Name: %s\n", name);
    }
    void printAge(){
        System.out.printf("Age: %d\n", age);
    }
    void print(){
        printName();
        printAge();
    }
    void say(String message){
        System.out.println(message);
    }

}
