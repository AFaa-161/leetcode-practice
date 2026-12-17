class Solution {
    public int search(int[] nums, int target) {
        int min=minSearch(nums);
        if(target>=nums[min]&&target<=nums[nums.length-1]){
           return bsearch(nums,min,nums.length,target);
        }else{
           return bsearch(nums,0,min,target);
        }
    }
    public int bsearch(int[] nums,int left,int right,int target){
         

        while(left<=right){
            int mid=(left+right)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return -1;
    }

    public int minSearch(int[] nums){
        int l=0;
        int r=nums.length-1;
        while(l<r){
            int mid=(l+r)/2;
            if(mid>0 && nums[mid]<nums[mid-1]){
                return mid;
            }else if(nums[mid]>nums[nums.length-1]){
                l=mid+1;
            }else{
                r=mid-1;
            }
           
        }
         return l;
    }
}