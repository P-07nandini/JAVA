public class loops {
    public static void main(String[]args){
        // factorial of a number using loops
        int n=5;
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        System.out.println(f);

        // for loop
        for(int i=1;i<=5;i++){
            System.out.println("hello world "+i);
        }

        // while loop
        int j=1;
        while(j<=5){
            System.out.println("hi there "+j);
            j++;
        }

        // do while loop
        int k=1;
        do{
            System.out.println("good morning "+k);
            k++;
        }while(k<=5);
    }

}
