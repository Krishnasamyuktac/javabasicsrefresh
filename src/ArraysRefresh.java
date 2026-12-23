public class ArraysRefresh {
    
    public static void main(String[] args) {
       int[] nums = {3, 9, 15, 18, 10};
       printAllElements(nums);
       sumOfAllElements(nums);
       printEvenorOdd(nums);
   
    }

    public static void printAllElements(int[] nums){
          
          for(int num: nums) {
            System.out.println(num);
          }
    }

    public static void sumOfAllElements(int [] nums){
          
          int temp = 0;
          for(int i=0; i<=nums.length-1; i++){

            temp = temp+nums[i];
            
          }
          System.out.println("Sum of nums is: " +temp);
    }  

    public static int[] reverseArray(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        return nums;
    }

        public static void printEvenorOdd(int [] nums){
          
          for(int num: nums){

            if(num % 2 == 0) {
              System.out.println("Even number: " +num);
            } else {
              System.out.println("odd number: " +num);
            }
          }
    }  
}