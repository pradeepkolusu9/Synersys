package comparable;

import java.util.Objects;

final public class Iphone {
	String name;
	int vr;
	int yop;
	public Iphone(String name, int vr, int  yop) {
		super();
		this.name = name;
		this.vr = vr;
		this.yop = yop;
	}
	@Override
	public int hashCode() {
		return Objects.hash(name, vr, yop);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Iphone other = (Iphone) obj;
		return Objects.equals(name, other.name) && vr == other.vr && yop == other.yop;
	}
	@Override
	public String toString() {
		return "Iphone [name=" + name + ", vr=" + vr + ", yop=" + yop + "]";
	}

}
