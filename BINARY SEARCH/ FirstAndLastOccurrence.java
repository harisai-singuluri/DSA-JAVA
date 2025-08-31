package BINARYSEARCH;

class FirstAndLastOccurrence{
    public int[] SearchRange(int[] nums,int target){
        int n = nums.length;
         int first = -1; // means empty
         int last = -1;
         for(int i = 0;i<n;i++){
            if(nums[i] == target){
                if(first == -1){
                    first = i;
                }
                last = i;
         }
         }
         return new int[] {first,last};
    }
    public static void main(String[] args){
        int[] nums = {1,2,4,8,8,8,9};
        int target = 8; 
        FirstAndLastOccurrence obj = new  FirstAndLastOccurrence();
        int[] result = obj.SearchRange(nums,target);
        System.out.println("First occurence" + result[0]);
        System.out.println("Lastoccurence" + result[1]);
    }
}