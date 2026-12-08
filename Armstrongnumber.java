class Armstrongnumber {
    public static boolean  checkarmstrong(int number){
        int temp=number;
        int pow=0;
        double sum=0;
        while (temp!=0) {
            pow++;
            temp=temp/10;
        }
        temp=number;
        while (temp!=0) {
            sum=sum+Math.pow(temp%10, pow);
            temp=temp/10;
        }
        return sum==number;

    }
    public static void main(String args[]){
        int number=153;
        System.out.print(Armstrongnumber.checkarmstrong(number));


    }

    
}
