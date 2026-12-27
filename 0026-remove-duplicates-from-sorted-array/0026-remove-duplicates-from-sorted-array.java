class Solution {
    public int removeDuplicates(int[] nums) {

    int i = 0 , j = 1 , n = nums.length;
    
    while(j < n ) {
        if(nums[i] == nums[j]) {
            j++;
        }
        else{
            //no match
            i++;
            nums[i] = nums[j];
            j++;
        }
    }

    return i + 1;

        /*
        Map<Integer , Integer> number = new HashMap<>();
        int k = 0;
        for(int i = 0; i < nums.length;i++) {
            if(!number.containsKey(nums[i])) {
                number.put(nums[i], 1);
                nums[k]  = nums[i];
                k++;
            }
        }
        return k;
        */
        
    }
}
