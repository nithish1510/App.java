class KGCAS {
     void student (){
         System.out.println("I am student of KGCAS");
   }		
}
class CS extends KGCAS{
	@Override
	void student(){
	   System.out.println("I am student of CS dept");
  }
}
class BCA extends KGCAS{
	@Override
	void student(){
	   System.out.println("I am student of BCA dept");
   }
}
class CT extends KGCAS{
	@Override
	void student(){
	   System.out.println("I am student of CT dept");
   }
}
public class DMDispatchEx{
   public static void main(String[]args){
	KGCAS kgstud;
   kgstud=new CS();
   kgstud.student();
   kgstud=new BCA();
   kgstud.student();
   kgstud=new CT();
   kgstud.student();
  }
}