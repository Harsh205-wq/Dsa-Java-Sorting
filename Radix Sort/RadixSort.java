public class RadixSort {
     static int findMax(int [] arr){
        int mx=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
    static void DisplayArray(int[] arr){
        for(int val:arr){
            System.out.print(val+" ");
        }
    }
      static void CountSort(int [] arr,int place){
        int n=arr.length;
        int [] output=new int[n];
        int[] count=new int[10]; // frequency array

        for(int i=0;i<arr.length;i++){
            count[(arr[i]/place)%10]++;
        }
        // make prefix sum array of count(frequency) array
        for(int i=1;i<count.length;i++){
            count[i]+=count[i-1];
        }
        // find the index of each element in the original array and put it in the output array

        for(int i=n-1;i>=0;i--){
            int idx=count[(arr[i]/place)%10]-1;
            output[idx]=arr[i];
            count[(arr[i]/place)%10]--;
        }

        // copy all elements of output to arr
        for(int i=0;i<n;i++){
            arr[i]=output[i];
        }

    }
    static void RadixSort(int [] arr){
        int mx=findMax(arr);
        // apply counting sort to sort element based on place value
         for(int place=1;mx/place>0;place*=10){
            CountSort(arr,place);
         }
    }
   public static void main(String[] args) {
       int [] arr={3,221125,33335,3337,29,110};
       RadixSort(arr);
       DisplayArray(arr);
   } 
}
