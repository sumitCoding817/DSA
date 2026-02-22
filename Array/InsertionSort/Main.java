public class Main{
    public static void main(String args[]){
        int arr[]={7,4,5,1,3,8};

        //insertion short

        for(int i=0;i<arr.length;i++){
            for(int j=i;j>0;j--){
                if(arr[j]<arr[j-1]){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                }else{
                break;
                }
            }
        }
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}