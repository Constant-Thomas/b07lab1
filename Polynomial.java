import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class Polynomial{
    public double[] coefficients;
    public int[] degree;
    public Polynomial(){
        this.coefficients = new double[]{0};
        this.degree = new int[]{0};
    }
    public Polynomial(double[] coefficients, int[] degree){
        if (coefficients == null || coefficients.length ==0){
            this.coefficients = new double[]{0};
            this.degree = new int[]{0};
        }
        else {
            this.coefficients = coefficients;
            this.degree = degree;
        }
    }
    public Polynomial add(Polynomial other){
        double[] newCoeff = new double[coefficients.length + other.coefficients.length];
        int[] newDegree = new int[degree.length + other.degree.length];
        for (int i = 0; i < coefficients.length; i++){
            newCoeff[i] = this.coefficients[i];
            newDegree[i] = this.degree[i];
        }
        for (int j = 0; j < other.coefficients.length; j++){
            newCoeff[j + this.coefficients.length] = other.coefficients[j];
            newDegree[j + this.degree.length] = other.degree[j];
        }
        return merge(new Polynomial(newCoeff, newDegree));
    }
    public double evaluate(double x){
        double result = 0;
        for (int i = 0; i < coefficients.length; i++){
            result += coefficients[i] * Math.pow(x, degree[i]);
        }
        return result;
    }
    public boolean hasRoot(double x){
        return evaluate(x) == 0;
    }
    public Polynomial merge(Polynomial newPoly){
        double[] newCoeff = new double[newPoly.coefficients.length];
        int[] newDegree = new int[newPoly.degree.length];
        boolean[] merged = new boolean[newPoly.degree.length];
        for (int i = 0; i < newPoly.degree.length; i++){
            if (!merged[i]){
                newCoeff[i] = newPoly.coefficients[i];
                newDegree[i] = newPoly.degree[i];
                for (int j = i + 1; j < newPoly.degree.length; j++){
                    if (newPoly.degree[j] == newPoly.degree[i]){
                        newCoeff[i] += newPoly.coefficients[j];
                        merged[j] = true;
                    }
                }
            }
        }
        return new Polynomial(newCoeff, newDegree);
    }

    public Polynomial multiply(Polynomial other){
        double[] newCoeff = new double[coefficients.length * other.coefficients.length];
        int[] newDegree = new int[degree.length * other.degree.length];
        for (int i = 0; i < coefficients.length; i++){
            for (int j = 0; j < other.coefficients.length; j++){
                newCoeff[i * other.coefficients.length + j] = coefficients[i] * other.coefficients[j];
                newDegree[i * other.degree.length + j] = degree[i] + other.degree[j];
            }
        }
        return merge(new Polynomial(newCoeff, newDegree));
    }
    
    public Polynomial(File file){
        try {
            Scanner scan = new Scanner(file);
            while (scan.hasNextLine()){
                String data = scan.nextLine();
                if (data.isEmpty()){
                    this.coefficients = new double[]{0};
                    this.degree = new int[]{0};
                    continue;
                }
                String[] rawparts = data.split("(?=\\+)|(?=-)");
                double[] coeffs = new double[rawparts.length];
                int[] degs = new int[rawparts.length];
                for (int i = 0; i < rawparts.length; i++){
                    String part = rawparts[i];
                    double c;
                    int d;
                    if (part.isEmpty()){
                        coeffs[i] = 0;
                        degs[i] = 0;
                    }
                    int sign = 1;
                    if (part.charAt(0) == '-'){
                        sign = -1;
                        part = part.substring(1);
                    }
                    if (part.contains("x")){
                        String[] subparts = part.split("x", 2);
                        if (subparts[0].isEmpty()){
                            c = 1.0;
                        }else{
                            c = Double.parseDouble(subparts[0]);
                        }
                        if (subparts.length == 1 || subparts[1].isEmpty()){
                            d = 1;
                        }else{
                            d = Integer.parseInt(subparts[1]);
                        }
                    }else{
                        c = Double.parseDouble(part);
                        d = 0;
                    }
                    coeffs[i] = c * sign;
                    degs[i] = d;
                }
                this.coefficients = coeffs;
                this.degree = degs;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (Exception e) {
            System.out.println("Error reading file");
        }
    }

    public File savetofile(String filename){
        File file = null;
        try {
            file = new File(filename);
            FileWriter polywriter = new FileWriter(file);
            for (int i = 0; i < coefficients.length; i++){
                if (i == 0){
                    if (degree[i] == 0){
                        polywriter.write(Double.toString(coefficients[i]));
                    }else{
                        polywriter.write(Double.toString(coefficients[i]) + "x" + Integer.toString(degree[i]));
                    }
                }else if(coefficients[i] < 0){
                    polywriter.write(Double.toString(coefficients[i]) + "x" + Integer.toString(degree[i]));
                }else{
                    polywriter.write("+" + Double.toString(coefficients[i]) + "x" + Integer.toString(degree[i]));
                }
            }
            polywriter.close();
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
        return file;
    }
}