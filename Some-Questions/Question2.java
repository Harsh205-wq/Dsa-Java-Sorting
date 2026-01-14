/*

Given an array of positive and negative integrs,segregate them in 
linear time and constant space.the output should print all negative
numbers , followed by all positive number


*/
public class Question2 {
     static void PrintArray(int []nums){
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }

    static void partition(int [] num){
        int l=0;
        int r=num.length-1;
        while (l<r) {
            while (num[l]<0) {
                l++;
            }
            while (num[r]>=0) {
                r--;
            }
            if(l<r){
                int temp=num[l];
                num[l]=num[r];
                num[r]=temp;
                l++;
                r--;
            }
        }
    }
  public static void main(String[] args) {
    int[] num={-13,20,7,8,-4,-13,11,10};
    partition(num);
    PrintArray(num);
  }  
}
