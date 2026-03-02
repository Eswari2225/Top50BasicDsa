public class sumAndAvg {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        sumAndAvg obj = new sumAndAvg();
        int sum = obj.sum(a);
        obj.avg(a, sum);

    }

    public int sum(int[] a){
        int sum = 0;
        for(int i=0; i<a.length; i++){
            sum +=a[i];
        }
        return sum;
    }

    public void avg(int[] a, int sum){
        int avg = sum / a.length ;
        System.out.println("sum " + sum);
        System.out.println("avg " + avg);
    }
}
