public class QuickSort {

    public static void quickSort(int arr[], int start, int end){
        if(start>=end){
            return;
        }
        int pivIndex=Partition(arr,start,end);

        quickSort(arr,start,pivIndex-1);
        quickSort(arr,pivIndex+1,end);  
    }

    public static int Partition(int arr[],int start,int end){
        int pivot=arr[end];
        int i=start-1;

        for(int j=start;j<end;j++){
            if(arr[j]<=pivot){
                i++;
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp=pivot;
        arr[end]=arr[i];
        arr[i]=temp;
        return i;
    }

    public static void display(int arr[]){
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args){
        
        int arr[]={3,6,1,8,10,5,9,18,4};
        quickSort(arr,0, arr.length-1);
        display(arr);
    }
}
