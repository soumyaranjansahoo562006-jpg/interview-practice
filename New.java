
public class New {
    public static void main(String[] args) {
        int num=234;
        int rev=0;
        while(num>0){
            int idx=num%10;
            rev=rev*10+idx;
            num=num/10;
        }
        System.out.println(rev);

        

    }
}
