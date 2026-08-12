import java.util.ArrayList;
import java.util.Arrays;

public class CoreJava {
    public static void main(String[] args) {

        //Datatypes
        int a = 5;
        String Employee = "Varun";
        boolean isEmployeed = true;
        char band = 'A';


        //Array
        int[] arr = {3,5,98,8,1};

        int[] arr1 = new int[5];
        arr1[0] = 52;
        arr1[1] = 32;
        arr1[2] = 5;
        arr1[3] = 2;
        arr1[4] = 12;
        System.out.print(arr[2]);

        String[] name = {"Varun","Mohata","IBM","Er","Mumbai"};

        //To avoid array memory location and print array
        System.out.println(Arrays.toString(arr));
        System.out.println("************");

        //for loop
        for(int i=0; i< arr.length;i++){
            System.out.println(arr[i]);
        }

        //enhanced for loop
        for(String v : name){
            System.out.println(v);
        }
        System.out.println("************");


        //for loop with conditional statements
        int[] even = {1,2,3,4,5,6,7,87,8,9,10,12,143,1432};

        for(int e : even){
            if (e%2==0){
                System.out.println(e + " : even");
            }else{
                System.out.println(e + ": odd");
            }
        }

        System.out.println("************");
        //Arraylist
        ArrayList<String> arrlist = new ArrayList<>();
        arrlist.add("Varun");
        arrlist.add("Mohata");
        arrlist.add("Mumbai");
        arrlist.add("IBM");
        arrlist.remove(2);
        System.out.println(arrlist.get(2));

        //for loops for printing all elements of arrList
        for(int i = 0; i < arrlist.size(); i++){
            System.out.println(arrlist.get(i));
        }
        System.out.println("************");
        //Enhanced for loops
        for(String value :arrlist ){
            System.out.println(value);
        }

        //to check the item is present in ArrayList
        System.out.println(arrlist.contains("IBM"));
    }
}
