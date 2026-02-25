package main.java.puzzles_book;

public class Chapter2 {

    /**
     * Works for +ve numbers only.
     * (a/ b) * b + (a% b) == a
     * @param i
     * @return
     */
    public static boolean isOdd(int i){
        return i%2==1; // -1%2 == -1 not 1.
    }

    public static boolean isOddFixed(int i){
        return i%2!=0;
    }

    /**
     * Second puzzle, double substraction
     * @param args
     */



    public static void main(String[] args) {
        System.out.println(isOdd(-9));
        System.out.println(isOddFixed(-9));

        // double substraction. computers do binary operations not decimal
        System.out.println(2.0-1.10); //prints 0.899999999
        System.out.println(1-0.1); //prints 0.9
        // always use BigDecimal for monetary fields

        // long division

        long micros_per_day = 24 * 60 * 60 * 1000 * 1000;
        long millis_per_day = 24 * 60 * 60 * 1000;
        System.out.println(micros_per_day/millis_per_day); //actually prints 5
        // why? computation itself is done in int arithmatic and then promoted to long due to data type.
        // the values themselves are treated as int only since not declared as long.
        long micros_per_day_long = 24L * 60 * 60 * 1000 * 1000;
        long millis_per_day_long = 24L * 60 * 60 * 1000;
        System.out.println(micros_per_day_long/millis_per_day_long); //actually prints 5
        // just declaring type as long is not enough, tell explicitly that value is long too. L


        // Lower case l or upper case L for longs?
        System.out.println(22+1l); // its 23 not 33
        System.out.println(22+1L); // easier on eyes.

        //multi cast

        System.out.println((int)(char)(byte)-1); // prints 2^16-1 or 65,535. problem is when byte goes to char.
        System.out.println((int)(char)(byte)1); // prints 1

        // if you cant tell by looking at a program what its doing, its probably not doing what you want. <From java puzzles book>

        // legacy swap technique
        int x = 2, y = 3;
        x ^= y^= x ^=y;
        System.out.println(x+"\t"+y); //x is zero now. y is 2 though.
        // don't assign a variable more than once in a single expression.

        //equals puzzle
        char charX = 'X';
        int i=0;
        System.out.println(true?charX:i); //outcome of conditional is int or char. java promotes char to int.
        System.out.println(false?0:charX);
        // the result of conditional operator is either char or int.

        System.out.println("''''''''");
        System.out.println(true?'X':0); //prints 88
        System.out.println(false?'X':12); //prints nothing
        //variable vs constant dilemma. for variables like i, the conditional is evaluated to int.
        // for constants if constant fits in char, then char is the result of conditional. if not then its int.
        //remember this happens before even the conditional is evaluated for true or false. point is the result of conditional is of one type not two.


        // compound operators hidden casting

        int a = 10;
        short b = 1;
        b+=a; // this is ok. it does hidden casting
        b-=a; //also ok. so is b*=a etc.
        // b=b+a;
        System.out.println(b);

        // learning: compound operator like += -= have hidden casts.

        //other traps::: downward casting is ok, not upward
        Object o = "ABC";
        String newStr = "R!!!!!";
        o = newStr;
        newStr = o+newStr; //invalid if String was assigned to object alone. + makes it legal
        o+= newStr; //also legal.

    }

}
