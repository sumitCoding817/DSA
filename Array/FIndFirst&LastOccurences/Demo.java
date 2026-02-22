class Demo{
  public static int firstOcc(int arr[],int target){
    int ans=-1;
    int start=0;
    int end=arr.length-1;
    while(start<=end){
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
  public static int secondOcc(int arr[],int target){
    int ans=-1;
    int start=0;
    int end=arr.length;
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
    int arr[]={2,4,4,5,6,7,8,8};

    int a=firstOcc(arr, 4);
    int b=secondOcc(arr, 4);

    System.out.print(a+" "+b);

  }
}