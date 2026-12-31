import java.util.Scanner;
public class bitPlusPlus {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int x = 0;
    for(int i=0; i<n; i++){
      String str = sc.next();

      if(str.equals("++X")){
        x=x+1;
      }
      if(str.equals("X++")){
        x=x+1;
      }
      if(str.equals("--X")){
        x=x-1;
      }
      if(str.equals("X--")){
        x=x-1;
      }
    }
    System.out.print(x);
  }
}
