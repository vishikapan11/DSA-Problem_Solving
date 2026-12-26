import java.util.*;
public class Sample4{

  public static void main(String args[]){
    Scanner in= new Scanner(System.in);
    int n;
    System.out.println("Value of n :");
    n = in.nextInt();
    func(1,n);
  }
   
  static void func(int i, int n){
    if(i>n)
      return;
    func(i+1,n);
    System.out.println(i+" ");
  }
}