public class perfec {
    public static void main(String[] args) {
        int n = 8128;
        int total = 0;
        perfec obj = new perfec();
        obj.method1(n,total);
        obj.method2(n,total);
    }

    public void method1(int n , int total){
        for(int i = 1; i <= n/2; i++){
            if(n % i == 0){
                total +=i;
            }
        }
        System.out.println(total);
        if(total == n){
            System.out.println("Perfect");
        }
        else{
            System.out.println("not a Perfect");
        }
    }

    public void method2(int n , int total)
    {
        total +=1;
        for(int i = 2; i*i <= n; i++){
            if(n % i == 0){
                total +=i;
                if (i != n/i) {
                    total += n / i;
                }

                }
            }
        System.out.println(total);
        if(total == n){
            System.out.println("Perfect");
        }
        else{
            System.out.println("not a Perfect");
        }
    }

}
