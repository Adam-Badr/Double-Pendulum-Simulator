//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static double totalTimeElipsed = 0;
    public static void main(String[] args)
    {
        //creating a DoublePendulum instance: EDIT THE VARIABLES TO USE THE SIMULATOR
        DOUBLEPENDULUMSIM doublePendulum = new DOUBLEPENDULUMSIM(1, 1
                , 1, 1, 0.001);

        //setting initial conditions
        doublePendulum.setStartingValues(Math.PI/4, 0, Math.PI/4, 0);

        //create Lyapunov exponent object
        LyapunovExponent lyapunov = new LyapunovExponent();

        lyapunov.calculateLyapunov2(doublePendulum, 1000);

    }
}