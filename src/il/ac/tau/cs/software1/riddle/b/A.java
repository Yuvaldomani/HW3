package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		/* complete */
		B new_b = new B(b,"");
	}

	public void printA2() {
		/* complete */
		B.foo(this.b);
	}

	public static void printA3(A a) {
		/* complete */
		a.b.methodB(a.b);
	}
	
}
