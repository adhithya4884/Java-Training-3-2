public class movies {

    public static void describeMovie(String movieName, String heroName, String description) {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Hero: " + heroName);
        System.out.println("Description: " + description);
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args) {

        describeMovie("Iron Man", "Tony Stark", "A genius billionaire becomes a superhero using a high-tech armored suit.");
        
        describeMovie("Spider-Man", "Peter Parker", "A young man gains spider-like powers and fights crime.");
    }
}
