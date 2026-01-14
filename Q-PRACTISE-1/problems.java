public class problems {
    static void solve(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if (arr[j]==0 && arr[j+1]!=0) {
                    int tem=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=tem;
                    
                }

            }
        }
        for(int val:arr){
            System.out.print(val+"");
        }

    }

    public static void main(String[] args) {

        int [] arr={0,5,0,3,4,2};
        solve(arr);
    }
}