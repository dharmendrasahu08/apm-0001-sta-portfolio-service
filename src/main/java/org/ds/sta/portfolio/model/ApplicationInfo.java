package org.ds.sta.portfolio.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "name", "version", "org","dept" })
public class ApplicationInfo {
	private String name;
	private String version;
	private String org;
	private String dept;
	
	
	public ApplicationInfo(String name, String version) {
		super();
		this.name = name;
		this.version = version;
	}
	@Override
	public int hashCode() {
		return Objects.hash(dept, name, org, version);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ApplicationInfo other = (ApplicationInfo) obj;
		return Objects.equals(dept, other.dept) && Objects.equals(name, other.name) && Objects.equals(org, other.org)
				&& Objects.equals(version, other.version);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	public String getOrg() {
		return org;
	}
	public void setOrg(String org) {
		this.org = org;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	
	

}
