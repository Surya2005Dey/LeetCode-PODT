// class Solution {
//     public long maxProduct(int[] nums) {
//         int n=nums.length;

//         long fb=nums[0];
//         long sb=0;
//         for(int i=1;i<n;i++){
//             if(Math.abs(nums[i])>=Math.abs(fb)){
//                 sb=fb;
//                 fb=nums[i];
                
//             }else if( Math.abs(nums[i])>Math.abs(sb)){
//                 sb=nums[i];
//             }
//         }
//         long product=fb*sb;
//         if(fb<0 && sb<0){
//             product*=100000;
//         }else if((fb>0 && sb<0)|| (fb<0 && sb>0)){
//             product*=(-100000);

//         }else{
//             product*=100000;
//         }
//         return product;
//     }
// }

class Solution {
    public long maxProduct(int[] nums) {
        long fb = nums[0];
        long sb = 0;
        for (int i = 1; i < nums.length; i++) {
            if (Math.abs((long) nums[i]) >= Math.abs(fb)) {
                sb = fb;
                fb = nums[i];
            }
            else if (Math.abs((long) nums[i]) > Math.abs(sb)) {
                sb = nums[i];
            }
        }
        long product = fb * sb;

        return Math.abs(product) * 100000;
    }
}
