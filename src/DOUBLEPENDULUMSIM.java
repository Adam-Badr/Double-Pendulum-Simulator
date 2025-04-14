// This file uses Apache Commons Math (licensed under Apache 2.0)
// See LICENSE file in the root directory.
import org.apache.commons.math3.linear.*;

import java.util.function.Function; // For lambda expressions

public class DOUBLEPENDULUMSIM
{
    private double mass1;
    private double mass2;
    private double length1;
    private double length2;
    private final double g = 9.80665;
    private double timestep_h;
    private double[] startingValues;
public double diag1;
public double diag2 ;
public double diag3 ;
public double diag4 ;
    public int counter; //debug variables

    //runge kuta arrays

    private double [] a, b, c, d;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////

    //constructor


    public DOUBLEPENDULUMSIM (double mass1, double mass2, double length1, double length2, double timestep_h)
    {
        this.mass1 = mass1;
        this.mass2 = mass2;
        this.length1 = length1;
        this.length2 = length2;
        this.timestep_h = timestep_h;
        this.startingValues = new double [4];


        //runge kuta arrays
        this.a = new double[4];	//THETA1
        this.b = new double[4];	//OMEGA1
        this.c = new double[4];	//THETA2
        this.d = new double[4];	//OMEGA2


        this.diag1=0;
        this.diag2 = 0;
        this.diag3 = 0;
        this.diag4 = 0;


        //debug variable
        this.counter = 0;
    }





    ////////////////////////////////////////////////////////////////////////////////////////////////////////////

    //getters
    public double getTimeStep_h()

    {
        return this.timestep_h;
    }

    public double [] getStartingValues ()

    {
        return this.startingValues;
    }

    public double getTheta1()
    {
        return this.startingValues[0];
    }

    public double getOmega1()
    {
        return this.startingValues[1];
    }
    public double getTheta2()
    {
        return this.startingValues[2];
    }
    public double getOmega2()
    {
        return this.startingValues[3];
    }
    //setters
    public void setStartingValues (double theta1, double omega1, double theta2, double omega2)
    {
        this.startingValues[0] = theta1;
        this.startingValues[1] = omega1;
        this.startingValues[2] = theta2;
        this.startingValues[3] = omega2;

    }



    ////////////////////////////////////////////////////////////////////////////////////////////////////////////



    public double dOfOmega1(double theta1, double omega1, double theta2, double omega2)
    {



        double term1 = -g * (2 * mass1 + mass2) * Math.sin(theta1);
        double term2 = -mass2 * g * Math.sin(theta1 - 2 * theta2);
        double term3 = -2 * Math.sin(theta1 - theta2) * mass2 * (Math.pow(omega2, 2) * length2 + Math.pow(omega1, 2) * length1 * Math.cos(theta1 - theta2));
        double denominator = length1 * (2 * mass1 + mass2 - mass2 * Math.cos(2 * theta1 - 2 * theta2));

        return (term1 + term2 + term3)/denominator;


    }

    public double dOfOmega2(double theta1, double omega1, double theta2, double omega2)
    {




        double term1 = omega1 * omega1 * length1 * (mass1 + mass2);
        double term2 = g * (mass1 + mass2) * Math.cos(theta1);
        double term3 = omega2 * omega2 * length2 * mass2 * Math.cos(theta1 - theta2);
        double numerator = 2 * Math.sin(theta1 - theta2) * (term1 + term2 + term3);
        double denominator = length2 * (2 * mass1 + mass2 - mass2 * Math.cos(2 * theta1 - 2 * theta2));
        return (numerator/denominator);

    }

    public double dOfTheta1(double omega1)
    {
        return omega1;
    }

    public double dOfTheta2(double omega2)
    {
        return omega2;
    }



    public void rungeKutta4()
    {
		/* copy and paste


		 dOfTheta1
		 dOfOmega1
		 dOfTheta2
		 dOfOmega2

		*/


        double theta1 = this.startingValues[0];
        double omega1 = this.startingValues[1];
        double theta2 = this.startingValues[2];
        double omega2 = this.startingValues[3];
        double t = this.timestep_h;

        //first round
        a[0] = dOfTheta1(omega1);
        a[1] = dOfOmega1(theta1, omega1, theta2, omega2);
        a[2] = dOfTheta2(omega2);
        a[3] = dOfOmega2(theta1, omega1, theta2, omega2);

        //second round
        b[0] = dOfTheta1(omega1 + (t/2)*a[1]);
        b[1] = dOfOmega1(theta1 + (t/2)*a[0],          omega1 + (t/2)*a[1],           theta2 + (t/2)*a[2],           omega2 + (t/2)*a[3] );
        b[2] = dOfTheta2(omega2 + (t/2)*a[3]);
        b[3] = dOfOmega2(theta1 + (t/2)*a[0],          omega1 + (t/2)*a[1],           theta2 + (t/2)*a[2],           omega2 + (t/2)*a[3] );

        //third round

        c[0] = dOfTheta1(omega1 + (t/2)*b[1]);
        c[1] = dOfOmega1(theta1 + (t/2)*b[0],          omega1 + (t/2)*b[1],           theta2 + (t/2)*b[2],           omega2 + (t/2)*b[3] );
        c[2] = dOfTheta2(omega2 + (t/2)*b[3]);
        c[3] = dOfOmega2(theta1 + (t/2)*b[0],          omega1 + (t/2)*b[1],           theta2 + (t/2)*b[2],           omega2 + (t/2)*b[3] );

        //fourth round

        d[0] = dOfTheta1(omega1 + t*c[1]);
        d[1] = dOfOmega1(theta1 + t*c[0],          omega1 + t*c[1],           theta2 + t*c[2],           omega2 + t*c[3] );
        d[2] = dOfTheta2(omega2 + t*c[3]);
        d[3] = dOfOmega2(theta1 + t*c[0],          omega1 + t*c[1],           theta2 + t*c[2],           omega2 + t*c[3] );




        //update state vector





        this.startingValues[0] += (t/6) * (a[0] + 2*b[0] + 2*c[0] + d[0]);
        this.startingValues[1] += (t/6) * (a[1] + 2*b[1] + 2*c[1] + d[1]);
        this.startingValues[2] += (t/6) * (a[2] + 2*b[2] + 2*c[2] + d[2]);
        this.startingValues[3] += (t/6) * (a[3] + 2*b[3] + 2*c[3] + d[3]);




        System.out.println("theta1: " + startingValues[0]);
        System.out.println("omega1: " + startingValues[1]);
        System.out.println("theta2: " + startingValues[2]);
        System.out.println("omega2: " + startingValues[3]);







    }
    public double[][] calculateJacobian(double theta1, double omega1, double theta2, double omega2, double epsilon) {
        double[][] jacobian = new double[4][4];

        // Numerical differentiation to compute the Jacobian matrix

        // d/dtheta1(dtheta1/dt) = 0, d/domega1(dtheta1/dt) = 1, d/dtheta2(dtheta1/dt) = 0, d/domega2(dtheta1/dt) = 0
        jacobian[0][0] = 0;
        jacobian[0][1] = 1;
        jacobian[0][2] = 0;
        jacobian[0][3] = 0;

        // Compute partial derivatives of dOfOmega1
        jacobian[1][0] = numericPartialDerivative((t1) -> dOfOmega1(t1, omega1, theta2, omega2), theta1, epsilon);
        jacobian[1][1] = numericPartialDerivative((w1) -> dOfOmega1(theta1, w1, theta2, omega2), omega1, epsilon);
        jacobian[1][2] = numericPartialDerivative((t2) -> dOfOmega1(theta1, omega1, t2, omega2), theta2, epsilon);
        jacobian[1][3] = numericPartialDerivative((w2) -> dOfOmega1(theta1, omega1, theta2, w2), omega2, epsilon);

        // d/dtheta1(dtheta2/dt) = 0, d/domega1(dtheta2/dt) = 0, d/dtheta2(dtheta2/dt) = 0, d/domega2(dtheta2/dt) = 1
        jacobian[2][0] = 0;
        jacobian[2][1] = 0;
        jacobian[2][2] = 0;
        jacobian[2][3] = 1;

        // Compute partial derivatives of dOfOmega2
        jacobian[3][0] = numericPartialDerivative((t1) -> dOfOmega2(t1, omega1, theta2, omega2), theta1, epsilon);
        jacobian[3][1] = numericPartialDerivative((w1) -> dOfOmega2(theta1, w1, theta2, omega2), omega1, epsilon);
        jacobian[3][2] = numericPartialDerivative((t2) -> dOfOmega2(theta1, omega1, t2, omega2), theta2, epsilon);
        jacobian[3][3] = numericPartialDerivative((w2) -> dOfOmega2(theta1, omega1, theta2, w2), omega2, epsilon);

        return jacobian;
    }

    // Helper method to compute partial derivative numerically using finite differences
    private double numericPartialDerivative(Function<Double, Double> func, double value, double epsilon) {
        double forward = func.apply(value + epsilon);
        double backward = func.apply(value - epsilon);
        return (forward - backward) / (2 * epsilon);
    }

    public void qrDecomposition(double[][] jacobian)
    {
        RealMatrix jac = new Array2DRowRealMatrix(jacobian);
        QRDecomposition qrDecomp = new QRDecomposition(jac);

        RealMatrix r = qrDecomp.getR();
        // Get the number of rows (or columns) in the R matrix
        int rows = r.getRowDimension();

        // Create an array to store diagonal elements
        double[] diagonalElements = new double[rows];

        // Loop through the diagonal elements of R (where row == column)
        for (int i = 0; i < rows; i++) {
            // Store diagonal element R[i][i] in the array
            diagonalElements[i] = r.getEntry(i, i);
        }
        this.diag1 += Math.log(Math.abs(diagonalElements[0]));
        this.diag2 += Math.log(Math.abs(diagonalElements[1]));
        this.diag3 += Math.log(Math.abs(diagonalElements[2]));
        this.diag4 += Math.log(Math.abs(diagonalElements[3]));




    }






}
