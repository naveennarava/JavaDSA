package cm.bt;

public class BinarySearchTree {

	Node head;
	
	class Node{
		
		int data;
		Node left;
		Node right;
		
		
		Node(int data){
			
			this.data=data;
		}
	}
		public void add(int d) {
			
			if(head==null) {
				
				
				head= new Node(d);
			}else {
				Node temp=head;
			while(true) {
				
				if(d<temp.data) {
					if(temp.left!=null) {
						temp=temp.left;
						return;
					}
					else {
						head.left=new Node(d);
						
					}
					
				}else {
					if(temp.right!=null) {
						temp=temp.right;
						return;
					}else {
						head.right=new Node(d);
					}
				}
				
			
			}
			}
		}
	}

