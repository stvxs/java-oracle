class para2z5 {

    public static void main(String[] args){

        Time time = new Time();

        System.out.println(time.asString(7));
        System.out.println(time.asString(13));
        System.out.println(time.asString(18));
        System.out.println(time.asString(2));
    }
}
class Time{
    String asString(int hour){

        if (hour >24 || hour < 0)
            return "Invalid data";

        else if(hour > 21 || hour < 6)
            System.out.println("Good night");

        else if(hour >= 15)
            System.out.println("Good evening");

        else if(hour >= 11)
            System.out.println("Good after noon");

        else
            System.out.println("Good morning");

        return "";
    }
}
