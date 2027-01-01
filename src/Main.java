import java.util.Scanner;

public class Main{
    public static void main(String[] args){
//        String name="Salman khan";
//        int c=1;
//        int b=10;
//        int v=300;
//        int sum=c+b+v;
//        System.out.println(v);
//        for(int a=1;a<=10;a++){
//            System.out.println("9*"+a+"="+(9*a));
//        }
//        Boolean isAdult=false;
//        float D=21.22999999999999999f;
//        byte i=23;
//        double p=232323;
//        System.out.println(i);
//        System.out.println(p);
//        System.out.println(D);
//        System.out.println(name);
//        System.out.println(b);
//        System.out.println(c);
//        System.out.println(isAdult);
//        System.out.println(sum);
//
////        primitive data types                               128 64 32 16  8  4 2  1
////           => byte(1byte),int(4bytes) ,float(4bytes),double(8bytes),short(2bytes),long(8bytes)
////        byte a=12;
//
////        non-primitive data types
////        string , Array
//
//        String My="Salman khan";
//        int [] numbers={10,20,30,40,50};
//        System.out.println(My);
//        System.out.println(numbers[2]);
//
//       Operators in Java
//        operand  + operator + operand
//
//        int num1=30, num2=90;
//        System.out.print("The values of num1 and num2 is =");
//        System.out.println(num1-num2);
//
//        System.out.print("The values of num1 and num2 is =");
//        System.out.println(num1*num2);
//
//        System.out.print("The values of num1 and num2 is =");
//        System.out.println(num1/num2);
//
//        System.out.print("The values of num1 and num2 is =");
//        System.out.println(num1%num2);
//
//        System.out.print("The values of num1 and num2 is =");
//        System.out.println(num1+num2);
//        System.out.println(num1++);
//        System.out.println(++num1);
//        System.out.println(num1--);
//        System.out.println(--num1);







//        String types
//        String namee="Berlin";
//        String city="Germany";
//            System.out.println(namee.contains("Berlin"));
//            System.out.println(namee.charAt(2));
//            System.out.println(namee.indexOf("lin"));
//            System.out.println(city.endsWith("many"));
//        System.out.println(namee.length());
//        System.out.println(namee.toUpperCase());
//        System.out.println(namee.toLowerCase());
//
//        System.out.println(namee+ "From \" "+city);
//        System.out.println(namee+ "From\\ "+city);
//        System.out.println(namee+ "From \t" +city);
//        System.out.println(namee+ "From\n" +city);



//            int num1=4,num2=6;
//            System.out.println(Math.max(num1,num2));
//            System.out.println(Math.min(num1,num2));
//            System.out.println(Math.sqrt(num1));
//            System.out.println(Math.sqrt(num2));
//            System.out.println(Math.abs(6));
//            System.out.println(Math.random());
//
//        System.out.println(5+(9-5)*Math.random());
//        System.out.println(5+(9-5)*Math.random());
//        System.out.println(5+(9-5)*Math.random());
//        System.out.println(5+(9-5)*Math.random());
//        System.out.println(5+(9-5)*Math.random());
//            System.out.println(5+(9-5)*Math.random());
//        System.out.println(5+(9-5)*Math.random());



        //Taking user input in Java
        Scanner scan=new Scanner(System.in);
//  System.out.println("Enter your Name");
        System.out.println("Enter your age");
//   String input=scan.next();
      int age=scan.nextInt();


//        If else condition
//         if(age>=18){
//            System.out.println("you are not a kid");
//        }
//        else if(age<18){
//            System.out.println("you are not mature");
//        }
//        else {
//            System.out.println("You are a Kid");
//        }
//Switch statement i java
        switch(age){
            case 18:
                System.out.println("You are 18 years old guy");
                 break;
            case 30:
                System.out.println("You are 30 years old guy");
                break;
            case 60:
                System.out.println("You are 60 years old guy");
                break;
            case 100:
                System.out.println("You are 100 years old guy");
               break;
            case 1000:
                System.out.println("You are 100 years old guy");
                break;

            case 10000:
                System.out.println("You are 100 years old guy");
                break;

            case 70000:
                System.out.println("You are 100 years old guy");
                break;


            default:
                System.out.println("you are not old guy still!");
        }


    }
}