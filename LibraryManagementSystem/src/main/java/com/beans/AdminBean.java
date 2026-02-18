package com.beans;

public class AdminBean {
	
	private String aName;
	private String aPass;
	private String aFName;
	private String aLName;
	private String aMailId;
	private String aPhNo;

	public AdminBean() {
		super();
	}

	public AdminBean(String aName, String aPass, String aFName, String aLName, String aMailId, String aPhNo) {
		super();
		this.aName = aName;
		this.aPass = aPass;
		this.aFName = aFName;
		this.aLName = aLName;
		this.aMailId = aMailId;
		this.aPhNo = aPhNo;
	}

	public String getaName() {
		return aName;
	}

	public void setaName(String aName) {
		this.aName = aName;
	}

	public String getaPass() {
		return aPass;
	}

	public void setaPass(String aPass) {
		this.aPass = aPass;
	}

	public String getaFName() {
		return aFName;
	}

	public void setaFName(String aFName) {
		this.aFName = aFName;
	}

	public String getaLName() {
		return aLName;
	}

	public void setaLName(String aLName) {
		this.aLName = aLName;
	}

	public String getaMailId() {
		return aMailId;
	}

	public void setaMailId(String aMailId) {
		this.aMailId = aMailId;
	}

	public String getaPhNo() {
		return aPhNo;
	}

	public void setaPhNo(String aPhNo) {
		this.aPhNo = aPhNo;
	}

	@Override
	public String toString() {
		return "AdminBean [aName=" + aName + ", aPass=" + aPass + ", aFName=" + aFName + ", aLName=" + aLName
				+ ", aMailId=" + aMailId + ", aPhNo=" + aPhNo + "]";
	}
	
	
	
	

}
