import java.sql.SQLOutput;
import java.util.Arrays;

public class checkEqualArray {
    public static void main(String[] args) {
        int[] a = { 8,2,5,3};
        int[] b = { 8,2,5,1};
        Arrays.sort(a);
        Arrays.sort(b);
        String result = "";
        for(int i = 0; i< a.length; i++){
            if(a[i] != b[i]){
                result = "Not equal";
            }
            else{
                result = "equal";
            }
        }
        System.out.println(result);
    }
}
