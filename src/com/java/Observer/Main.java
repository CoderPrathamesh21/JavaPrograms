package com.java.Observer;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		YoutubeChannel channel = new YoutubeChannel();
		
		Subscriber alex = new Subscriber("alex");
		
		Subscriber bob = new Subscriber("bob");
		
		channel.subscribe(alex);
		channel.subscribe(bob);
		
		channel.newVideoUploaded("Learning Design Patterns");
		channel.newVideoUploaded("New Springboot course");
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			System.out.println("Press 1 to upload video");
			System.out.println("Press 2 create new subscriber");
			System.out.println("Press 3 to exit");
			
			int c = sc.nextInt();
			
			if (c == 1) {
				//new video upload code
				
				System.out.println("Enter video title: ");
				String videoTitle = sc.next();
				
				channel.newVideoUploaded(videoTitle);
				
			}
			else if (c ==2 ) {
				//create new subscriber code
				
				System.out.println("Enter subscriber name: ");
				String subName = sc.next();
				
				Subscriber subscriber = new Subscriber(subName);
				
				channel.subscribe(subscriber);
				
			}
			else if (c == 3){
				//exit
				
				System.out.println("Thank you for using App");
				break;
			}
			else {
				//exit wrong input
				System.out.println("Invalid input");
			}
			
		}

	}

}
