package cm.map;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class SortingMap {
	
	public static void main(String[] args) {
		
		Map<Employee, Department> map1 = new HashMap<Employee,Department>();
		
		map1.put(new Employee(12, "naven"), new Department(3, "cse"));
		map1.put(new Employee(11, "king"), new Department(2, "it"));
		map1.put(new Employee(12, "naven"), new Department(1, "cse"));
		
		
		System.out.println(map1.size());
		List<Map.Entry<Employee, Department>> list2 = new ArrayList<Map.Entry<Employee,Department>>(map1.entrySet());
		
		Collections.sort(list2, new Comparator<Map.Entry<Employee, Department>>() {

			@Override
			public int compare(Entry<Employee, Department> o1, Entry<Employee, Department> o2) {
				// TODO Auto-generated method stub
				return o1.getValue().getDeptame().compareTo(o2.getValue().getDeptame());
			}
		});;
		
		System.out.println(list2);
		/*
		 * Map<String, Integer> map = new HashMap<String,Integer>();
		 * 
		 * map.put("naven", 22); map.put("king", 222); map.put("abc", 111);
		 * map.put("eee", 2222); System.out.println(map);
		 * 
		 * Set<Map.Entry<String, Integer>> st1= map.entrySet(); List<Map.Entry<String,
		 * Integer>> ist = new ArrayList<>(st1);
		 * 
		 * Collections.sort(ist,new Comparator<Map.Entry<String, Integer>>() {
		 * 
		 * 
		 * 
		 * @Override public int compare(Entry<String, Integer> o1, Entry<String,
		 * Integer> o2) { // TODO Auto-generated method stub return
		 * o1.getValue().compareTo(o2.getValue()); } });
		 * 
		 * System.out.println(ist);
		 * 
		 * Collections.sort(ist,new KeyComparator()); System.out.println(ist);
		 * Map<String,Integer> m1=new LinkedHashMap<String,Integer>(); for(int
		 * i=0;i<ist.size();i++) { Map.Entry<String,Integer>m=ist.get(i);
		 * m1.put(m.getKey(), m.getValue());
		 * 
		 * } System.out.println(m1);
		 */
}
	
}
