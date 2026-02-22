class Main{
  public static void main(String args[]){
    int num=10;
    int a=0,b=1;

    System.out.print(a+" "+b+" ");

    for(int i=0;i<num;i++){
      int c=a+b;
      System.out.print(c+" ");
      a=b;
      b=c;
    }
  }
}