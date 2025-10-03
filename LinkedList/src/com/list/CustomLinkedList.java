package com.list;

import java.util.StringJoiner;

public class CustomLinkedList {
	
	Node head;
	class Node{
		
		Object data;
		Node next;
		public Node(Object data) {
			
			this.data = data;
		}
		
	}
	
	public void add(Object o) {
		Node n = new Node(o);
		if(head==null) {
	      head=n;

		}
		else {
			Node temp;
			temp=head;
			while(temp.next!=null) {
				temp=temp.next;
				
			}
			temp.next=n;
		}
		
	}
	public void addFirst(Object o) {
		Node n = new Node(o);
		n.next=head;
		head=n;
		return;
	}
	public void addMiddle(Object o,Object b) {
		
		Node temp=head;
		Node prev=null;
		Integer i=(Integer)o;
		int ele=i.intValue();
		while(temp.next!=null) {
			if(i==temp.data) {
				Node n = new Node(b);
				
				n.next=temp.next;
				temp.next=n;
					return;	
				
			}else {
				prev=temp;
				temp=temp.next;
			}
			
		}
		
	}
	
	public void removePos(Integer i) {
		Node temp;
		temp=head;
		int count=0;
		Node prev=null;
		while(temp.next!=null) {
			
			if(count==i) {
				if(prev.next!=null) {
				prev.next=temp.next;
				}
				temp.next=null;
				
			}else {
			 prev=temp;
			 temp=temp.next;
			
			}
			count++;
		}
		
		
	}
	public void remove(Object o) {
	Integer i=(Integer) o;
	int num =i.intValue();
	Node temp;
	temp=head;
	Node prev=null;
	Integer c=(Integer)temp.data;
	int nums =c.intValue();
	if(nums==num) {
		Node prev1=head.next;
		head.next=null;
		head=prev1;
		
		
		
	}
	 while(temp.next!=null) {
		Integer curr=(Integer)temp.data;
		int curvallue=curr.intValue();
		 if(curvallue!=num) {
		 prev=temp;
		 temp=temp.next;
		 }else {
			prev.next=temp.next;
			temp.next = null;
			return ;
			 }
		 }
	 temp=null;
	 if(prev!=null) {
	 prev.next=null;
		
	}
	 
	}

	@Override
	public String toString() {
		StringJoiner sj = new StringJoiner(",", "[", "]");
		Node temp= head;
		while(temp.next!=null) {
			sj.add(String.valueOf(temp.data));
			temp=temp.next;
		}
		sj.add(String.valueOf(temp.data));
		return sj.toString();
	}

}
