package cm.map;

public class Department {
	
	private int depid;
	private String deptame;
	@Override
	public String toString() {
		return "Department [depid=" + depid + ", deptame=" + deptame + "]";
	}
	public Department(int depid, String deptame) {
		super();
		this.depid = depid;
		this.deptame = deptame;
	}
	public int getDepid() {
		return depid;
	}
	public void setDepid(int depid) {
		this.depid = depid;
	}
	public String getDeptame() {
		return deptame;
	}
	public void setDeptame(String deptame) {
		this.deptame = deptame;
	}

}
