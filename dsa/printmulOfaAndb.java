package dsa;

public class printmulOfaAndb {
    public static void main(String[] args) {
        int a =2; int b=10;
        int size = Math.abs(b-a)+1;
        int res[] = new int[size];

        for(int i=a; i<=b; i++){
            if(i%2==0|| i%5==0){
                res[i-a] =1;
            }
        }

        for(int i=a; i<=b; i++){
            if(res[i-a] == 1){
                System.err.println(i);
            }
        }
    }
}
