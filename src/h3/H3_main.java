package h3;
public class H3_main {
    public static void main(String[] args) {
        int[] a = {1,1,2,2,3,3,4,4,5,5,6,6,7,7,8,8,9,9,0,0};
        int[] b = {1,2,1,3,2,4,3,5,4,6,5,7,6,8,7,9,8,0,9,0};
        compareArraysVal(a, b);
        System.out.println(compareArraysVal(a, b));
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        int nummer;
        int zaehlerA = 0;
        int zaehlerB = 0;
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            nummer = a[i];
            for (int r = 0; r < a.length; r++) {
                if (nummer == a[r]) {
                    zaehlerA += 1;
                }
            }
            for (int r = 0; r < b.length; r++) {
                if (nummer == b[r]) {
                    zaehlerB += 1;
                }
            }
            if (zaehlerA != zaehlerB) {
                return false;
            }
            zaehlerA = zaehlerB = 0;
        }
        return true;
    }
}