
public class lomutoPartition{
    public static int partition(int[] a, int low, int high){
        // case handling
        if (a == null) throw new IllegalArgumentException("array is null");
        if (a.length == 0) return 0;  
        if (low < 0 || high >= a.length) throw new IllegalArgumentException("bad bounds");
        if (low >= high) return low; 

        int pivot = a[high];
        int i = low;
        for (int j = low; j < high; j++){
            if (a[j] <= pivot){
                // swap
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;

                i++;
            }
        }

        int temp = a[i];
        a[i] = a[high];
        a[high] = temp; 
        return i;
    }

        public static void main (String[] args){
        int [] sorted = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        int test1 = partition(sorted, 0, sorted.length - 1);
        System.out.println("pivot index for sorted: " + test1);

        for (int i : sorted){
            System.out.print(i + " ");
        }
        System.out.println("\n");

        int [] empty = {};
        int test2 = partition(empty, 0, -1);
        System.out.println("pivot index for empty array: " + test2 + "\n");

        int [] unsorted = {84, 3, 7, 1, 9, 6, 2, 5};
        int test3 = partition (unsorted, 0, unsorted.length - 1); 
        System.out.println("pivot index for unsorted: " + test3); 
        
        for (int i : unsorted){
            System.out.print(i + " ");
        }

    }
}


