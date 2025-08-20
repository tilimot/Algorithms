package algs.chapitre_2.course;

public class SelectionSort {
    public void sort(Comparable[] a){
        int length = a.length;

        for (int i=0; i<length-1; i++){
            int smallest = i;
            for (int j=i+1; j<length; i++){
                if(less(a[j],a[smallest])){
                    smallest = j;
                    exch(a, j, smallest);
                }
            }
        }
    }

    private static boolean less(Comparable v, Comparable w) {
        return v.compareTo(w) < 0;
    }

    private static void exch(Comparable[] a, int i, int j){
        Comparable t= a[i];
        a[i] = a[j];
        a[j] = t;
    }

}
