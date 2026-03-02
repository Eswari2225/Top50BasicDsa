public class reverseNumber {
    public static void main(String[] args) {
        reverseNumber obj = new reverseNumber();
        int n = 123;
        obj.findReverse(n);
    }

    public void findReverse(int n){
        System.out.println("The original number" + " "+ n);
        int rem = 0; int bal = n; int newn = 0;

        while(bal != 0){
            rem = bal % 10;
            newn = (newn*10)+rem;
            bal = bal/10;

        }
        System.out.println("The reversed number "+ newn);
    }
}

