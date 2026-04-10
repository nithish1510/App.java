import java.io.FileWriter;
import java.io.IOException;
 public class WriteFile
{
   public static void main(String []args)
  {
   try{
     FileWriterWriter=new FileWriter*("myfile.txt");
     Writer.writer("Files in java are seriously good!");
    Writer.close();
     System.out.println("Successfully written");
    }
      catch (IOException e){
        System.out.println("An error has occurred");
           e.printStackTrace();
       }
    }
 } 
 