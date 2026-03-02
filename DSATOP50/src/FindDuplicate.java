public class FindDuplicate {
    public static void main(String[] args) {
        int[] a = {5,1,2,1,6,3,5,7,2};
        for(int i = 0; i < a.length; i++){
            for(int j = i+1; j < a.length ; j++){
                if(a[i] == a[j]){
                    System.out.println(a[j]);
                }
            }
        }
    }
}
