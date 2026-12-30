import java.util.Scanner;
public class toLongWord {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();

    while(t>0){
      String str = sc.next();
      int n = str.length();

      if(n>10){
        char ch = str.charAt(0);
        char bh = str.charAt(n-1);

        int count = n-2;

        System.out.println(""+ch+count+bh);
      }
      else{
        System.out.println(str);
      }
      t--;
    }
  }
}
