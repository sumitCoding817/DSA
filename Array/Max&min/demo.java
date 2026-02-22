class demo{
  public static void main(String[] args) {
      int arr[]={10,1,3,4,5,6,10};

      int max=arr[0];
      int min=arr[0];

      for(int i=0;i<arr.length;i++){
        //find Maximum number in array
        if(arr[i]>max){
          max=i;
        }
        // find Mnimum number in array
        if(arr[i]<min){
          min=i;
        }
      }
      System.out.println("minimum number in arrays!!! "+min);
      System.out.println("maximum number in arrays!!! "+max);
  }
}