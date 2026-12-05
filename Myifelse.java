import java.util.Scanner;
public class Myifelse {
        public static  void main(String[] args){
            Scanner sc= new Scanner (System.in);
            int a=sc.nextInt();
            if (a%5 == 0 && a%3 !=0){
                System.out.println("Ritesh");
            }
              else if (a%3 == 0 && a%5 !=0) {
                System.out.println("Siddhu");
            }
              else if (a%3== 0 && a%5== 0){
                    System.out.println("Guddi");
                }
              else
                System.out.println("Rao");
            }
        }


