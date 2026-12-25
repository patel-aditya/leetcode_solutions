class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}


/**
// we know that only perfect square will clicked odd time because divisor always come in pair 
// 1. [1, 1];
// 2. [1, 2];
// 3. [1, 3];
// 4. [1, 4], [2, 2];
// 5. [1, 5];
// 6. [1, 6], [2, 3];
// 7. [1, 7];
// 8. [1, 8], [2, 4];
// 9. [1, 9], [3, 3];

class Solution {
    public int bulbSwitch(int n) {
        int res = 0;
        for(int i= 1; i <= n; i++){
            if(i * i <= n) res++;
            else break;
        }
        return res;
    }
}
 */
/**
class Solution {
    public int bulbSwitch(int n) {
        int res = 0;
        for(int i= 1; i <= n; i++){
            // check bulb is on or off if gedDivisor(i) is off means that bulb is on
            if(getDivisor(i) % 2 == 1) res++;
        }
        return res;
    }
    
    // find how may time we click on button if we click on button even time mean its off and if odd time mean its on
    public int getDivisor(int n){
        int count = 0;
        for(int i = 1; i <= n; i++){
            if(n % i == 0) count++;
        }
        return count;
    }
}
 */