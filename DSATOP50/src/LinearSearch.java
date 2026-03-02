public class LinearSearch {
    public static void main(String[] args) {
        int[]  a= {1,6,2,8,4};
        int target = 8;
        int location = -1;
        for (int i = 0; i < a.length; i++) {
            if(a[i] == target){
                location = i;
            }
        }
        System.out.println("Location: " + location );
    }

}
