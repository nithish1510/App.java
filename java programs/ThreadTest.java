class A extends Thread

{

public void run()

{

for(int i=1;i<=5;i++)

{

System.out.println("\t From Thread A : I = " + i);

}

System.out.println("Exit from A");

}

}

class B extends Thread

{

public void run()

{

for(int j=11;j<=15;j++)

{

System.out.println("\t From Thread B : J = " +j);

}

System.out.println("Exit from B");

}

}

class C extends Thread

{

public void run()

{

for(int k=21;k<=5;k++)

{

System.out.println("\t From Thread C : K = " + k);

}

System.out.println("Exit from C");

}

}

class ThreadTest

{

public static void main(String args[])

{

new A().start();

new B().start();

new C().start();

}

}