# Test Plan

Tests were performed using Main.java. Actual results were recorded
from the program's console output.

## Public Tests — Basic Functionality

| Test case | Input/action | Expected result | Actual result |
| --- | --- | --- | --- |
| Add members | Add two players, one coach, and one performance staff member | Count becomes 4 | Count was 4 |
| Display roster | Print the team | All four members appear with role labels | All four appeared with correct labels |
| Find existing member | findMember(1) | Returns Tora's information | Returned Tora's information |
| Update player | Set Leo's position to Defender, condition to bad, and starter to true | Updated values appear | Displayed Defender, bad, and true |
| Update coach | Set specialty to Goalkeeping and rating to 9 | Updated values appear | Displayed Goalkeeping and 9 |
| Update performance specialty | Set Jamie's specialty to conditioning | Specialty changes | Displayed conditioning |
| Assign helper | Tora requests conditioning help | Returns true; trainer becomes unavailable | Helper assigned; availability was false |
| Complete help | Injured Tora completes the assigned session | Condition becomes bad; trainer becomes available | Condition was bad; availability was true |
| Improve condition through sessions | Complete two further sessions | Condition becomes mediocre, then excellent | Displayed mediocre, then excellent |
| Cancel help | Leo cancels coaching help | Condition stays bad; coach becomes available | Condition stayed bad; availability was true |
| Remove available staff | removeMember(4) after the trainer is released | Returns true | Returned true |
| Final roster | Display roster after removals | Two members remain: Tora and Alex | Count was 2; Tora and Alex remained |
| Export roster | saveToFile("roster.txt") | File contains the final roster | Save message appeared; correct contents appeared |

## Release Tests — Edge Cases and Validation

| Test case | Input/action | Expected result | Actual result |
| --- | --- | --- | --- |
| Find missing member | findMember(99) | Returns null | Returned null |
| Prevent removing busy staff | Remove Jamie while assigned to Tora | Returns false | Removal was blocked |
| Prevent double booking | Leo requests the trainer while the trainer is busy | Returns false | Returned false |
| Prevent multiple helpers per player | Tora requests another helper while already assigned one | Returns false | Returned false |
| Maintain excellent condition | Complete help when condition is excellent | Condition stays excellent | Condition stayed excellent |
| Remove player receiving help | Remove Leo while assigned to the coach | Player removed; coach released; condition unchanged | Returned true; coach available; condition stayed bad |
| Remove missing member | removeMember(99) | Returns false | Returned false |
| Request missing specialty | Request nutrition help with no matching provider | Returns false | Returned false |
| Reject duplicate ID | Add Tora again | Throws IllegalArgumentException | Printed "Member ID already exists" |
| Reject invalid rating | coach.setRating(11) | Throws IllegalArgumentException | Printed "Invalid Rating" |
| Reject invalid specialty | trainer.setSpeciality("cooking") | Throws IllegalArgumentException | Printed "Invalid speciality" |
| Reject invalid condition | player.setCondition("unknown") | Throws IllegalArgumentException | Printed "Invalid condition" |
| Reject negative age | Create a member with age -1 | Throws IllegalArgumentException | Printed "not a valid age" |


## JUnit Test Results

- PublicTests.java: All tests passed; 0 failures and 0 errors.
- ReleaseTests.java: All tests passed; 0 failures and 0 errors.
