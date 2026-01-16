package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double test = potenz(2,8);
		System.out.println(test);
	}
	static double potenz(double b, int e) {
		if(e==0) {
			return 1;
		}
		if(e<0) {
			return potenz(b,e+1)/b;
		}
		else {
			return potenz(b,e-1)*b;
		}
	}
}
