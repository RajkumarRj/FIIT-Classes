#include <stdio.h>
#include <stdbool.h>

int main(){
	
	// control structures => decision making  , loops
	
	
	// decision making => if, if else, else if, nested if, switch
	
	int age = 10;
	
	bool voterId = false;
	
	if( age>=18){
		
		if(voterId){
			printf("you are eligible to vote %d %d \n",age, voterId );
		}else{
			printf("you don't have voter id \n");
		}
		
	}else{
		
		printf("age is less than 18\n");
	}
	
	
	
	
	
	
	
	
	/*if(age >= 18){
		printf("You are eligible to vote");	
	}else{
		printf("You are not eligible to vote");
	}*/
	
	
	
	
	
	
	return 0;
	
}
	
