public class Main{
    public static void main(String args[]){
        int arr[]={1,6,2,3,10,7};

        for(int i=0;i<arr.length-1;i++){
            int index=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[index]){
                    index=j;
                }
            }
            int temp=arr[index];
            arr[index]=arr[i];
            arr[i]=temp;
        }

        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}