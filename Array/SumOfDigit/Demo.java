public class Demo{
  public static void main(String args[]){
    int num=1234;
    int sum=0;
    while(num>0){
      int digit=num%10;
      sum+=digit;
      num=num/10;
    }
    System.out.print(sum);
  }
}