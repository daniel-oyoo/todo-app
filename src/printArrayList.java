import java.util.ArrayList;
import java.util.Scanner;

public class printArrayList {
    int age;
    public static void main(String [] args) {
      Scanner scanner = new Scanner(System.in);
      ArrayList<String>input=new ArrayList<>();
//      int i=0;
      do{
          System.out.print("Enter input ");
          String inpu=scanner.nextLine();
          input.add(inpu);
          for(String str : input){
            System.out.println(str);
        }
          //System.out.println("Inputs :"+inpu);
//         i++;
      }while(input.size()<5);
//        for(String str : input){
//            System.out.println(str);
//        }
      scanner.close();
    }

}
