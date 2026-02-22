class demo{
  public static void linearSearch(int arr[],int target){
    int ans=0;

    for(int i=0;i<arr.length;i++){
      if(arr[i]==target){
        ans=i;
        break;
      }
    }
    System.out.print(ans);
  }
  public static void main(String[] args) {
      int arr[]={1,1,2,3,4,6,6,71,90};
      int target=6;
      linearSearch(arr, target);

  }
}