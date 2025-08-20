package algs.chapitre_2.garbage;

public class QuickSortGarbage {
    public static void quickSort(Comparable[] a, int lo, int hi){
        if(hi<=lo) return;
        Comparable pivot = a[hi];

        int j = lo;
        int i = lo-1;

        while(j<hi){
            if (less(a[j], pivot)){
                exch(a,j,++i);
            }
            j++;
        }
        i++;
        exch(a,i,hi);

        quickSort(a, lo, i-1);
        quickSort(a,i+1, hi);

    }

    private static boolean less(Comparable v, Comparable w){
        return v.compareTo(w)<0;
    }

    private static void exch(Comparable[] a, int i, int j){
        Comparable t=a[i]; a[i]=a[j]; a[j]=t;
    }

}
