class demo{
  public static int findFirst(int arr[],int target){
     int ans=-1;
    int start=0;
    int end=arr.length-1;

    while(start<end){
      int mid=start+(end-start)/2;
      if(arr[mid]==target){
        ans=mid;
        end=mid-1;
      }else if(arr[mid]<target){
        start=mid+1;
      }else{
        end=mid-1;
      }
    }
    return ans;
  }
  public static int findLast(int arr[],int target){
    int ans=-1;
    int start=0,end=arr.length;
    while(start<=end){
      int mid=start+(end-start)/2;
      if(arr[mid]==target){
        ans=mid;
        start=mid+1;
      }else if(arr[mid]<target){
        start=mid+1;
      }else{
        end=mid-1;
      }
    }
    return ans;
  }
  public static void main(String args[]){
    int arr[]={10,20,30,40,50,50,60,60,70};
    System.out.println(findFirst(arr, 50));
    System.out.println(findLast(arr, 50));
  }
}