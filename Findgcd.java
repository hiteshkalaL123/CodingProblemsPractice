public class Findgcd {
    public static int gcdfind(int a,int b){
        while (b!=0) {
            int reminder=a%b; 
            a=b;
            b=reminder;
        }
        return  a;

    }
    public static void main(String[] args) {
        int a=20;
        int b=10;
        System.out.println(Findgcd.gcdfind(a,b));

        
    }
    
}
