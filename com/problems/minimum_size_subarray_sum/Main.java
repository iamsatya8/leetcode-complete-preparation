package problems.minimum_size_subarray_sum;

public class Main {
    public static int minSubArrayLen(int target, int[] nums) {

        int l = 0;
        int r = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;
        while(r<nums.length){
            sum += nums[r];
            while(sum>=target){
                minLength = Math.min(minLength, r-l+1);
                sum -= nums[l];
                l++;
            }
            r++;
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength ;
    }

    public static void main(String[] args){
        int[] nums = {2,3,1,2,4,3};
        System.out.println(minSubArrayLen(7,nums));
    }
}
