public class Mergesort{

    public void merge (Comparable a[], int lo, int mid, int hi){

    }

    private boolean less (Comparable v, Comparable w){
        return v.compareTo(w)<0;
    }

    private void exch(Comparable[] a, int i, int j){
        Comparable t= a[i]; a[i]= a[j]; a[j]= t;
    }
}