package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int n = 299, digits = 3;
        int[] a = {0,0,0,0,0,0,0,0,0};
        double k = 1d;
        int i = 0;
        for(; k >= 1; i++) {
        	if (i == 9) {
        		i = 10;
        		break;}
        	k = n/Math.pow(10, i);
        	a[8-i] = ((int) k) - (10 * ((int) (n/Math.pow(10,i+1))));}
        digits = i-1;
        System.out.println("digits = " +digits);
        System.out.println("a =");
	    for (int j = 0; j < 9; j++) {
		    System.out.println(a[j]);}
        }
	}
