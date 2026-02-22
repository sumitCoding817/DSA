class Demo{
  public static void insertArray(int arr[],int pos,int element){
    int size=arr.length;

    for(int i=size-2;i>=pos;i--){
      arr[i+1]=arr[i];
    }
    arr[pos]=element;

  }
  public static void deleteArray(int arr[],int pos){
    int size=arr.length;

    for(int i=pos;i<=arr.length-2;i++){
      arr[i]=arr[i+1];
    }
    arr[arr.length-1]=0;

  }
  public static void printArray(int arr[]){
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]);
    }
    System.out.println();

  }
  public static void main(String args[]){
    int arr[]=new int[5];
    arr[0]=10;

    printArray(arr);
    insertArray(arr, 1, 50);
    insertArray(arr, 2, 20);
    printArray(arr);
    deleteArray(arr, 1);
    printArray(arr);

  }
}