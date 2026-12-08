import java.util.Scanner;
import java.util.Random; 

public class NumberGuessingGame{
    public static boolean checkChance (int ct){
        if (ct==3){
            System.out.println("chal dusra number soch maine number hi change kardiya :P");
            return true;
            else{
                return false;
            }
        }
    }
}

public static void main(String [] args){
    boolean flag=true;
    int guessed, count=0, mystery_number;
    Scanner inputlega= new Scanner(System.in);
    Random random= new Random();
    mystery_number= random.nextInt(99)// 77
}

System.out.println("welcome to number guessing game <3");
while (flag)
{ 
    System.out.println("guess the number !");
    guessed= inputlega.nextInt();
    
    if (guessed== mystery_number)
    {System.out.println("congrats you win!!!");
    
    System.out.println("type '1' to play again");
    if (inputlega.nextInt()== 1) {
        mystery_number= random.nextInt(999);
        continue;
    }else {
        break;
    }
    }else if (guessed< mystery_number)
    { System.out.println("think bigger!");
    System.out.println("number is in between" +(mystery_number - 5)+ "to" +(mystery_number + 5)+ ));
    count++;
    if (checkChance(count)) {
        mystery_number= random.nextInt(999));
        count=0;
        continue;
    }
    } else if (guessed> mystery_number){
        
        System.out.println("kabhi kabhi chhota sochoe :P");
        System.out.println("number is between" +(mystery_number - 5)+ "to" (mystery_number + 5));
        count++;
        if(checkChance(count)){
            mystery_number= random.nextInt(999);
            count= 0;
            continue;
        }
        }
    }
    
    System.out.println("baadme milte hai!");
    }
    }

    
    
    