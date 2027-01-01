class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int n = nums.length;
        if(n == 1){
            res.add(nums[0]);
            return res;
        }
        int maj1 = Integer.MIN_VALUE;
        int maj2 = Integer.MIN_VALUE;
        int c1 = 0;
        int c2 = 0;
        for(int i = 0 ; i < n ; i ++){
            if(c1 == 0){
                maj1 = nums[i];
                c1 = 1;
            }
            if(nums[i] == maj1){
                c1 ++;
            }
            else if(c2 == 0){
                maj2 = nums[i];
                c2 = 1;
            }
            else if(nums[i] == maj2){
                c2 ++;
            }
            else{
                c1 --;
                c2 --;
            }
        }
        System.out.println(c1 + " " + c2);
        int count1 = 0;
        int count2 = 0;
        for(int num: nums){
            if(num == maj1){
                count1 ++;
            }
            else if(num == maj2){
                count2 ++;
            }
        }
        System.out.print(count1 + " " + count2);
        if(count1 > (n/3)){
            res.add(maj1);
        }
        if(count2 > (n/3)){
            res.add(maj2);
        }
        return res;
    }
}