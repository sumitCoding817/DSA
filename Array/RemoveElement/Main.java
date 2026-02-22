class Main{
  public static void main(String args[]){
    int arr[]={10,20,30,30,20,40,40,50,60,70};
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr.length-i-1;j++){
        if(arr[j]>arr[j+1]){
          int temp=arr[j];
          arr[j]=arr[j+1];
          arr[j+1]=temp;
        }
      }

    }
    int j=0;
    for(int i=0;i<arr.length-1;i++){
      if(arr[i]!=arr[i+1]){
        arr[j]=arr[i];
        j++;
      }
    }
       arr[j] = arr[arr.length - 1];
    j++;

    System.out.print("Without  Duplicated Value : ");
    for(int i=0;i<j;i++){
      System.out.print(arr[i]);
    }
  }

}