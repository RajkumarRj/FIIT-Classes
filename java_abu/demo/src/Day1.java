import java.util.Scanner;


// with return type and with arguments
// with return type and without arguments
// without return type and with arguments
// without return type and without argument 

public class Day1 {

    //method defining

    // static void add(){ // parameters
    //     System.out.println(10 + 10);
    // }

    static int  multiply(int a, int b , int c){

        int result = a*b*c;

        return result;
    }

    static double PI(){
        return 3.14;
    }

    static void greet(String name){

        System.out.println("Welcome to our institue " + name);
    }
    


    public static void main(String[] args) {

        greet("Abu");

        double pi = PI();

        System.out.println(pi);

        int res = multiply(5,5,5);

        System.out.println(res);

        

        


        // add( ); // function calling 

      
    

    













        // do-while loop (atleast runs once even the condition is false)

        // int i = 1; // initiazliation

        // do{

        //     System.out.println("Do  while loop");
        //     i++; // increment 

        // }while(i <= 10); // condition 

        // Scanner inp = new Scanner(System.in);


        
        // int marks = inp.nextInt();
        
        
        // automatic (widening)
        
        // double marks = inp.nextInt();
    
        
        // manual (narrowing)

        // float marks =  inp.nextFloat();


        // System.out.println(marks*10);

        
        // characters 
        
        // System.out.print("Enter your name: ");

        // // String name = inp.nextLine();

        // char letter = inp.next().charAt(1);

        // // fiit -> f 

        // System.out.println(letter);




        // primitive data types =>fixed size 
        // int -> 4 byte 
        // float - 4 bytes 
        // long - 8 bytes 

        // non-primitive type =>
        
        // inp -> reference variable 


        // int data = 10; -> variable 

       
        
       
        
    }
}






