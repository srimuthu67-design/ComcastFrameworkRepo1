package practice_datadriventesting;


public class Generate_AlphaNumeric_Random_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=20;
		
		//Choose a Character random from the String
		String AlphaNumericString="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890";
		
		//Create string Buffer type of alpha numeric
		StringBuilder sb=new StringBuilder(n);
		
		for(int i=0;i<n;i++) {
			
			//Generate a Random number between 0 to alphanumeric variable length
			int index=(int)(AlphaNumericString.length()*Math.random());
			
			//add Character one by one in end of sb
			sb.append(AlphaNumericString.charAt(index));
		}
		
		System.out.println(sb);

	}

}
