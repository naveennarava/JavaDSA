package com.list;

public class Test {
	public static void main(String[] args) {
		CustomLinkedList c = new CustomLinkedList();
		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(30);
		c.addFirst(9);
		c.addFirst(40);
		System.out.println(c);
		//c.removePos(2);
		c.addMiddle(20, 5);
		
		System.out.println(c);
		}

}
