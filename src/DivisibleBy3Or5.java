public class DivisibleBy3Or5 {
    public static void main(String[] args) {
        int[] nums1 = { 2, 8, 15, 18, 10 };
        int[] nums2 = { 2, 3, 7 };
        int[] nums3 = { 0 };
        int[] nums4 = {};
        System.out.println(printDivisibleBy3Or5(nums1));
        System.out.println(printDivisibleBy3Or5(nums2));
        System.out.println(printDivisibleBy3Or5(nums3));
        System.out.println(printDivisibleBy3Or5(nums4));
    }

    public static int printDivisibleBy3Or5(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        for (int num : nums) {
            if (num % 3 == 0 || num % 5 == 0) {
                return num;
            }
        }

        return -1;
    }
}