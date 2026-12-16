# CMSC133-Final-Project-Tora-Kono
Final Project for CMSC133

This Java File is a simple project where it manages a Soccer Team. However, this code is applicable to other sports teams with a few editing.

Instructions for running and compiling:

In Eclipse, right-click Main.java and select Run As--> Java Application
When the roster is exported, it should be saved in the program's working directory. 

**Class List:**

**Members:**
This class is the superclass that holds the name, the age, and the unique id number. The role of this class is to have a common class among specific roles and titles. It provides the getters and setters of the general information

**PerformanceStaff:**
This class is the sub class of Members that holds the speciality and if they are available. Additionally, it implements HelpProvider to offer help matching its speciality

**CoachingStaff:**
This class is the sub class of Members that holds the speciality, rating, and if they are available. Additionally, it implements Helpprovider to offer help matching its speciality. 

**Player:**
Stores position, condition, and if they are a starter or not. 

**Team:**
Manages the member list: it allows manipulation of team and finding members. Displays the roster, and exports to text file. 

HelpProvider:
Interface that methods staff must implement which checks whether they can help or not

**Main:**
contains the main method


**Features:**

- **Roster management:** Add, find, and remove members using unique IDs, and view the total member count. Duplicate IDs are rejected.
- **Player information:** View and update positions, conditions, and starter status.
- **Staff information:** Record coaching specialties and ratings, along with performance staff specialties such as nutrition, conditioning, psychology, and injury support.
- **Help assignment:** Recursively search for an available staff member whose specialty matches a player’s request. Assigned staff become unavailable until the session ends.
- **Condition improvement:** Completing a help session improves the player’s condition by one level: injured → bad → mediocre → excellent.
- **Safe removal:** Prevent removal of unavailable staff. Removing a player releases their assigned helper without improving their condition.
- **Roster display and export:** Display clearly labeled member details and save the roster to a text file.
- **Input validation:** Reject negative ages, invalid specialties, invalid conditions, and coaching ratings outside 0–10.


One of the challenges I faced was the removing member method. Before, it would bug the code when there was a staff assigned to a player, and then when the removeMember method was called, the staff was removed, but also assigned to the player at the same time? Logically that didn't really make sense, so I had to go back and change my code so that the remove method is blocked when a staff is working with a player. Additionally, when a student was working with a staff, and when the remove method was called, the finishHelp method was called so the assignment gets released. However, that means that when i removed a player, it automatically improved their condition if they were assigned to someone. I had to create a separate method called cancelHelp so that it didn't improve the player's condition. 





