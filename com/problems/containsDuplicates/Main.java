package problems.containsDuplicates;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {

    static boolean containsDuplicates(int[] nums, int k){
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int val = nums[i];
            if(map.containsKey(val) && i - map.get(val)<=k){
                return true;
            }
            map.put(val, i);
        }
        return false;
    }

    public static void main(String[] args){
        int[] nums = {1,2,3,1,2,3};
        System.out.println(containsDuplicates(nums, 1));
    }
}
