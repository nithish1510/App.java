import java.io.File;
import java.io.IOException;
public class CreateFile
{
  public static void main (String []args)
  {
   try{
     File Obj = new File ("myfile.txt");
     System.out.println("Filecreated"+Obj.getName());
  }
  else{
    System.out.println("File already exists");
    }
 } 
 catch(IOException e){
   System.out.println("An error has occered");
   e.printStackTrace();
   }
  }
 }
