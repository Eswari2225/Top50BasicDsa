public class sumOfDigit {
    public static void main(String[] args) {
        int a = 1234;
        int temp = a;
        System.out.println("Before" + a);
        int rem = 0; int newn = 0;
        while( temp!=0){
            rem = temp % 10;
            newn += rem;
            temp = temp / 10;
        }
        System.out.println("sum" + newn);
    }
}
