package searchAlgorithms;


public class LinearSearch {
    public static void main(String[] args) {
        LinearSearch ls = new LinearSearch();

        int[] nums = {3, 9, 5, 1, 7, 4, 2};

        int target = ls.linearSearch(nums, 2);
        if(target != -1) {
            System.out.println("The target at index : " + target);
        }
        else {
            System.out.println("The value is not available");
        }

    }

    public int linearSearch(int[] array, int target) {

        int n = array.length;
        for(int i = 0; i < n; i++) {
            if(array[i] == target) {
                return i;
            }
        }

        return -1;
    }

}
