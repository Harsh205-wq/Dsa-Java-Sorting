// Basic-principles:
//take one element from the unsorted array,iterate through the sorted array and find the right place for it
//insert it there, repeat until the unsorted array is empty
public class sort {
    static void insertionSort(int[] arr) {
        int n= arr.length;
        for (int i = 1; i < n; i++) {
            int j=i;
            while (j>0 && arr[j] < arr[j-1] ) {
                //swap the elements
                int temp= arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;

            }

        }
    }

    public static void main(String[] args) {
        int [] arr = {5, 2, 9, 1, 5, 6};
        insertionSort(arr);
        for(int i=0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

}
// time complexity: O(n^2) in the worst case, best case is O(n),avarage case is O(n^2)
// space complexity: O(1) since we are not using any extra space
