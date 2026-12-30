
class Invalidexception extends Exception{
    public Invalidexception(String message){
        super(message);
    }
}
class Validate{
    Validate(int n) throws Invalidexception {
        if(n<10){
            throw new Invalidexception("The number is invalid");
        }
    }
}
public class Main{
    public static void main(String[] args){
        try {
            int n = 8;
            Validate test = new Validate(n);
        } catch (Invalidexception e) {
            System.out.println(e.getMessage());
        }
    }

}
