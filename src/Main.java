import features.auth.Login;
import features.company.MillsCompany;
import singelton.CheckWheat;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner =new Scanner(System.in);
        // login to system
        String username;
        String password;
        //switch
        int millsNum;
        double incomeweight;
        double outweight;




        System.out.println("Enter your username");
        username = scanner.nextLine();
        System.out.println("Enter your password");
        password = scanner.nextLine();

        Login login = new Login(username,password);
        if (!login.authenticate()){
            System.out.println("login faild");
        }else {
            System.out.println("login sucsses, welcome mills"+"\n");
            if ("mills".equals(username)) {
                MillsCompany millsCompany = new MillsCompany("kabda","qwertyuio","rda",234,1,3445,3455);

                System.out.println("choose the following: " +"\n"+
                        "1. check weight" +"\n"+
                        "2.any thing else");

                millsNum =scanner.nextInt();
                switch (millsNum){
                    case 1:
                        System.out.println("inter the weight : ");
                        outweight= scanner.nextDouble();
                        millsCompany.checkWeight(millsCompany.getIncomeWeight(),outweight);

                }

            }else if ("company".equals(username)){
                System.out.println("welcome company");
            }
        }



    }
}