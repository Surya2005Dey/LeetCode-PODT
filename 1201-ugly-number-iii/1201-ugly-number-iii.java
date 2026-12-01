// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {
//         int minNum=Math.min(a,Math.min(b,c));
//         int targetNum=0;
//         while(n>0){
//             if(minNum%a==0 || minNum%b==0 || minNum%c==0){
//                 n--;
//                 targetNum=minNum;
//             }
//             minNum++;
//         }
//         return targetNum;
//     }
// }

class Solution {
    private long ab, bc, ac, abc;
    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
    public long count(long N,long a,long b, long c){
        long res= N/a + N/b + N/c -N/ab - N/bc -N/ac + N/abc;
        return res;
        
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
       ab=lcm(a,b);
       bc=lcm(b,c);
       ac=lcm(a,c);
       abc=lcm(ab,c);

         long l = 1, r = 2_000_000_000L, result = r;
         while(l<=r){
           long mid=l+(r-l)/2;
            if(count(mid,a,b,c)>=n){
                result=mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
         }

         return (int)result;
    }
}

//Done