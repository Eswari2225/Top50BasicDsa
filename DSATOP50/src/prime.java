public class prime {
    public static void main(String[] args) {
        int a = 11;
        prime p = new prime();
        String result = p.primeOrNot(a);
        System.out.println(result);

    }
    public String primeOrNot(int a){
        if(a <=1){
            return("never be prime");
        }
        for(int i =2; i * i <= a; i++){
            if(a % i == 0){
                return("Not a Prime");
            }
        }
        return("Prime");
    }
}
