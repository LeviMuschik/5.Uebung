package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] myArray = {8,9,3,5,7};
		for (int j = 0; j < myArray.length/2; j++) {
			int neuerEintrag = myArray[j];
			myArray[j] = myArray[myArray.length - j -1];
			myArray[myArray.length - j - 1] = neuerEintrag;}
		System.out.println("myArray =");
	    for (int k = 0; k < myArray.length; k++) {
		    System.out.println(myArray[k]);}
	}

}

