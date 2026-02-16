package JavaConsoleProjects;

import java.util.*;
import java.util.Scanner;


class Age {
	final int age;

	public Age(int age) {
		this.age = age;
	}
	public int getAge() {
		return age;
	}
}

class CastVote {
	final String party;

	public CastVote(String party) {
		this.party = party;
	}
	public String getParty() {
		return party;
	}

}

public class VotingSystem
{
	public static void main(String[] args) {
		Scanner get = new Scanner(System.in);
		System.out.println("Cast your vote\n");

		System.out.print("First Enter your Age: ");
		int age = get.nextInt();



		if(age >= 18) {

			System.out.println("\nYou're eligible to vote\n");


			//Listing the parties
			List<CastVote> parties = new ArrayList<>();
			parties.add(new CastVote("DMK"));
			parties.add(new CastVote("ADMK"));
			parties.add(new CastVote("BJP"));
			parties.add(new CastVote("INC"));

			//Showing parties
			System.out.println("Choose the Party you want to Vote:");
			for(int i=0; i < parties.size(); i++) {
				System.out.println((i+1) + ". " + parties.get(i).getParty());
			}

			// Casting your vote
			System.out.print("\nEnter the party number you want to vote: ");
			int partyNum = get.nextInt();
			//CastVote  selectedParty = parties.get(partyNum);
			System.out.print("\nYou Casted your Vote Successfully" + partyNum);

		}
		else {
			System.out.println("\nYour're not eligible\n");
		}
		get.close();
	}
}
