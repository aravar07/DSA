class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        if(target>x+y){
            return false;
        }
        return target%gcd(x,y)==0;

    }
    public int gcd(int x, int y){
        if(y==0){
            return Math.abs(x);
        }
        return gcd(y,x%y);
    }
}