@FunctionalInterface
interface squ{
    int square(int n);
}
class Solution {
    public static int square(int n) {
        // code here
        squ s=(a)->a*a;
        return s.square(n);
    }
}