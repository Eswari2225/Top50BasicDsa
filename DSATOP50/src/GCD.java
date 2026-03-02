public class GCD {
    public static void main(String[] args) {
        int a =56;
        int b =36;
        if(a > b){
            int temp = a;
            a = b;
            b = temp;
        }
        int c = b - a;
        if(a%c == 0 && b%c == 0){
            System.out.println("GCD = " + c);

        }
        else{
            int gcd = 1;
            for(int i = 2; i < c ; i++){
                if(c%i == 0){
                    if(a%i == 0 && b%i == 0){
                        gcd = i;
                    }
                }
            }
            System.out.println("GCD : " + gcd);


        }
    }
}
