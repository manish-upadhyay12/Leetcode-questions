class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int i= 0;
        while(i<nums1.length){
           
            int j = 0;

            while(j<nums2.length && nums1[i]!=nums2[j] ){
                j++;

            }
            j = j+1;
        boolean check = false;
            while(j<nums2.length){
                
                if(nums2[j]>nums1[i]){
                    nums1[i] = nums2[j];
                    check = true;
                    break;

                }
                j++;
            }
            if(check){
                i++;             
             }
             else{
                nums1[i] = -1;
                i++;
             }

        }
        return nums1;
    }
}