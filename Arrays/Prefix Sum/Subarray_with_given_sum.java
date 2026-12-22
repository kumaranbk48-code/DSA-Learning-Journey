import java.util.Arrays;

public class SubarraySum {
    public static void main(String[] args) {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int target = 33;
        int n = arr.length;

        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        int[] result = new int[]{-1};

        for (int i = 0; i <= n; i++) {
            for (int j = i + 1; j <= n; j++) {
                if (prefix[j] - prefix[i] == target) {
                    result = new int[]{i + 1, j};
                    i = n; 
                    break;
                }
            }
        }

        System.out.println(Arrays.toString(result));
    }
}

