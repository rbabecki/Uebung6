package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9,0};
        int[] b = {0,9,8,7,6,5,4,3,2,1};
        isMirrorArray(a,b);
        System.out.println(isMirrorArray(a,b));
    }
    public static boolean isMirrorArray(int[] a, int [] b){
        if (a.length != b.length){
            return false;
        }
        for (int i = 0; i < a.length; i++){
            if (a[i] != b[a.length-i-1]){
                return false;
            }
        }
        return true;
    }
}