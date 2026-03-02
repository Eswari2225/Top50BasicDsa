public class lcm {
    public static void main(String[] args) {
        int a = 2;
        int b = 7;
        lcm obj = new lcm();
        System.out.println("b value"+ b);
        int temp = 0;
        if(a > b){
            temp = a;
            a = b;
            b =temp;
        }        System.out.println("b value"+ b);
        if( b%a == 0){
            System.out.println("LCM IS :" + b);
        }
        else{
            int i = 1;
            int bb = b;
            while(i != 0){
                b = bb * i;
                System.out.println("b value is" + b);
                if(b%a == 0){
                    System.out.println("LCM IS :" + b);
                    i =0;
                }
                else{
                    i++;
                }
            }
        }
    }
}
