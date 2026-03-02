public class bubbleSort {
    public static void main(String[] args) {
        int[] array = {5,2,1,3,4};
        for(int i=0; i<array.length ;i++){
            for (int j = 0; j < array.length -i-1; j++) {
                System.out.println("j: " + array[j] + "   j+1: " + array[j+1]);
                if(array[j] > array[j+1]){
                    System.out.println("swap");
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    System.out.println("j: " + array[j] + "   j+1: " + array[j+1]);
                }
            }
        }
        for(int i:array){
            System.out.println(i);
        }

    }
}
