package Hospitalms;

import java.util.*;
public class patinet<T> extends User{
	private String name;
	public patinet(String date, int age, String email,String name) {
		super(date, age, email);
		this.name=name;
		
	}

	@Override
	public int hashCode() {
		return Objects.hash(name);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		patinet other = (patinet) obj;
		return Objects.equals(name, other.name);
	}
	


	@Override
	public String toString() {
		return "patinet [name=" + name + ", date=" + date + ", age=" + age + ", email=" + email + "]";
	}
	
}
