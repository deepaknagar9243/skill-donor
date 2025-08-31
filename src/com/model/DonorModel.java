package com.model;

public class DonorModel {
	private int donor_id;
	private String name;
	private String email;
	private String phone;
	private String city;
	private String higher_qualification;
	public DonorModel(int donor_id, String name, String email, String phone, String city, String higher_qualification) {
		super();
		this.donor_id = donor_id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.city = city;
		this.higher_qualification = higher_qualification;
	}
	

	public int getDonor_id() {
		return donor_id;
	}
	public void setDonor_id(int donor_id) {
		this.donor_id = donor_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getHigher_qualification() {
		return higher_qualification;
	}
	public void setHigher_ualification(String higher_qualification, String higher_qualification1) {
		this.higher_qualification = higher_qualification1;
	}
	@Override
	public String toString() {
		return "DonorModel [donor_id=" + donor_id + ", name=" + name + ", email=" + email + ", phone=" + phone
				+ ", city=" + city + ", higher_qualification=" + higher_qualification + "]";
	}
	
}
