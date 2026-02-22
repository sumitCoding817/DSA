class Demo{
  public static int ceil(int arr[],int target){
    int start=0;
    int end=arr.length-1;
    int ans=-1;

    while(start<=end){
      int mid=start+(end-start)/2;
      if(arr[mid]>=target){
        ans=mid;
        end=mid-1;
      }else{
        start=mid+1;
      }
    }
    return ans;
  }
  public static void main(String args[]){
    int arr[]={2,4,6,8,10};
    int index=ceil(arr,5);
    System.out.println(index);
  }
}