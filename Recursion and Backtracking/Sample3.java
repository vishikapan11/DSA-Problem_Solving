import java.awt.PageAttributes;
 import java.util.*;
public class Sample3{
  public static void main(){
    Scanner sc = new Scanner(System.in);
    int n;
    System.out.println("How many times to print");
    n = sc.nextInt();
    func(n , n);
  }

static  void func(int i,int n){
  if (i<1)
    return;
  System.out.println(i);
  func(i-1,n);
}
}
  

