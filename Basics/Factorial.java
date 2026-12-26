import java.util.*;
public class Factorial{
  public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    int n;
    System.out.println("Enter a number ");
    n=sc.nextInt();
    int fact=1;
    if(n==0){
      System.out.println("Factorial = "+fact);
    }
    if(n==1){
      System.out.println("Factorial = "+fact);
    }
    else{
      for(int i = 1;i<=n;i++){
        fact=fact*i;}
      System.out.println("Factorial = "+fact);
      
    }
      }
}
