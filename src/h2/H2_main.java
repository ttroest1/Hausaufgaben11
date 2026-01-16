package h2;

public class H2_main {

	public static void main(String[] args) {
		benchmark(30);


	}
	public static int fibonacci(int n) {				//(a)
		if(n<1) {
			return -1;
		}
		if(n==1||n==2) {
			return 1;
		}
		return fibonacci(n-1)+fibonacci(n-2);
	}
	static int[]Fib = new int[1000]; 
	
	public static int fibonacciCached(int n) {		//(b)
		if(n<1) return -1;
		if(n==1||n==2) return 1;
		if(Fib[n]!=0) {
			return Fib[n];
		}
		Fib[n] = fibonacciCached(n-1)+fibonacciCached(n-2);
		return Fib[n];
	}
	public static int fibonacci2(int n) {
		if(n<1) {
			return -1;
		}
		int [] Fib_2 = new int [n];
		Fib_2[0] = 1;
		Fib_2[1] = 1;
		for(int i = 2; i<n ; i++) {
			Fib_2[i] = Fib_2[i-1]+Fib_2[i-2];
		}
		return Fib_2[n-1];
	}
	public static void benchmark(int n) {
		long start;
		long end;
		int result;

		start = System.nanoTime();
		result=fibonacci(n);
		end = System.nanoTime();
		System.out.println("result (fibonacci("+n+"): "+result);
		System.out.println("Elapsed nanoseconds (fibonacci("+n+"): "+(end-start));

		Fib = new int[1000];
		start = System.nanoTime();
		result=fibonacciCached(n);
		end = System.nanoTime();
		System.out.println("result (fibonacciCached("+n+"): "+result);
		System.out.println("Elapsed nanoseconds (fibonacciCached("+n+")): "+(end-start));
		
		start = System.nanoTime();
		result=fibonacci2(n);
		end = System.nanoTime();
		System.out.println("result (fibonacci2("+n+"): "+result);
		System.out.println("Elapsed nanoseconds (fibonacci2("+n+")): "+(end-start));

	}
}
