public class CountSort {
    static void DisplayArray(int[] arr){
        for(int val:arr){
            System.out.print(val+" ");
        }
    }
    static int findMax(int [] arr){
        int mx=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
 
    static void BasicCountSort(int [] arr){
        int mx=findMax(arr);
        int[] count=new int[mx+1]; // frequency array
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int k=0;
        for(int i=0;i<count.length;i++){
            for(int j=0;j<count[i];j++){
                arr[k++]=i;
            }
        }
    }
    static void CountSort(int [] arr){
        int n=arr.length;
        int [] output=new int[n];
         int mx=findMax(arr);
        int[] count=new int[mx+1]; // frequency array
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        // make prefix sum array of count(frequency) array
        for(int i=1;i<count.length;i++){
            count[i]+=count[i-1];
        }
        // find the index of each element in the original array and put it in the output array

        for(int i=n-1;i>=0;i--){
            int idx=count[arr[i]]-1;
            output[idx]=arr[i];
            count[arr[i]]--;
        }

        // copy all elements of output to arr
        for(int i=0;i<n;i++){
            arr[i]=output[i];
        }

    }


    public static void main(String[] args) {
        int [] arr={1,2,3,3,5,5,7,9,0};
        // BasicCountSort(arr);
        CountSort(arr); 

        DisplayArray(arr);
    }
}
 