import java.sql.Array;

public class Main{
    public static void main(String[] args){
        String name="Salman khan";
        int c=1;
        int b=10;
        int v=300;
        int sum=c+b+v;
        System.out.println(v);
        for(int a=1;a<=10;a++){
            System.out.println("9*"+a+"="+(9*a));
        }
        Boolean isAdult=false;
        float D=21.22999999999999999f;
        byte i=23;
        double p=232323;
        System.out.println(i);
        System.out.println(p);
        System.out.println(D);
        System.out.println(name);
        System.out.println(b);
        System.out.println(c);
        System.out.println(isAdult);
        System.out.println(sum);

//        primitive data types                               128 64 32 16  8  4 2  1
//           => byte(1byte),int(4bytes) ,float(4bytes),double(8bytes),short(2bytes),long(8bytes)
//        byte a=12;

//        non-primitive data types
//        string , Array

        String My="Salman khan";
        int [] numbers={10,20,30,40,50};
        System.out.println(My);
        System.out.println(numbers[2]);

//        Operators in Java
//        operand  + operator + operand

        int num1=30, num2=90;
        System.out.print("The values of num1 and num2 is =");
        System.out.println(num1-num2);

        System.out.print("The values of num1 and num2 is =");
        System.out.println(num1*num2);

        System.out.print("The values of num1 and num2 is =");
        System.out.println(num1/num2);

        System.out.print("The values of num1 and num2 is =");
        System.out.println(num1%num2);

        System.out.print("The values of num1 and num2 is =");
        System.out.println(num1+num2);
        System.out.println(num1++);
        System.out.println(++num1);
        System.out.println(num1--);
        System.out.println(--num1);





    }
}