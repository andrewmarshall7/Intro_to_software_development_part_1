import java.io.IOException;

public class Main{
    public static void main(String[] args){
        try {
            Program.log("hello");
        }
        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

}