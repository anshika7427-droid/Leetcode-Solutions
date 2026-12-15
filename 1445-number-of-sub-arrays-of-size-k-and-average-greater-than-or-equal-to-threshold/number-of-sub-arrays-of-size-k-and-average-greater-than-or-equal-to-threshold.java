class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int count = 0;
        for(int i = 0 ; i < n - k + 1 ; i++){
            int current_sum = 0;
            for(int j = i ; j < i + k ; j++){
                current_sum += arr[j];
            }
            if(current_sum >= k * threshold){
                count++;
            }  
        }
        return count;
        // int n = arr.length ;
        // int count = 0 ;
        // int sum = 0;
        // for(int i = 0 ; i < k ; i++){
        //     sum = sum + arr[i];
        // }
        // if(sum >= threshold * k){
        //     count++;
        // }

        // for(int i = k ; i < n ; i++){
        //     sum = sum - arr[i-k] + arr[i];

        //     if(sum >= threshold * k){
        //         count++;
        //     }
        // }

        // return count;
    }
}