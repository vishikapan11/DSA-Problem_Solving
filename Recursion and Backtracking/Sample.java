import java.util.*;
public class Sample{
  public static void main(){
    Scanner sc = new Scanner(System.in);
    int n;
    System.out.println("How many times to print");
    n= sc.nextInt();
    func(1,n);
  }

static  void func(int i,int n){
  if (i>n)
    return;
  System.out.println("Vanshika");
  func(i+1,n);
}
}