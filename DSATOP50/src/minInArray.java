public class minInArray {
    public static void main(String[] args) {
        int[] a = {6,1,8,3,9,2};
        int min = a[0];
        for(int i = 0; i <a.length; i++){
            System.out.println("i th position" + i + "is value:" + a[i]);
            if(a[i] < min){
                min = a[i];
                System.out.println("min" + min);
            }
        }
        System.out.println("The final min = " + min);
    }
}
