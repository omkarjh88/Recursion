public class PrintDecreasing {
    public static void printDecreasing(int n){
        System.out.println(n);
        if(n<=0){
            return;
        }
        printDecreasing(n-1);
    }
    public static void main(String[] args) {
        printDecreasing(5);

    }
}
