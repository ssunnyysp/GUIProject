package ca.ucalgary.groupprojectgui.core;

//DemoProject: NFL Quarterback Tracker
//Authors: Sunny Singh (TUT 3)
//         Dakshveer Singh (TUT 8)
//      `  Jasnam Singh (TUT 3)

public class Main {
    public static void main(String[] args) {
        if (args.length > 2) {
            System.out.println("Expected one command line argument for file to load from");
        }
        Data data = new Data(); // Create a Data object
        Menu menu = new Menu(data); // Pass the Data object to the Menu constructor
        menu.menuLoop(); // Start the menu loop
    }
}




