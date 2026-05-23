import java.util.ArrayList;

public class factorial {
    public static void main(String[] args) {
        int n = 20;
        fact(n);
    }

    static void fact(int n){
        ArrayList<Integer> fact = new ArrayList<>();
        for(int i =1;i*i <= n;i++){
         if(n%i == 0){
            if(n / i == i){
                System.out.print(i + " ");
            }
            else{
                System.out.print(i + " ");
                fact.add(n/i);
            }
        }

        }

        for(int j = fact.size()-1;j>=0;j--){
            System.out.print(fact.get(j) + " ");
        }
    }
}
