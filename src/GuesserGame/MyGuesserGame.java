package GuesserGame;

import java.util.Scanner;

class Guesser{
	int GuesserNum;
	public int GuessserNumb() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Guesser kindly guess a number");
		GuesserNum=scan.nextInt();
		return GuesserNum;
		
	}
}

class Player{
	int PlayerNum;
	public int PlayerNumb() {
		Scanner scan = new Scanner(System.in);
		PlayerNum=scan.nextInt();
		return PlayerNum;
		
	}
}


class Umpire{
int Guessernum;
int Playernum1;
int Playernum2;
int Playernum3;

public void CollectNumFromGuesser() {
	Guesser Gu = new Guesser();
	Guessernum= Gu.GuessserNumb();
	
	
}
public void CollectNumFromPlayers() {
	System.out.println("Player1 kindly guess a number");
    Player P1 = new Player();
    Playernum1=P1.PlayerNumb();
    
    System.out.println("Player2 kindly guess a number");
	Player P2 = new Player();
	Playernum2=P2.PlayerNumb();
	
	System.out.println("Player3 kindly guess a number");
	Player P3 = new Player();
	Playernum3=P3.PlayerNumb();
	
	
}

public void Compare() {
	if(Guessernum==Playernum1) {
		if(Guessernum==Playernum2 && Guessernum==Playernum3 ) {
			System.out.println("All players won the game");
			
		}
		else if(Guessernum==Playernum2) {
			System.out.println("player 1 and player 2 won the game");
		}
		else if(Guessernum==Playernum3) {
			System.out.println("player 1 and player 3 won the game");
		}
		else {
			System.out.println("only player 1 won the game");
		}
		
	}
	else if(Guessernum==Playernum2) {
		if(Guessernum==Playernum3) {
			System.out.println("player 1 and player 3");
		}
		else {
			System.out.println("player 2");
		}
	}
	else if(Guessernum==Playernum3) {
		System.out.println("Only player 3 won the game");
	}
	else {
		
		System.out.println("All players lost the game");
	}
}

}

public class MyGuesserGame {

	public static void main(String[] args) {
		System.out.println("-------GAME STARTED-------");
		Umpire UM= new Umpire();
		UM.CollectNumFromGuesser();
		UM.CollectNumFromPlayers();
		UM.Compare();
		System.out.println("--------GAME OVER HAI REEEE--------");
		

	}

}
