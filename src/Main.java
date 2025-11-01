import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //making a simple calculator
        System.out.println("choose the operator from /,*,-,+,% you want to perform on 2 integers");
        Scanner input= new Scanner(System.in);

        while(true){
            //taking input from the user
            char operator= input.next().trim().charAt(0);
            if (operator=='/'|| operator=='*'|| operator=='-'||operator=='+'|| operator=='%' ){
                //taking the 2 numbers as an input from a user
                System.out.println("please enter your first number in int from");
                int num1=input.nextInt();
                System.out.println("please enter your second number in int from");
                int num2=input.nextInt();
                if (operator=='/'){
                    if (num2==0){
                        System.out.println("u can not able to divide the number 1 with 0");
                    }
                    else {
                        System.out.println(num1/num2);
                    }
                }
                if (operator=='*'){
                    System.out.println(num1*num2);
                }
                if (operator=='-'){
                    System.out.println(num1-num2);
                }
                if (operator=='+'){
                    System.out.println(num1+num2);
                }
                if (operator=='%'){
                    System.out.println(num1%num2);
                } else {
                    System.out.println("thanks for using my calculator");
                    break;
                }
            }
        }
    }
}