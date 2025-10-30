
package queuedatastructureapplication;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueDataStructureApplication {

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        Queue <String> members = new LinkedList<>();
        String Name = "";
         String data = "";
        System.out.println("Welcome to Mhauli Cinema Ticket Buying System");
        
       
        for(int i = 1;i<=10;i++){
            System.out.println("Enter Your Name"+i);
            Name = kb.next();
             
           
            if(i<=5){
                members.add(Name); 
                System.out.println("Ticket Bought Sucessfully");
                data = members+"";
            }else{
                 System.err.println("\nUnfortunately All of Our Tickets Are Sold"
                + "We Apologize for this Please Try Next Time");
                //members.remove();
            }
        }
          File theFile = new File("C:\\Users\\Lindokuhle\\Desktop\\Members.txt");
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(theFile));
           
            bw.write(data);
            bw.close();
        } catch (IOException ex) {
            System.getLogger(QueueDataStructureApplication.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
