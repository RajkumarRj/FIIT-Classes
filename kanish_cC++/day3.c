#include <stdio.h>


int main(){

    // decision making statement -> if , if else, else if, nested if, switch


    // else if -> to check multiple values 

    int marks = 60;

    // if( marks >=90 ){
    //     printf("A Grade \n");

    // }else if(marks >=80){
    //     printf("B grade \n");

    // }else if(marks >=70){
    //     printf("C grade \n");

    // }else{
    //     printf("Fail \n");
    // }


    // switch(marks){

    //     case 90: 
    //         printf("A Grade \n");
    //         break;

    //     case  80:
    //         printf("B grade \n");
    //         break;

    //     default:
    //         printf("Fail \n");
    //         break;
    // }


    // int working_day = 6;

    // switch(working_day){
    //     case 1:
    //     case 2:
    //     case 3:
    //     case 4:
    //     case 5:
    //         printf("Weekday \n");
    //         break;
    //     case 6:
    //     case 7:
    //         printf("Weekend \n");
    //         break;
    //     default:
    //         printf("Invalid input");
    // }

    // int first_num = 10;
    // int second_num = 15;
    // // maximum of two number 

    // // 10 > 15
    // if(first_num > second_num ){

    //     printf("Maximum number is %d \n", first_num);

    // }else{
    //     printf("Maximum number is %d \n", second_num);

    // }


    // int num ;
    // scanf("%d", &num);

    // if(num >0 ){
    //     printf("positive \n");
    // }else if (num < 0){
    //     printf("Negative \n");
    // }else{
    //     printf("Zero \n");
    // }

    // maximum of three number

    // int one, two, three;
    // printf("Enter first number: ");
    // scanf("%d" ,&one );

    // printf("Enter second number: ");
    // scanf("%d" ,&two );

    // printf("Enter third number: ");
    // scanf("%d" ,&three );

    
    // if( one > two && one > three){

    //     printf("%d is the largest \n", one);
    // }else if (two > one && two > three){
    //     printf("%d is the largest \n", two);
    // }else{
    //     printf("%d is the largest \n", three);
    // }


    // loops -> initialization, condition , increment/decrement

    // for, while, do while 


    // for(int i= 1;  i <= 20;  i += 2 ){

    //     // if( i % 2 != 0 ){

    //         printf("%d \n", i);
    //     // }

    // }

    // int num = 12345;

    // while( num > 0){
        
    //     int lastDigit = num % 10;

    //     printf("Last digit %d \n", lastDigit);

    //     num = num / 10;
    // }


    // do-while loop 

    // int k= 1;

    // do{

    //     printf("%d \n", k);

    //     k++;

    // }while(k <=  10);


    // jump statement -> break, continue 
    for(int i=1; i<=10; i++){

        if( i == 5) continue;
        
        printf("%d \n" , i);
    }
    




    return 0;
}