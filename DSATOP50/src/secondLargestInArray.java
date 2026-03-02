import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;

public class secondLargestInArray {
    public static void main(String[] args) {
        int[] a = {6, 1, 8, 22,27, 5, 2,27};

        System.out.println("Before sort");
        for (int num : a) {
            System.out.println(num);
        }

        secondLargestInArray obj = new secondLargestInArray();
        System.out.println("Method 1 ");
        obj.toSorts(a);

        System.out.println("After Sort");
        for (int num : a) {
            System.out.println(num);
        }

        int pos = 2;
        System.out.println("pos of " + pos+ "is"+a[pos - 1]);
        System.out.println("End");
        obj.withDuplicate(a);



    }
        public void toSorts(int[] a){
            for(int i = 0; i<a.length; i++){
                for(int j  = i+1; j<a.length; j++){
                    if(a[i] < a[j]){
                        int temp = a[i];
                        a[i] = a[j];
                        a[j] = temp;
                    }
                }
            }
        }

        public void withDuplicate(int[] a){
            int max = 0;
            int max2 = 0;

            for(int i = 0; i<a.length; i++){
                if(a[i] > max){
                    int temp = a[i];
                    a[i] = max;
                    max = temp;
                } else if ((a[i] < max) && a[i] > max2) {
                    int temp = a[i];
                    a[i] = max2;
                    max2 = temp;
                }
            }
            System.out.println("max " + max);
            System.out.println("max2 " + max2);
        }


}
