public class swap1 {
    public static void main(String[] args) {
        int a = 6;
        int b = 9;
        int temp = 0;

        swap1 obj = new swap1();
        obj.swapWithoutThirdVariable(a,b,temp);
        obj.swapWithThirdVariable(a,b,temp);
    }

    public void swapWithThirdVariable(int a, int b, int temp){
        System.out.println("Before");
        System.out.println("a " + a);
        System.out.println("b " + b);

        temp = a;
        a = b;
        b = temp;
        System.out.println("After");

        System.out.println("a " + a);
        System.out.println("b " + b);
    }

    public void swapWithoutThirdVariable(int a, int b, int temp){
        System.out.println("Before");
        System.out.println("a " + a);
        System.out.println("b " + b);
        a = a-b;
        b = a+b;
        a = b - a;


        System.out.println("After");
        System.out.println("a " + a);
        System.out.println("b " + b);
    }
}
