public class FindMissing {
    static int findMissing(int arr[], int n) {
    long total = (long) n * (n + 1) / 2;
    long sum = 0;
    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }
    return (int) (total - sum);
}
public static void main(String[] args) {
    
}
}
