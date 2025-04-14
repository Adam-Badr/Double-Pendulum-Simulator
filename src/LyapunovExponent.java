// This file uses Apache Commons Math (licensed under Apache 2.0)
// See LICENSE file in the root directory.
import java.util.Arrays;
import org.apache.commons.math3.analysis.MultivariateMatrixFunction;
import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableVectorFunction;


public class LyapunovExponent
{

    public LyapunovExponent()
    {

    }

    //method to calculating Lyapunov exponent


    public void calculateLyapunov2 (DOUBLEPENDULUMSIM p1,  double runtime)
    {
        double timestep = p1.getTimeStep_h();
        double sumTheta1 = 0;
        double sumOmega1 = 0;
        double sumTheta2 = 0;
        double sumOmega2 = 0;
        double theta1;
        double theta2;
        double omega1;
        double omega2;

        for (double i = 0; i<runtime; i+= p1.getTimeStep_h())
        {

            p1.rungeKutta4();

            sumTheta1 += Math.log(Math.abs(p1.dOfTheta1(p1.getOmega1())));
            sumOmega1 += Math
                    .log(Math.abs(p1.dOfOmega1(p1.getTheta1(), p1.getOmega1(), p1.getTheta2(), p1.getOmega2())));
            sumTheta2 += Math.log(Math.abs(p1.dOfTheta2(p1.getOmega2())));
            sumOmega2 += Math
                    .log(Math.abs(p1.dOfOmega2(p1.getTheta1(), p1.getOmega1(), p1.getTheta2(), p1.getOmega2())));
            theta1 = p1.getTheta1();
            theta2 = p1.getTheta2();
            omega1 = p1.getOmega1();
            omega2 = p1.getOmega2();
            double[][] jacobian = p1.calculateJacobian(theta1, omega1, theta2, omega2, 0.00001);
            p1.qrDecomposition(jacobian);

        }
        
        //METHOD 1: UNCOMMEND THE BELOW 4 LINES TO USE (MAKE SURE YOU COMMENT OUT METHOD 2)
       System.out.println(((1.0/(runtime/timestep))* sumTheta1) + ": Theta1");
        System.out.println(((1.0/(runtime/timestep))* sumOmega1) + ": Omega1");
        System.out.println(((1.0/(runtime/timestep))* sumTheta2) + ": Theta2");
        System.out.println(((1.0/(runtime/timestep))* sumOmega2) + ": Omega2");
        //END OF METHOD 1
        
        /* METHOD 2: UNCOMMENT THE 4 LINES BELOW TO USE (MAKE SURE YOU COMMENT OUT METHOD 1)
        System.out.println((1/runtime*timestep)*p1.diag1);
        System.out.println((1/runtime*timestep)*p1.diag2);
        System.out.println((1/runtime*timestep)*p1.diag3);
        System.out.println((1/runtime*timestep)*p1.diag4);
        */
        //END OF METHOD 2
    }


























}
