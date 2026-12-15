package statics;

public class Friend {
    String name;
    static int numOfFriends;

    Friend(String name) {
        this.name = name;
        numOfFriends++;
    }

    static void showNumOfFriends() {
        System.out.println("You have " + numOfFriends + " total of friends.");
    }
}
