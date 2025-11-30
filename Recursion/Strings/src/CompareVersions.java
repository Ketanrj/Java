import java.util.Arrays;

public class CompareVersions {
    public static void main(String[] args) {
        String version1 = "1.0";
        String version2 = "1.0.0.0";

        String[] v1 = version1.split("\\.");
        String[] v2 = version2.split("\\.");

        int i = 0;
        int a;
        int b;
        while(i < v1.length || i < v2.length){
            a = (i > v1.length -1 ) ? 0 : Integer.parseInt(v1[i]);
            b = (i > v2.length - 1) ? 0 :  Integer.parseInt(v2[i]);

            if(a == b) {
                i++;
            }

            if(a > b){
                System.out.println(1);
            }

            if(b < a){
                System.out.println(-1);
            }

        }

        System.out.println(0);
    }
}
