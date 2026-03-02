public class amstrong {
    public static void main(String[] args) {
        int n = 153;
        amstrong onj = new amstrong();
        onj.amst(n);
    }

    public void amst(int n){
        System.out.println(n);
        int rem = 0; int newn = 0;
        int tempn = n;

        while(tempn > 0){
            rem = tempn % 10;
            newn += rem * rem * rem;
            tempn /=10;
        }
        if(n == newn){
            System.out.println("amstrong");
        }
        else{
            System.out.println("Not a amstrong");
        }

    }
}
