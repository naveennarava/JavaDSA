package cm.custom.emple;

import java.util.Arrays;
import java.util.StringJoiner;

public class CustomArrayList {

	public  Object[] elements=null;
	public int index=0;

	public CustomArrayList() {
		elements=new Object[10];
	}
	
	public CustomArrayList(int intial) {
		this.elements=new Object[3];
	}
	
	public void insert(Object ob) {
		if(index>=elements.length) {
		int newlength=(elements.length)+(elements.length/2);
		System.out.println(newlength);
		
		/* Object[] elements1=new Object[newlength]; */
		elements=Arrays.copyOf(elements, newlength);
		/*
		 * for(int i=0;i<elements.length;i++) { elements1[i]=elements[i]; }
		 */
		//elements=elements1;
		}
		elements[index]=ob;
		index++;
	}

	@Override
	public String toString() {
		StringJoiner st  = new StringJoiner(",", "[", "]");
		for(int i=0;i<elements.length;i++) {
		 st.add(String.valueOf(elements[i]));
			}
		return st.toString();
	}
	
	public void removeIndex(int index1) {
		Object[] newlement=new Object[index];
		
		for(int i=0;i<elements.length- 1;i++) {
			if(i<index1) {
				newlement[i] =	elements[i];
			}
			else {
				newlement[i]=elements[i+1];
			}
		}
		
		elements=newlement;
		index--;
	}
	
}
