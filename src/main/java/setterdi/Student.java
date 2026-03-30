package setterdi;

import java.util.List;

public class Student {
	private int id;
	private String name;
	private String dept;
	private String cgpa;
	private boolean isgrad;
	private String contact;
	private List<String> certifications;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getCgpa() {
		return cgpa;
	}
	public void setCgpa(String cgpa) {
		this.cgpa = cgpa;
	}
	public boolean isIsgrad() {
		return isgrad;
	}
	public void setIsgrad(boolean isgrad) {
		this.isgrad = isgrad;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public List<String> getCertifications() {
		return certifications;
	}
	public void setCertifications(List<String> certifications) {
		this.certifications = certifications;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", dept=" + dept + ", cgpa=" + cgpa + ", isgrad=" + isgrad
				+ ", contact=" + contact + ", certifications=" + certifications + "]";
	}

}