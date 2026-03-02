public class BinarySearch {
    public static void main(String[] args) {
        BinarySearch bs = new BinarySearch();
        int[] array1 = {1,2,3,4,5,6,7,8,9,10,11,12,33,44,55,66,77,88,99,100,111,222,333,444,555,666};
        int target = 44;
        int ans = bs.BS(array1,target);
        System.out.println("The target " + target + "found in location " + ans) ;
    }

    public int BS(int[] array1,int target){
        int start = 0;
        int end = array1.length - 1;
        int count = 0;
        while(start <= end) {
            int mid = (start + end) / 2;
            System.out.println(start + " " + end + " " + mid);
            if (array1[mid] == target) {
                count = 1;
                return mid;
            } else if (array1[mid] < target) {
                start = mid + 1;
            } else if (array1[mid] > target) {
                end = mid - 1;
            }
        }
        return -1;
    }
}
