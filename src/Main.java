import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Write a Java program that accept three numbers from the user and print the largest number .
        System.out.println("Q1: ");
        System.out.println("Please Enter Number 1: ");
        int number1 = input.nextInt();
        System.out.println("Please Enter Number 2:");
        int number2 = input.nextInt();
        System.out.println("Please Enter Number 3: ");
        int number3 = input.nextInt();

        if ( (number1 > number2)  && (number1 > number3 )){
            System.out.println("The Largest Number is: "+number1);
        }else if( (number2 > number1 ) && (number2 > number3)){
            System.out.println("The Largest Number is: "+number2);
        }else{
            System.out.println("The Largest Number is: "+number3);
        }


        // 2. Write a Java program that accept a String and a number from the user, then print the character at the given index( the number) .
        System.out.println("Q2: ");
        System.out.println("Please Enter a String: ");
        String userString = input.nextLine();
        System.out.println("Please Enter a number: ");
        int userIndex = input.nextInt();
        System.out.println("The Character is: "+userString.charAt(userIndex));


        // 3. Write a Java program that allows the user to enter numbers repeatedly until they choose to stop, then displays the total sum of all entered numbers.
        System.out.println("Q3: ");

        int userchoose = 1;
        int sum = 0;

        do{

            System.out.println("Please Enter Numbers: (to exit please enter 0)");
            userchoose = input.nextInt();
            if (userchoose != 0){
                sum = sum + userchoose;
            }

        }while (userchoose != 0);

        System.out.println("The Sum for all Numbers is: "+sum);


        // 4. Write a Java program to determine whether each number in a given array is positive or negative.
        System.out.println("Q4: ");

        int arrayNumbers[] = {10,-21,30,31,-25};

        System.out.println("The Array Value:");
        for(int x : arrayNumbers){
            System.out.print(x +", ");
        }
        System.out.println();

        for(int i = 0 ; i<= arrayNumbers.length-1; i++){
            if(arrayNumbers[i] >0 ){
                System.out.println(arrayNumbers[i]+"  is a Positive Number");
            }else{
                System.out.println(arrayNumbers[i]+" is a Negative Number");
            }
        }


        // 5. Write a Java program to find the shortest word in a given array of strings
        System.out.println("Q5: ");

        String arrayString[] = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};

         int string1 = arrayString[0].length();
         int string2 = arrayString[1].length();
         int string3 = arrayString[2].length();
         int string4 = arrayString[3].length();

        System.out.println("The shortest word is: ");
        if ((string1 < string2) && (string1 < string3) && (string1 < string4)){
            System.out.println(arrayString[0]);
        }else if ( (string2 < string1) && (string2 < string3) && (string2 < string4) ){
            System.out.println(arrayString[1]);
        }else if( (string3 < string1) && (string3 < string2)  && (string3 < string4)){
            System.out.println(arrayString[2]);
        }else{
            System.out.println(arrayString[3]);
        }




    }
}