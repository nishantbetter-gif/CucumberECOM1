package learning;

import java.util.regex.Pattern;

public class dmo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean matchesstatus=Pattern.matches("[Nn]ishan[tk]*","nishant");

		if(matchesstatus) System.out.println("Matched");
		else System.out.println("Not Matched");
	}

}
