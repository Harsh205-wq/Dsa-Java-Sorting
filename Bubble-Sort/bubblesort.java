public class bubblesort {

    static void bubblesort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean flag=false;// means no swapping happend
            for (int j = 0; j < n - i - 1; j++) {
                // last i elements are already in sorted position so no need to check them
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    flag=true;// some swap happen
                }
            }
            if(flag==false){// have any swap happen
                return;
            }

        }
    }

    public static void main(String[] args) {
        int[] a = { 7, 6, 5, 4, 3 };
        bubblesort(a);
        for (int i : a) {
            System.out.print(i + " ");

        }
    }

}