class Solution {
    public int waysToMakeFair(int[] nums) {
        int even[]=new int[nums.length];
        int odd[]=new int[nums.length];
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(i%2==0){
                even[i]=nums[i];
            }else{
                odd[i]=nums[i];
            }
        }
        for(int i=1;i<n;i++){
            even[i]+=even[i-1];
            odd[i]+=odd[i-1];
        }
        int count=0;
        for(int i=0;i<n;i++){
            int leftodd=(i==0)?0:odd[i-1];
            int lefteven=(i==0)?0:even[i-1];

            int rightodd=odd[n-1]-odd[i];
            int righteven=even[n-1]-even[i];

            int rightCount=lefteven+rightodd;
            int leftCount=leftodd+righteven;
            if(rightCount==leftCount){
                count++;
            }
        }
        return count;
    }
}