package cm.map;

public class Employee  {

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + "]";
	}
	private int empid;
	public Employee(int empid, String empname) {
		super();
		this.empid = empid;
		this.empname = empname;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	private String empname;
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.empid;
	}
	@Override
	public boolean equals(Object obj) {
		Employee e =(Employee) obj;
		if(empid==e.getEmpid()) {
			return true;
		}
		// TODO Auto-generated method stub
		return false;
	}
	
}
