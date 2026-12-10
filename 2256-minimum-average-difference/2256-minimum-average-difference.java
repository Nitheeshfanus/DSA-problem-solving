class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n= nums.length;
        long[] prefix= new long[n];
        long[] suffix= new long[n];

        prefix[0]= nums[0];
        for(int i=1; i<n; i++){
            prefix[i]= prefix[i-1] + nums[i];
        }
        suffix[n-1] = nums[n-1];
        for(int i= n-2; i>=0; i--){
            suffix[i]= suffix[i+1] + nums[i];
        }
        long ans= Long.MAX_VALUE;
        int index= 0;
        for(int i=0; i<n; i++){
            long left = prefix[i] / (i + 1);
            long right = (i == n - 1) ? 0 :
                        suffix[i + 1] / (n - i - 1);

            long temp = Math.abs(left - right);
            if(temp < ans){
                ans= temp;
                index= i;
            }
        }
        return index;
    }
}