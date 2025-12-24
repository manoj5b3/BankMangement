package com.multithreading;
import java.util.*;

class Bank{
	int money;
	synchronized void addMoney(int m) {
		try {
			while(money!=0) {
				wait();
			}
				money+=m;
				System.out.println("money added "+money);
				notify();
			
			
		}
		catch(Exception e) {
			
		}
	}
	synchronized void takeMoney(int x) {
		try {
			
			while(money<x) {
				wait();
			}
				System.out.println("money taken"+x);
				money-=x;
				notify();
			
		}
		catch(Exception e) {
	}
}
}

class Manager extends Thread{
	Bank b;
	Manager(Bank b){
		this.b=b;
	}
	@Override
	public void run() {
		for(int i=1;i<10;i++) {
			b.addMoney(100000);
		}
	}
}

class Consume extends Thread{
	Bank b;
	Consume(Bank b){
		this.b=b;
	}
	@Override
	public void run() {
		for(;;) {
			b.takeMoney(10000);
		}
	}
}
public class practice {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank b=new Bank();
		Manager m=new Manager(b);
		Consume c=new Consume(b);
		m.start();
		c.start();
	}

}
