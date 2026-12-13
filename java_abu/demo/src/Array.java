public class Array {

    public static void main(String[] args) {
        
        // array => is a collection of elements of the same data type 

        // contiguous memory locations

        // int numbers[] = new int[10];
        // // len - 10 
        // // index - 0 - 9

        // for(int i=0; i<numbers.length; i++){

        //     numbers[i] = i * i; 

        // }


        // for(int num : numbers){

        //     System.out.println(num);
        // }




        int marks[] = {85,89,90,87,99,56,87,23,45,64};
        boolean isFound = false;
        int index = 0;

        for(int i=0; i<marks.length; i++){

            if(marks[i]  ==  87){
                isFound = true;
                index = i;
                break;
            }

        }

        



        if(isFound){
            System.out.println("Element found at : "+ index);
        }else{
            System.out.println("not found");
        }

        // marks[2] = 100;




        // System.out.println(marks[0]);
        // System.out.println(marks[1]);
        // System.out.println(marks[2]);



        

        
    }
    
}
