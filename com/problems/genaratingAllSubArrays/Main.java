package problems.genaratingAllSubArrays;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> getSubArrays(int[] arr) {
        List<List<Integer>> list = new ArrayList<>();
        int n = arr.length;
        int start = 0;
        int end = n-1;
        while(start<=end){
            List<Integer> inlist = new ArrayList<>();
            inlist.add(arr[start]);
            list.add(inlist);
            for(int i=start+1;i<n;i++){
                List<Integer> iList = new ArrayList<>(list.get(list.size()-1));
                iList.add(arr[i]);
                list.add(iList);
            }
            start++;
        }
        return list;
    }
}
public class Main {
    public static void main(String[] args) {
        Solution obj = new Solution();
        int[] arr = {1, 2, 3};
        List<List<Integer>> result = obj.getSubArrays(arr);
        for (List<Integer> sub : result) {
            System.out.println(sub);
        }
    }
}
