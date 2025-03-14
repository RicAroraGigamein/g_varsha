public class ArrayPattern1{
    
public static int maxsubArraySum(int[] nums){
    // if(nums==null || nums.length==0){
    //     throw new illegal
    // }

    int maxValue=nums[0];
    int exactMax=nums[0];

    for(int i=1;i<nums.length;i++){
        exactMax=Math.max(nums[i],exactMax+nums[i]);
        maxValue=Math.max(maxValue,exactMax);
    }
    return maxValue;

}
    public static void main(String[] args) {
        int[] array={-2,1,-3,2,4,-1,2,-5,4};

        int maxSum=maxsubArraySum(array);
        System.out.println(maxSum);
    }
}