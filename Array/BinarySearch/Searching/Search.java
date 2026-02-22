public class Search{
  public static void main(String args[]){
    int arr[]={10,20,30,40,50,60,70,80};
    int target=40;
    int ans=-1;
    int start=0;
    int end=arr.length-1;
    while(start<=end){
      int mid=start+(end-start)/2;
      if(arr[mid]==target){
          System.out.print(mid);
        break;
      }else if(arr[mid]<target){
        start=mid+1;
      }else{
        end=mid-1;
      }
    }

  }
}