public class Runningsum {
    public int[] runningSum(int[] nums) {
        int size = nums.length;
        int[] runningSum = new int[size];
        for(int i=0; i<size; i++){
            if(i==0){
                runningSum[i] = nums[i];
            }
            else{
                runningSum[i] = runningSum[i-1]+nums[i];
            }
        }
        return runningSum;
    }
}
