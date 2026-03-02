public class Fibonacci {
        public static void main(String[] args) {
            int num = 5;
            Fibonacci p = new Fibonacci();
            String result = p.fibos(num);
            System.out.println(result);

        }
        public String fibos(int num){
            int a = 0;
            int b = 1;
            System.out.println(a);
            System.out.println(b);
            for(int i = 2; i<num; i++){
                int temp = a + b;
                System.out.println(temp);
                a = b;
                b = temp;

            }
            return("End");
        }

}
