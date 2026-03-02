public class maxInArray {
    public static void main(String[] args) {
        int[] a = {6,8,3,9,2};
        int max = a[0];
        for(int i = 0; i <a.length; i++){
            System.out.println("i th position" + i + "is value:" + a[i]);
            if(a[i] > max){
                max = a[i];
                System.out.println("max" + max);
            }
        }
        System.out.println("The final Max = " + max);

    }
}
