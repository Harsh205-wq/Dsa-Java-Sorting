public class problem2 {
    static void sortFruits(String[] fruits) {
        int n = fruits.length;
        for(int i=0;i<n;i++){
            int min_idx=i;
            for(int j=i+1;j<n;j++){
                if (fruits[j].compareTo(fruits[min_idx]) < 0) {
                    min_idx = j;
                }
            }
            String temp=fruits[i];
            fruits[i] = fruits[min_idx];
            fruits[min_idx] = temp;
        
        }
        for(String fruit : fruits) {
            System.out.println(fruit+" ");
        }
    }
    public static void main(String[] args) {
        String [] fruits={"apple", "banana", "cherry", "date", "elderberry"};
        sortFruits(fruits);
    }
}
