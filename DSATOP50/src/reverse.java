public class reverse {
    public static void main(String[] args) {
        reverse r = new reverse();
        int[] array1 = {1,2,3,7,8,9};
        int start = 0;
        int end = array1.length -1;

        while(start<= end){
            System.out.println("Before swap");
            System.out.println(array1[start]+" "+ array1[end]);
            r.swap(array1,start,end);
            System.out.println("After swap");
            System.out.println(array1[start]+" "+ array1[end]);

            start++;
            end--;
        }
        for(int i:array1){
            System.out.println(i);
        }

    }

    public  void swap(int[] array1,int start, int end){
       int temp = array1[start];
        array1[start] = array1[end];
        array1[end] = temp;
    }
}
