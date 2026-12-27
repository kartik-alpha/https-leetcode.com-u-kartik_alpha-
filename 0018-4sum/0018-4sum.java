
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        if (n < 4) return ans;

        Arrays.sort(nums);

        for (int i = 0; i < n - 3; i++) {
            // Skip duplicate values for the 1st element
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {
                // Skip duplicate values for the 2nd element
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                // 2. Two pointers 
                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum == target) {
                        ans.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;

                        while (left < right && nums[left] == nums[left - 1]) left++;
                        while (left < right && nums[right] == nums[right + 1]) right--;
                    } else if (sum < target) {
                        left++; 
                    } else {
                        right--; 
                    }
                }
            }
        }

        return ans;
    }
}





/*

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        
        Set <List<Integer>> set = new HashSet<>();
        int n =  nums.length;

        for(int i = 0; i < n-3;i++) {
            for(int j = i +1; j< n-2;j++) {
                for(int k = j +1;k<n-1;k++) {
                    for(int l = k + 1;l<n;l++) {


                        long sum = (long) nums[i] + nums[j] + nums[k]  + nums[l];

                        if(sum == target) {
                             List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                             Collections.sort(temp);
                             set.add(temp);
                        }


                     }
                }
            }
        }

        return new ArrayList<>(set);


        


    


        
    }
}

*/


