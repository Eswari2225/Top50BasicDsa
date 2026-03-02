import java.util.ArrayList;
import java.util.Arrays;

public class removeDuplicate {
    public static void main(String[] args) {
        int[] a = {5,1,2,1,6,3,5,1,7,2};
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        ArrayList al = new ArrayList<>();
        for(int i = 0; i<a.length - 1; i++){
            int j = i+1;
            System.out.println("i:"+i + "j:" +j);
            if(a[i] != a[j]){
                al.add(a[i]);
                System.out.println(a[i]);
            }
        }
        System.out.println(al);
    }
}
