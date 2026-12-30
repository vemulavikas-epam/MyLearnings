class Atleatonevowel extends Exception{
    Atleatonevowel(String message){
        super(message);
    }
}
class ValidateString{
    ValidateString(String word) throws Atleatonevowel{
        boolean check=true;
        for(char ch:word.toCharArray()){
            if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U'){
                check=false;
            }
        }
        if(check){
        throw new Atleatonevowel("There no Vowel in this word");
        }

    }
}
public class VowelCheck {
    public static void main(String[] args){
        try {
            ValidateString validate=new ValidateString("vkgh");
            System.out.println("The String is valid with atleast one vowel");
        }
        catch (Atleatonevowel e){
            System.out.println(e.getMessage());
        }
    }
}