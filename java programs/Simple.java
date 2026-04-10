class Simple{
    public static void main(String []args) 
     {
        int a =20;
        System.out.println("the value  is :"+a);
     try
      {     
        System.out.println("Division: "+a/0);
       }
     catch(Exception e)
     {
        System.out.println("Division by zero"); 
     }
}
}