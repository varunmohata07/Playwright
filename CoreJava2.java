/**
 *
 */
public class CoreJava2 {
    public static void main(String[] args) {

        //String Declaration - String Literal
        String s = "Varun";
        String s1 = "Varun";

        //String Declaration - new keyword
        String s3 = new String("Mohata");
        String s4 = new String("Raje");

        String s5 = "Varun Satishkumar Mohata";

        String[] SplittedStr = s5.split(" ");
        System.out.println(SplittedStr[1]);
        //Print Splitted Sring
        for(int i =0;i<SplittedStr.length;i++){
            System.out.println(SplittedStr[i]);
        }

        //Reverse String
        for (int i=s5.length()-1; i>=0; i--){
            System.out.print(s5.charAt(i));
        }



    }
}
