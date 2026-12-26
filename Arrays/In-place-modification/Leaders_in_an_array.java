import java.util.*;
class Main {
    public static void main(String[] args) {
        int[] arr = {4, 22, 12, 4, 0, 2};
        List<Integer> res = new ArrayList<>();
        int max = arr[arr.length - 1];
        res.add(max);
        for(int i = arr.length - 2; i >= 0; i--){
            if(max < arr[i]){
                max = arr[i];
                res.add(max);
            }
        }
        Collections.reverse(res);
        System.out.print(res);
    }
}

// Time complexity - O(n)
// Space complexity - O(1)