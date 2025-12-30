package college;

public class LCFandHCF {
    public static int ans(int a, int b){
        if(b==0){
            return a;
        }else{
            return ans(b, a%b);
        }
    }
    public static void main(String[] args) {
        int a = 40;
        int b = 20;
        int ans = ans(a, b);
        System.out.println(ans);
        //GCD(a,b)=GCD(b,amodb)
    }
}
