public class para2z2{

    public static void main(String[] args){

        Calculator calc = new Calculator();
        calc.sum(1, 2);
        calc.sum(5, 3);
        calc.sum(5, 6);


    }
}
class Calculator{

        void sum(int a, int b){

            int result = a + b;
            System.out.println(result);
        }
}