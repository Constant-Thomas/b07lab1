import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.FileReader;
import java.io.FileWriter;
public class Driver {
    public static void main(String [] args) {
        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));
        double [] c1 = {6,5,6};
        int [] d1 = {0,1,3};
        Polynomial p1 = new Polynomial(c1, d1);
        System.out.println(p1.evaluate(2));
        double [] c2 = {-2,5,-9};
        int [] d2 = {1,2,3};
        Polynomial p2 = new Polynomial(c2, d2);
        Polynomial s = p1.add(p2);
        Polynomial j = p1.multiply(p2);
        System.out.println("s(2) = " + s.evaluate(2));
        System.out.println("j(1) = " + j.evaluate(1));
        if(j.hasRoot(1)){
            System.out.println("1 is a root of j");
        }else{
        System.out.println("1 is not a root of j");
        }

        File infile = new File("C:\\Users\\24872\\b07lab1\\poly_in.txt");
        Polynomial p3 = new Polynomial(infile);
        System.out.println("p3(2) = " + p3.evaluate(2));

        File outfile = new File("C:\\Users\\24872\\b07lab1\\poly_out.txt");
        p1.savetofile("poly_out.txt");

    }
}