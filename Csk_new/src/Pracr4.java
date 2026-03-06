import java.util.Arrays;

public class Pracr4 {
    public static void main(String[] args) {
        int[] A={99,7,6,2,100,108,1};
        int target = 1;
        bubble(A);
        System.out.println("Sorted Array : " + Arrays.toString(A));

        int linearResult = linearSearch(A,target);
        System.out.println("Linear Search: Element found at index " + linearResult);

    }
    static void bubble(int[] arr) {
        int n=arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j=0;j<n-i-1;j++) {
                if (arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }
            System.out.println("Sorted Array Pass: "+i + Arrays.toString(arr));
        }
    }
    static void insertion(int[] arr) {
        for (int i=1;i<arr.length;i++) {
            int key=arr[i];
            int j=i-1;
            while (j>=0 && arr[j]>key) {
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
    }
    static int linearSearch(int[] arr, int x) {
        for (int i=0;i<arr.length;i++) {
            if (arr[i] == x)
                return i;
        }
        return -1;
    }
}