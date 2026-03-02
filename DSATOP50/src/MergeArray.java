public class MergeArray {
    public static void main(String[] args) {
        int[] a = {6,1,4,2,3};
        int[] b = {7,1,6,4};

        int total_size = a.length + b.length ;
        System.out.println("Total size:" + total_size);
        int[] result = new int[total_size];
        int k = a.length;
        for(int i = 0; i < a.length; i++){
            result[i] = a[i];
        }

        for(int j = 0; j<b.length; j++){
            result[k] = b[j];
            k++;
        }
        for(int i : result){
            System.out.println(i);
        }
    }
}
