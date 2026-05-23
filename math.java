public class math {
    public static void main(String[] args) {
        int n = 40;
        int p = 3;

        System.out.println(rootOf(n, p));

    }

    public static double rootOf(int n,int p){
        int s =0;
        int e =n;

        double result = 0.0;
        while(s<=e){
            int m = s + (e-s)/2;
            if(m*m == n){
                return m;
            }
            if(m*m > n) {
                e = m-1;
            }
            else{
                s = m +1;
            }
        }
         
        result = e;
        double incr = 0.1;
        for(int i =0;i<p;i++){
            while (result*result < n) {
             result+= incr;
                
            }

            result-=incr;
            incr/=10;
        }

        return result;
    }
}
