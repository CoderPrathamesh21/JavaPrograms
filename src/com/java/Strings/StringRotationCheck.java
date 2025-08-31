package com.java.Strings;

public class StringRotationCheck {

	public static void main(String[] args) {
		
		String originalString = "Green";
		String toBeChecked = "enGre";
		
		System.out.println(checkStringRotation(originalString, toBeChecked));
		
		int rotationCharacter = 2;
		
		//incase of rotationCharacter greater than string length
		rotationCharacter = rotationCharacter % originalString.length();
		
		//left rotate
		System.out.println(leftRotation(originalString, rotationCharacter));
		
		//right rotate
		System.out.println(rightRotation(originalString, rotationCharacter));
		
	}

	private static String rightRotation(String originalString, int rotationCharacter) {
		
		int partition = originalString.length() - rotationCharacter;
		
		String rightRotated = originalString.substring(partition) + originalString.substring(0, partition);
		
		return rightRotated;
	}

	private static String leftRotation(String originalString, int rotationCharacter) {
		
		String leftRotated = originalString.substring(rotationCharacter) + originalString.substring(0, rotationCharacter);
		
		return leftRotated;
	}

	private static boolean checkStringRotation(String originalString, String toBeChecked) {
		
		String concatenatedString = originalString + toBeChecked;
		
		if (concatenatedString.contains(toBeChecked))
			return true;
	
	return false;
	
	}

}
