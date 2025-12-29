import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println();
        System.out.println("Welcome to the Party of Heroes!");
        System.out.println();

        /** Array type: Set */
            /** HashSet: It has no order and does not accept duplicate records */
            Set<String> superHeroes = new HashSet<>();
            superHeroes.add("Spider-Man"); // Super Heroe number 1
            superHeroes.add("Batman"); // Super Heroe number 2
            superHeroes.add("Super-Man"); // Super Heroe number 3
            superHeroes.add("Goku"); // Super Heroe number 4
            superHeroes.add("Kenshin Himura"); // Super Heroe number 5
            /** This is not a Super Heroe and he gets to the Party of Super Heroes too late! */
            superHeroes.add("Hisoka Morow"); // Anti Heroe number 1
            /** Container structure to confirm whether the Super Heroe is in the Party of Super Heroes */
            if (superHeroes.contains("Spider-Man")) {
                System.out.println("Spider-Man is in the party!");
            }
            /** Remove a Super Heroes from the Party of Super Heroes */
            superHeroes.remove("Super-Man");
            if (!superHeroes.contains("Super-Man")) {
                System.out.println("Super-Man has left the Party of Super Heroes!");
            }
            /** Goku is so fast that he left the Party of Super Heroes but he gets back in a blink! */
            superHeroes.add("Goku");
            superHeroes.add("Goku");
            superHeroes.add("Goku");
            /** Structure of Control: if-else */
            if (superHeroes.isEmpty()) {
                System.out.println("The Party of Super Heroes has finished!");
            } else {
                System.out.println("Still remain " + superHeroes.size() + " Super Heroes in the Party.");
                System.out.println("The Party of Super Heroes is still going strong!");
            }
            System.out.println("Who are still in the Party of Super Heroes?");
            /** Structure of Repetition: for */
            for (String superHeroe : superHeroes) {
                System.out.println("The Super Heroe: " + superHeroe + ", is in the Party of Super Heroes");
            }

            /** TreeSet: It has order and does not accept duplicate records */
            // Set<String> superHeroes = new TreeSet<>();
            // superHeroes.add("Spider-Man"); // Super Heroe number 1
            // superHeroes.add("Batman"); // Super Heroe number 2
            // superHeroes.add("Super-Man"); // Super Heroe number 3
            // superHeroes.add("Goku"); // Super Heroe number 4
            // superHeroes.add("Kenshin Himura"); // Super Heroe number 5
            // /** This is not a Super Heroe and he gets to the Party of Super Heroes too late! */
            // superHeroes.add("Hisoka Morow"); // Anti Heroe number 1
            // /** Container structure to confirm whether the Super Heroe is in the Party of Super Heroes */
            // if (superHeroes.contains("Spider-Man")) {
            //     System.out.println("Spider-Man is in the party!");
            // }
            // /** Remove a Super Heroes from the Party of Super Heroes */
            // superHeroes.remove("Super-Man");
            // if (!superHeroes.contains("Super-Man")) {
            //     System.out.println("Super-Man has left the Party of Super Heroes!");
            // }
            // /** Goku is so fast that he left the Party of Super Heroes but he gets back in a blink! */
            // superHeroes.add("Goku");
            // superHeroes.add("Goku");
            // superHeroes.add("Goku");
            // /** Structure of Control: if-else */
            // if (superHeroes.isEmpty()) {
            //     System.out.println("The Party of Super Heroes has finished!");
            // } else {
            //     System.out.println("Still remain " + superHeroes.size() + " Super Heroes in the Party.");
            //     System.out.println("The Party of Super Heroes is still going strong!");
            // }
            // System.out.println("Who are still in the Party of Super Heroes?");
            // /** Structure of Repetition: for */
            // for (String superHeroe : superHeroes) {
            //     System.out.println("The Super Heroe: " + superHeroe + ", is in the Party of Super Heroes");
            // }

            /** LinkedHashSet: It has order and does not accept duplicate records */
            // Set<String> superHeroes = new LinkedHashSet<>();
            // superHeroes.add("Spider-Man"); // Super Heroe number 1
            // superHeroes.add("Batman"); // Super Heroe number 2
            // superHeroes.add("Super-Man"); // Super Heroe number 3
            // superHeroes.add("Goku"); // Super Heroe number 4
            // superHeroes.add("Kenshin Himura"); // Super Heroe number 5
            // /** This is not a Super Heroe and he gets to the Party of Super Heroes too late! */
            // superHeroes.add("Hisoka Morow"); // Anti Heroe number 1
            // /** Container structure to confirm whether the Super Heroe is in the Party of Super Heroes */
            // if (superHeroes.contains("Spider-Man")) {
            //     System.out.println("Spider-Man is in the party!");
            // }
            // /** Remove a Super Heroes from the Party of Super Heroes */
            // superHeroes.remove("Super-Man");
            // if (!superHeroes.contains("Super-Man")) {
            //     System.out.println("Super-Man has left the Party of Super Heroes!");
            // }
            // /** Goku is so fast that he left the Party of Super Heroes but he gets back in a blink! */
            // superHeroes.add("Goku");
            // superHeroes.add("Goku");
            // superHeroes.add("Goku");
            // /** Structure of Control: if-else */
            // if (superHeroes.isEmpty()) {
            //     System.out.println("The Party of Super Heroes has finished!");
            // } else {
            //     System.out.println("Still remain " + superHeroes.size() + " Super Heroes in the Party.");
            //     System.out.println("The Party of Super Heroes is still going strong!");
            // }
            // System.out.println("Who are still in the Party of Super Heroes?");
            // /** Structure of Repetition: for */
            // for (String superHeroe : superHeroes) {
            //     System.out.println("The Super Heroe: " + superHeroe + ", is in the Party of Super Heroes");
            // }

         //* Array type: List */
            // /** ArrayList: It has the given order and it does accept duplicated records, also it is efficient for getters and setters */
            // List<String> superHeroes = new ArrayList<>();
            // superHeroes.add("Spider-Man"); // Super Heroe number 1
            // superHeroes.add("Batman"); // Super Heroe number 2
            // superHeroes.add("Super-Man"); // Super Heroe number 3
            // superHeroes.add("Goku"); // Super Heroe number 4
            // superHeroes.add("Kenshin Himura"); // Super Heroe number 5
            // /** This is not a Super Heroe and he gets to the Party of Super Heroes too late! */
            // superHeroes.add("Hisoka Morow"); // Anti Heroe number 1
            // /** Container structure to confirm whether the Super Heroe is in the Party of Super Heroes */
            // if (superHeroes.contains("Spider-Man")) {
            //     System.out.println("Spider-Man is in the party!");
            // }
            // /** Set method is going to set or create a new record by index */
            // superHeroes.set(5, "Wolverine");
            // System.out.println("There is a new Super Heroe in the party, and he is not Hisoka Morow (since he was not a Heroe to start with), and he is the amazing " + superHeroes.get(5));
            // /** Remove a Super Heroes from the Party of Super Heroes by using index*/
            // superHeroes.remove(2); // Remove by index
            // if (!superHeroes.contains("Super-Man")) {
            //     System.out.println();
            //     System.out.println("Super-Man has left the Party of Super Heroes!");
            // }
            // /** Goku is so fast that he left the Party of Super Heroes but he gets back in a blink! 
            //  * However, if you uncomment the following lines, you will see that Goku gets added multiple times since ArrayList allows duplicates.
            // */
            // // superHeroes.add("Goku");
            // // superHeroes.add("Goku");
            // // superHeroes.add("Goku");
            // System.out.println();
            // System.out.println("There is one drunk Super Heroe. He is " + superHeroes.get(4) + "... But he is an Anti Heroe...");
            // /** Structure of Control: if-else */
            // if (superHeroes.isEmpty()) {
            //     System.out.println();
            //     System.out.println("The Party of Super Heroes has finished!");
            // } else {
            //     System.out.println();
            //     System.out.println("Still remain " + superHeroes.size() + " Super Heroes in the Party. The Party of Super Heroes is still going strong!");
            // }
            // System.out.println();
            // System.out.println("Who are still in the Party of Super Heroes?");
            // /** Structure of Repetition: for */
            // for (String superHeroe : superHeroes) {
            //     System.out.println();
            //     System.out.println("The Super Heroe: " + superHeroe + ", is in the Party of Super Heroes");
            //     System.out.println();
            // }

            // /** LinkedList: It has the given order and it does accept duplicated records. it is a doubly-linked list */
            // List<String> superHeroes = new LinkedList<>();
            // superHeroes.add("Spider-Man"); // Super Heroe number 1
            // superHeroes.add("Batman"); // Super Heroe number 2
            // superHeroes.add("Super-Man"); // Super Heroe number 3
            // superHeroes.add("Goku"); // Super Heroe number 4
            // superHeroes.add("Kenshin Himura"); // Super Heroe number 5
            // /** This is not a Super Heroe and he gets to the Party of Super Heroes too late! */
            // superHeroes.add("Hisoka Morow"); // Anti Heroe number 1
            // /** Container structure to confirm whether the Super Heroe is in the Party of Super Heroes */
            // if (superHeroes.contains("Spider-Man")) {
            //     System.out.println("Spider-Man is in the party!");
            // }
            // /** Set method is going to set or create a new record by index */
            // superHeroes.set(5, "Wolverine");
            // System.out.println("There is a new Super Heroe in the party, and he is not Hisoka Morow (since he was not a Heroe to start with), and he is the amazing " + superHeroes.get(5));
            // /** Remove a Super Heroes from the Party of Super Heroes by using index*/
            // superHeroes.remove(2); // Remove by index
            // if (!superHeroes.contains("Super-Man")) {
            //     System.out.println();
            //     System.out.println("Super-Man has left the Party of Super Heroes!");
            // }
            // /** Goku is so fast that he left the Party of Super Heroes but he gets back in a blink! 
            //  * However, if you uncomment the following lines, you will see that Goku gets added multiple times since ArrayList allows duplicates.
            // */
            // // superHeroes.add("Goku");
            // // superHeroes.add("Goku");
            // // superHeroes.add("Goku");
            // System.out.println();
            // System.out.println("There is one drunk Super Heroe. He is " + superHeroes.get(4) + "... But he is an Anti Heroe...");
            // /** Structure of Control: if-else */
            // if (superHeroes.isEmpty()) {
            //     System.out.println();
            //     System.out.println("The Party of Super Heroes has finished!");
            // } else {
            //     System.out.println();
            //     System.out.println("Still remain " + superHeroes.size() + " Super Heroes in the Party. The Party of Super Heroes is still going strong!");
            // }
            // System.out.println();
            // System.out.println("Who are still in the Party of Super Heroes?");
            // /** Structure of Repetition: for */
            // for (String superHeroe : superHeroes) {
            //     System.out.println();
            //     System.out.println("The Super Heroe: " + superHeroe + ", is in the Party of Super Heroes");
            //     System.out.println();
            // }

            // /** Vector: It has the given order and it does accept duplicated records. it is better for a multithreaded environment */
            // List<String> superHeroes = new Vector<>();
            // superHeroes.add("Spider-Man"); // Super Heroe number 1
            // superHeroes.add("Batman"); // Super Heroe number 2
            // superHeroes.add("Super-Man"); // Super Heroe number 3
            // superHeroes.add("Goku"); // Super Heroe number 4
            // superHeroes.add("Kenshin Himura"); // Super Heroe number 5
            // /** This is not a Super Heroe and he gets to the Party of Super Heroes too late! */
            // superHeroes.add("Hisoka Morow"); // Anti Heroe number 1
            // /** Container structure to confirm whether the Super Heroe is in the Party of Super Heroes */
            // if (superHeroes.contains("Spider-Man")) {
            //     System.out.println("Spider-Man is in the party!");
            // }
            // /** Set method is going to set or create a new record by index */
            // superHeroes.set(5, "Wolverine");
            // System.out.println("There is a new Super Heroe in the party, and he is not Hisoka Morow (since he was not a Heroe to start with), and he is the amazing " + superHeroes.get(5));
            // /** Remove a Super Heroes from the Party of Super Heroes by using index*/
            // superHeroes.remove(2); // Remove by index
            // if (!superHeroes.contains("Super-Man")) {
            //     System.out.println();
            //     System.out.println("Super-Man has left the Party of Super Heroes!");
            // }
            // /** Goku is so fast that he left the Party of Super Heroes but he gets back in a blink! 
            //  * However, if you uncomment the following lines, you will see that Goku gets added multiple times since ArrayList allows duplicates.
            // */
            // // superHeroes.add("Goku");
            // // superHeroes.add("Goku");
            // // superHeroes.add("Goku");
            // System.out.println();
            // System.out.println("There is one drunk Super Heroe. He is " + superHeroes.get(4) + "... But he is an Anti Heroe...");
            // /** Structure of Control: if-else */
            // if (superHeroes.isEmpty()) {
            //     System.out.println();
            //     System.out.println("The Party of Super Heroes has finished!");
            // } else {
            //     System.out.println();
            //     System.out.println("Still remain " + superHeroes.size() + " Super Heroes in the Party. The Party of Super Heroes is still going strong!");
            // }
            // System.out.println();
            // System.out.println("Who are still in the Party of Super Heroes?");
            // /** Structure of Repetition: for */
            // for (String superHeroe : superHeroes) {
            //     System.out.println();
            //     System.out.println("The Super Heroe: " + superHeroe + ", is in the Party of Super Heroes");
            //     System.out.println();
            // }


    }
}
