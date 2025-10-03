package cm.custom.emple;

import java.util.ArrayList;
import java.util.List;

public class Employee {

	public static void main(String[] args) {
		CustomArrayList cl = new CustomArrayList(3);
		cl.insert(1);
		cl.insert(2);
		cl.insert(3);
		cl.removeIndex(1);
		cl.insert(3);
		
     System.out.println(cl);
     
	}

	
}
