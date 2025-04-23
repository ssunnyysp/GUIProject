# Information
Program: NFL Quarterback Tracker  
Authors: Dakshveer Singh (TUT 8), 
Sunny Singh (TUT 3),\
& Jasnam Singh (TUT 3)

# What it does  
This GUI is a NFL Quarterback tracker able to save and load files along with taking inputs from user.  

# Class Information (Basic)
Data: Stores all statistical data, including teams, players, and stats\
Player: Abstract parent class\
QuarterBack: Child class to Player\
QuarterBackComparator: Methods that compare objects\
Statistics: Getter methods for stats\
FileLoader: Loads in files (.csv only)\
FileSaver: Saves files (.csv only)\
Main: Launches program\
Menu: Interactions with main to handle any user input\
MainGUI: Launches GUI\
MainController: Interacts with GUI to handle user inputs\



# How to run it  
java --module-path "C:\Program Files\Java\javafx-sdk-24\lib" --add-modules javafx.controls,javafx.fxml -jar GroupProject-GUi.jar  
  
Step 1: Navigate to the main folder of the demo titled 'groupprojectgui'
where you can see all of the overall folders.   
Step 2: Open the command line by entering 'cmd' 
in the files explorer window above the folders where it currently shows the directory path.  
Step 3: Copy and paste the above line of code in one full line into the terminal and press enter.

# How to interact with it (GUI)
To launch the GUI, run the program from the file called "MainGUI." 

Once loaded, on the left side of the GUI are options that you can use to add data, including teams, quarterbacks, and statistical data.
On the right side of the GUI, you can view the different types of statistics based on different criteria, including the 8 special functions.

On the top right of the GUI, under the "File" option, there are two possible there are options to choose from. First is Load File, where the user can choose a correctly formatted .csv file to load in from within their computer. 
On the other hand, user can choose Save, which allows the user to save the data they have inputted into a .csv file while also choosing its location.

As for launching from "Main," inputting data is all the same, along with the 8 special functions.
As for loading, users must type in the name of the formatted file followed by .csv. Additionally, as for saving, users must type the name of the file they want to create followed by .csv.


