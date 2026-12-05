import java.util.*;
import java.util.random.*;
public class gussnumber{
    public static void main(String[] args){
        Random r=new Random();
        int num=r.nextInt(100)+1;
        System.out.println("guss the number between 1-100");
        for(int i=1;i<=8;i++){
            if(i<8){
              System.out.println("attempt " + (i));
              Scanner sc=new Scanner(System.in);
              int guss=sc.nextInt();
              if(guss==num){
                  System.out.println("you win");
                  break;
              }
              else if(guss>num){
                  System.out.println("your guss is too high");
              }
              else{
                  System.out.println("your guss is too low");
              }
            }
            else{
                  System.out.println("you lost the number is "+num);
            }
        }
        System.out.println("do you want to play again? yes(yes/no)");
        Scanner sc=new Scanner(System.in);
        String p=sc.nextLine();
        if(p.equals("yes")){
            main(args);

        }
        else{
            System.out.println("see you again bye");
        }
    }
}