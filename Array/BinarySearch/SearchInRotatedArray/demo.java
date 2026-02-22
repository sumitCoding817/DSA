public class demo{
  public static int search(int arr[],int target){
    int start=0,end=arr.length;
    while(start<=end){
      int mid=start+(end-start)/2;
      if(arr[mid]==target){
        return mid;
      }
    }


    return -1;
  }
  public static void main(String args[]){
    int arr[]={4,5,6,7,0,1,3};
    int target=0;
    int result=search(arr,target);
    System.out.print("Index of the target: "+result);
  }
}