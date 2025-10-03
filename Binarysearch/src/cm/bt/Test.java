package cm.bt;

public class Test {
	
	public static void main(String[] args) {
		BinarySearchTree bt = new BinarySearchTree();
		
		bt.add(20);
		bt.add(10);
		bt.add(30);
		System.out.println(bt.head.data);
		System.out.println(bt.head.left.data);
		System.out.println(bt.head.right.data);
	}

}
