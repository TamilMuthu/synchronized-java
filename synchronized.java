import java.io.*;
import java.util.*;

class bank{
public synchronized void transaction(String type){
for(int i=1;i<=10;i++){
try{
System.out.println(type + " money");
Thread.sleep(1000);
}
catch(InterruptedException ex){
}
}
System.out.println();
}
}

class type1 extends Thread{
public bank b;
public void run(){
b.transaction("Depositing");
}
}

class type2 extends Thread{
public bank b;
public void run(){
b.transaction("Withdrawing");
}
}

class demo{
public static void main(String[] args){
bank obj = new bank();
type1 t1 = new type1();
type2 t2 = new type2();
t1.b=obj;
t2.b=obj;
t1.start();
t2.start();
}
}


