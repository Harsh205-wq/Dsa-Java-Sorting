/*
 Given an Array where all the elements are sorted in increasing order
  except two swapped elements,sort it in linear time.Assume there is no duplicates in the array

  Input:A[]={3,8,6,7,5,9,10};
  Output: A[]={3,5,6,7,8,9,10}

*/

public class Question1 {
    static void PrintArray(int []nums){
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }
    static void sortArray(int [] num){
        int x=-1;
        int y=-1;
        if(num.length<=1){ // corner cases
            return;
        }
        for(int i=1;i<num.length;i++){
           if(num[i-1]>num[i]){
              if(x==-1){ // first conflit
                x=i-1;
                y=i;
              }
              else{
                y=i;
              }
           }
        }
        int temp=num[x];
        num[x]=num[y];
        num[y]=temp;
    }
    public static void main(String[] args) {
        int [] num={3,8,6,7,5,9,10};
        sortArray(num);
        PrintArray(num);

    }
}
