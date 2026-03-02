public class strong {
    public static void main(String[] args) {
        int a = 12;
        strong sc = new strong();
        sc.findStrong(a);
    }
    public void findStrong(int a){
        int rem =0; int newn = 0;
        int temp = a;
        while(temp > 0){
            rem = temp % 10;
            newn += fact(rem);
            temp/=10;
        }
        System.out.println(newn);
        if(a == newn){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("not a strong number");
        }
    }

    public int fact(int n ){
        if(n < 1){
            return 1;
        }
        return n *fact(n-1);
    }
}
