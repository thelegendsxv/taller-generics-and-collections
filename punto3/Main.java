package punto3;

import java.util.Set;
import java.util.TreeSet;
public class Main {

	public static void main(String[] args) {
		Set set = new TreeSet();
		set.add(new String("Chicago"));
		set.add(new String("Boston"));
		set.add(new String("Alabama"));
		set.add(new String("Chicago"));
		System.out.println(set);
	}
}
// Chicago
// Boston
//Alabama
