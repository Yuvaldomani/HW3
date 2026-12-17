package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coefficients = new double [1];
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		this.coefficients = new double[coefficients.length];
		this.degree = 0;
		for (int i=0; i<coefficients.length;i++){
			this.coefficients[i] = coefficients[i];
			if (coefficients[i] != 0.0)
				this.degree = i;
		}

	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if (n > this.degree)
			return 0;
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (n < this.coefficients.length){
			this.coefficients[n] = c;
			if (n > this.degree && c!= 0.0)
				this.degree = n; 
		}
		else if (c != 0.0){
			double[] update = new double[2*n+1];
			for(int i=0; i<=this.degree;i++)
				update[i] = this.coefficients[i];
			update[n] = c;
			this.degree = n;
			this.coefficients = update;
		}
		while (this.degree > 0 && this.coefficients[this.degree] == 0.0) 
    		this.degree--;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		int max = Math.max(this.degree, polynomial.getDegree()) +1;
		double[] addCoefficients = new double[max];
		for(int i=0; i<max; i++)
			addCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		return new Polynomial(addCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		if (a == 0.0)
			return new Polynomial();
		double[] multiplyCoefficients = new double[this.degree+1];
		for(int i=0; i<this.degree+1; i++)
			multiplyCoefficients[i] = this.coefficients[i] * a;
		return new Polynomial(multiplyCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double value = 0, power = 1;
		for(int i=0; i<this.degree+1; i++){
			value += this.coefficients[i]*(power);
			power *= x;
		}
		return value;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		if(this.degree == 0)
			return new Polynomial();
		double[] derivationCoefficients = new double[this.degree];
		for(int i=1; i<this.degree+1; i++)
			derivationCoefficients[i-1] = this.coefficients[i]*i;
		return new Polynomial(derivationCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial firstDerivation = this.getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		if (firstDerivation.computePolynomial(x) == 0 && secondDerivation.computePolynomial(x) != 0)
			return true;
		return false;
	}
}
