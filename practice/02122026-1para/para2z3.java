class para2z3 {

    public static void main(String[] args) {
        Calcualtor calc = new Calcualtor();
        calc.sum(1, 2, 3);
        calc.sum(1, 2, 3, 4, 5);
        calc.sum();
    }
}
class Calcualtor {

    void sum(int... nums) {

        int result = 0;
        for (int n : nums)

            System.out.println(result);
    }
}
