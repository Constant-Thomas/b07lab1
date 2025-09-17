public class Polynomial{
    public double[] coefficients;
    public Polynomial(){
        this.coefficients = new double[]{0};
    }
    public Polynomial(double[] coefficients){
        if (coefficients == null || coefficients.length ==0){
            this.coefficients = new double[]{0};
        }
        else {
            this.coefficients = coefficients;
        }
    }
    public Polynomial add(Polynomial other){
        double[] newCoeff = new double[Math.max(coefficients.length, other.coefficients.length)];
        for (int i = 0; i < coefficients.length; i++){
            for (int j = 0; j < other.coefficients.length; j++){
                if (i == j){
                    newCoeff[i] = coefficients[i] + other.coefficients[j];
                }
            }
        }
        return new Polynomial(newCoeff);
    }
    public double evaluate(double x){
        double result = 0;
        for (int i = 0; i < coefficients.length; i++){
            result += coefficients[i] * Math.pow(x,i);
        }
        return result;
    }
    public boolean hasRoot(double x){
        return evaluate(x) == 0;
    }
}