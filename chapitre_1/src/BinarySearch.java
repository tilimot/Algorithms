public class BinarySearch {
    int[] givenList;

    public BinarySearch(int[] givenList){
        this.givenList = givenList;
    }

    public int search(int searched){
        /*
        * Search on a ordered list containing only positive numbers
        * */

        int high = this.givenList.length-1;
        int low = 0;

        boolean elementNotFound = true;

        while(low<=high){
            int middle = low + ((high-low)/2);
            if (this.givenList[middle]==searched){
                elementNotFound=false;
                return middle;
            }
            else if (this.givenList[middle] > searched){
                high=middle;
            }
            else if (this.givenList[middle] < searched){
                low=middle;

            }
        }

        return -1;
    }
}
