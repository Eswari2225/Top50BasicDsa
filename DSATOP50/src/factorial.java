public class factorial {
    public static void main(String[] args) {
        int n = 5;
        factorial obj = new factorial();

        int ans = obj.factiterative(5);
        int ans1 = obj.fact(5);

        System.out.println(ans);
        System.out.println(ans1);

    }

    public int fact(int n ){
        if(n < 1){
            return 1;
        }
        return n *fact(n-1);
    }

    public int factiterative(int n){
        int ans = 1;
        for(int i =1; i<=n; i++){
            ans  *= i;
        }
        return ans;
    }
}
