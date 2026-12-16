# CMSC133-Final-Project-Tora-Kono
Final Project for CMSC133

This Java application manages the members of a soccer team, including players, coaching staff, and performance staff. It allows a team manager to add, find, update, and remove members, track player conditions and staff availability, and assign players to staff with matching specialties. Completing a help session improves a player’s condition by one level. The application also displays the team roster and exports it to a text file.

## Proposal

I want to create a database that includes the members of a soccer team. There is going to be a parent class called Members, and child classes that include coaching staff(technical staff), performance centered people, and players. Members' class will have general variables, such as name, and age. Coaching staff would have parameters that specific job title, and ratings. Performance centered people will have a target keyword, which may be nutrition, therapy, etc. players will have their position, condition, and a boolean if they are a regular starter or not. There will be methods that players can have. For example, the seekHelp method can situate a specific player to a specific trainee from a performance centered class. Recursion may be used here so it finds availability. If the coaching staff has too many bad ratings, they can be sacked. If the condition for a player is too low, they have a higher risk of an injury when they play

## Instructions for Running and Compiling

In Eclipse, right-click Main.java and select Run As--> Java Application
When the roster is exported, it should be saved in the program's working directory. 

## Class List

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


## Features: 
- **Roster management:** Add, find, and remove members using unique IDs, and view the total member count. Duplicate IDs are rejected.
- **Player information:** View and update positions, conditions, and starter status.
- **Staff information:** Record coaching specialties and ratings, along with performance staff specialties such as nutrition, conditioning, psychology, and injury support.
- **Help assignment:** Recursively search for an available staff member whose specialty matches a player’s request. Assigned staff become unavailable until the session ends.
- **Condition improvement:** Completing a help session improves the player’s condition by one level: injured → bad → mediocre → excellent.
- **Safe removal:** Prevent removal of unavailable staff. Removing a player releases their assigned helper without improving their condition.
- **Roster display and export:** Display clearly labeled member details and save the roster to a text file.
- **Input validation:** Reject negative ages, invalid specialties, invalid conditions, and coaching ratings outside 0–10.


## Challenges:

The biggest challenge was creating the recursive method to check for availability in the seekHelp method. I was confused on how to tackle this method in general Eventually, AI helped me create that part of the code, but later realized that I needed to use 2 methods instead of one to make the code less confusing. Additionally, I forgot that I could use casting to cast the members into HelpProviders if they were a staff. I think I didn't really see the benefits of interfaces up until this point where it was useful for casting the staff classes so that it was much more easier to iterate. 

## Debugging Summary

The bugs I found was mainly in the removeMember method. I found these errors when I was double checking the public and release tests that the AI prepared, and I saw that there was an error in that method. Before, it would bug the code when there was a staff assigned to a player, and then when the removeMember method was called, the staff was removed, but also assigned to the player at the same time? Logically that didn't really make sense, so I had to go back and change my code so that the remove method is blocked when a staff is working with a player. Additionally, when a student was working with a staff, and when the remove method was called, the finishHelp method was called so the assignment gets released. However, that means that when i removed a player, it automatically improved their condition if they were assigned to someone. I had to create a separate method called cancelHelp so that it didn't improve the player's condition. 


## AI Usage

I used AI to assist me in creating the general flow of this code, such as where to use the required criteria. It helped me write the recursion code for finding and determining the availability of the staff. Finally, I used AI to create the public/release test, as well as the main file along with the test case that includes the expected and actual results. 




