package Priority;

import org.testng.annotations.Test;

public class SamePriority {
	
	@Test(priority = 6)
	public void c_method() {
		System.out.println("I'm in method C");
	}

	@Test(priority = 5)
	public void b_method() {
		System.out.println("I'm in method B");
	}

	@Test(priority = 6)
	public void a_method() {
		System.out.println("I'm in method A");
	}

	@Test(priority = 4)
	public void e_method() {
		System.out.println("I'm in method E");
	}

	@Test(priority = 2)
	public void d_method() {
		System.out.println("I'm in method D");

	}

}
