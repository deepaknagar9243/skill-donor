package com.model;

public class LearnerModel {
private int learner_id;
private String name;
private String email;
private String phone;
private String city;
public LearnerModel(int learner_id, String name, String email, String phone, String city) {
	super();
	this.learner_id = learner_id;
	this.name = name;
	this.email = email;
	this.phone = phone;
	this.city = city;
}
public int getLearner_id() {
	return learner_id;
}
public void setLearner_id(int learner_id) {
	this.learner_id = learner_id;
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
public String  getPhone() {
	return phone;
}
public void setPhone(String  phone) {
	this.phone = phone;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
@Override
public String toString() {
	return "LearnerModel [learner_id=" + learner_id + ", name=" + name + ", email=" + email + ", phone=" + phone
			+ ", city=" + city + "]";
}

}