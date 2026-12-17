
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] arr = new int[n-1];

        for(int i=0; i<n-1; i++){
            arr[i] = nums[i+1] - nums[i];
        }

        int[] left = new int[n-1];
        int[] right = new int[n-1];

        // Build left array
        left[0] = 1;

        for(int i=1; i<n-1; i++){
            if(arr[i] == arr[i-1]){
                left[i] = left[i-1] + 1;
            }
            else{
                left[i] = 1;
            }
        }

        // Build right array
        right[n-2] = 1;

        for(int i=n-3; i>=0; i--){
            if(arr[i] == arr[i+1]){
                right[i] = right[i+1] + 1;
            }
            else{
                right[i] = 1;
            }
        }

        // Maximum without replacement
        int ans = 2;

        for(int i=0; i<n-1; i++){
            ans = Math.max(ans, left[i] + 1);
        }

        // Try replacing each element
        for(int i=0; i<n; i++){

            // Replace first element
            if(i == 0){
                ans = Math.max(ans, right[1] + 2);
            }

            // Replace last element
            else if(i == n-1){
                ans = Math.max(ans, left[n-3] + 2);
            }

            else{

                // Extend only left side
                if(i >= 2){
                    ans = Math.max(ans, left[i-2] + 2);
                }

                // Extend only right side
                if(i <= n-3){
                    ans = Math.max(ans, right[i+1] + 2);
                }

                // Connect both sides
                int gap = nums[i+1] - nums[i-1];

                if(gap % 2 == 0){

                    int d = gap / 2;

                    int l = 0;
                    int r = 0;

                    if(i >= 2 && arr[i-2] == d){
                        l = left[i-2];
                    }

                    if(i <= n-3 && arr[i+1] == d){
                        r = right[i+1];
                    }

                    ans = Math.max(ans, l + r + 3);
                }
            }
        }

        return Math.min(ans, n);
    }
}
