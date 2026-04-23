package Lec26;

public class compstr {
    public static void main(String[] args) {
        String s1 = "komal";
        String s2 = new String("kunal sharma");

        char s3 = s1.charAt(2);
        System.out.println(s3);

        if(s1==s2){
            System.out.println("equal");
        }
        else{
            System.out.println("not equal");
        }
        System.out.println(s1.compareTo(s2));

        System.out.println(s1);
        System.out.println(s2);
    }

        
    
}
