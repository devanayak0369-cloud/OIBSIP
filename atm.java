import java.util.*;
public class atm {
    static int balance=10000;
    static ArrayList<String> ministatement=new ArrayList<>();

    //case 1 to withdraaw amount
    static int Withdraw(int amount){
        if(amount<balance){
            System.out.println("witthdraw successful");
            balance=balance-amount;
            ministatement.add("Withdraw "+amount);
        }
        else{
            System.out.println("insufficent balance");
        }
        return balance;
    }

    // case 2 to deposit amount
    static int Deposit(int amount){
        balance=balance+amount;
        ministatement.add("Deposit "+amount);
        return balance;
    }
    //case 3 ministatement
    static int Ministatement(){
        System.out.println("+---MINISTATEMENT---+");
        for(String s:ministatement){
            System.out.println(s);
        }
        System.out.println("current balance is "+balance);
        return balance;
    }

    //case 4 to transfer amount 
    static int Transfer(int id,int amount){
              if(amount<balance){
                 System.out.println("Transfer successful");
                 balance=balance-amount;
                 ministatement.add("Transfer "+amount);
                 return balance;
              }
              else{
                 System.out.println("insufficient balance");
              }
        return balance;
    }
    

  public static void main(String[] args){
    int UID=1234;
    int password=1234;
    Scanner s=new Scanner(System.in);
    System.out.print("enter your user id:");
    int CID=s.nextInt();
     if(CID==UID){
                 System.out.print("enter your password :");
                 for(int i=0;i<3;i++){
                    int p=s.nextInt();
                    if(p==1234){
                            while(true){
                                System.out.println("welcome to atm");
                                System.out.println("1. Withdraw");
                                System.out.println("2. Deposit");
                                System.out.println("3. Ministatement");
                                System.out.println("4. Transfer");
                                System.out.println("5. Quit");
                                System.out.print("enter your choice:");
                                Scanner sc=new Scanner(System.in);
                                int choice=sc.nextInt();
                                   if(choice<=5){
                                        switch(choice){
                                            case 1:
                                                System.out.println("emter the amount to withdraw");
                                                int amount=sc.nextInt();
                                                Withdraw(amount);
                                                break;
                                            case 2:
                                                System.out.println("enter the deposit aount");
                                                amount=sc.nextInt();
                                                Deposit(amount);
                                                break;
                                            case 3:
                                                Ministatement();
                                                break;
                                            case 4:
                                                System.out.println("enter the user transfer id");
                                                int id=sc.nextInt();
                                                if(id==1234){
                                                    System.out.println("cant tansfer to same account");
                                                }
                                                else if(id>9999){
                                                        System.out.println("invalid user id an id should be 4 digits onlly");
                                                    }
                                                    else{
                                                    System.out.println("enter the amount to transfer");
                                                    amount=sc.nextInt();
                                                    Transfer(id,amount);
                                                    }
                                                break;
                                            case 5:
                                                    System.out.println("thank you for using stm");
                                                    System.exit(0);
                                                break;
                                            default:
                                                System.out.println("invalid option select above choice");
                                                break;
                                        }
                                   }
                            }

                        }
                        else if(i==2){
                        System.out.println("todays pin pin try limit reached try tommrow");
                        System.exit(0);
                        }
                        else{  
                            System.out.println("invalid password\n");
                        }
                        
                   }
                    
              }
    else{
     System.out.println("no such user id found");
     main(args);
    }
       
        }
    }
