public class Demo{
  public static int findPeakIndex(int arr[]){
    int start=0,end=arr.length;
    while(start<=end){
      int mid=start+(end-start)/2;
      if(arr[mid]<arr[mid+1]){
        start=mid+1;
      }else{
        end=mid-1;
      }
    }
    return start;
  }
  public static void main(String args[]){
    int arr[]={1,3,20,4,1,0};
    int peakIndex=findPeakIndex(arr);
    System.out.println("Peak Element Index OF "+peakIndex);
    System.out.println("Peak Element Value OF "+arr[peakIndex]);
  }
}