import java.util.Scanner;
public static void main (String[] args){
    Scanner sc = new Scanner (System.in);
    System.out.println("-----JAVA ACTIVITY PORTFOLIO-------");
    System.out.println("NAME: TOTONG GWAPO");
    System.out.println("SECTION/YEAR: BSIT 2F");
    System.out.println("=====CONTENTS=====");
    System.out.println("1. ACTIVITY 1");
    System.out.println("2. ACTIVITY 2");
    System.out.println("3. ACTIVITY 3");
    System.out.println("========================");
    System.out.println("ENTER SELECTION: ");
    int select = sc.nextInt();

    if(select == 1){
        Activity1 act1 = new Activity1();
        act1.userGreeting();
    }else if(select ==2) {
        Activity2 act2 = new Activity2();
        act2.cinemaTicketing();
    }else if(select == 3) {

    }
    else{
        System.out.println("Selection Not Found");
    }

}