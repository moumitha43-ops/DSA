class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length-1;
        for(int i=0;i<numbers.length;i++){
            int add = numbers[low]+numbers[high];
            if(add==target){
                return new int[]{low+1,high+1};
            }
            else if(add>target){
                high--;
            }
            else{
                low++;
            }
        }return new int[]{-1,-1};
    }
}