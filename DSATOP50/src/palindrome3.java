public class palindrome3 {
    public static void main(String[] args) {
        int a =234565432;
        palindrome3 obj = new palindrome3();
        obj.palindrome(a);
    }
    public void palindrome(int temp ){
        int bal = temp;
         int res = 0; int rem = 0;
        while(bal != 0) {
             rem = bal % 10;
             res = (res * 10)+rem;
             bal = bal / 10;
        }
        if (res == temp ){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
