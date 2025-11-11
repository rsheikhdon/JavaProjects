import java.util.Random;

public class Fortunes {
	static String[] fortunes = {"Do not be afraid of competition", 
			"An exciting opportunity lies ahead of you", 
			"You love peace",
			"Get your mind set…confidence will lead you on", 
			"You will always be surrounded by true friends", 
			"Sell your ideas-they have exceptional merit", 
			"Sell your ideas-they have exceptional merit",
			"You should be able to undertake and complete anything", 
			"You are kind and friendly", 
			"You are wise beyond your years", 
			"Your ability to juggle many tasks will take you far",
			"A routine task will turn into an enchanting adventure", 
			"Beware of all enterprises that require new clothes", 
			"Be true to your work, your word, and your friend" };


	public static void main(String[] args) {
		Random rand = new Random();
		int r = rand.nextInt(fortunes.length);
		System.out.println("Your fortune today is: " + fortunes [r] + "!");

	}

}