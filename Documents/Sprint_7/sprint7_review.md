# Sprint 7 review report

## Sprint Goal
The goal for sprint 7 was to finalize some of the features that were already implemented,
but mostly the focus was on testing and quality assurance and documentation. 
We were able to fix bugs and usability issues that came up during testing. 

During testing we fixed the issue of the quiz opening up even after informing the user that
there were not enough questions in the quiz. We also fixed the issue of card deletion not updating
the library immediately by adding a confirmation alert after pressing delete.
This way the user is also able to cancel the deletion of a card as well as 
seeing the changes immediately.

We also updated the README.md file to reflect the changes made during the sprint
and made it easier to read.
## Completed User Stories / Tasks
- [x] Conducted individual and group Heuristic Evaluation of the application
    - All Heuristic reports [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Reports/Heuristics)
- [x] Finished localization for newer features
- [x] Tracked and fixed bugs
- [x] Conducted User Acceptance Testing
  - Acceptance test results [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Reports)



## Refactored Codebase
 - Moved the site switching functionx to a seperate pageController file to remove 
repeated code.
 - Added the confirmation alert to the delete card function
 - Added an alert function to the quiz page to inform the user that there are not enough questions to create a quiz
 - Added a function to the library page to update the library immediately after a card is deleted
 - Implemented the switches to all the pages

### User Acceptance test results
![img.png](img.png)

### SonarQube
<img src="sonarqube.png" alt="sonarqube.png" width="900"/>

### Code coverage
![codecoverage.png](codecoverage.png)

## What Went Well
 - Communication between team members was good
 - Managed to finish all sprint tasks in a timely manner
 - The team managed to meetup and work together during the sprint

## What Could Be Improved
  - none
## Time spent by each member during the sprint
| Team member     | Hours spent |
|-----------------|-------------|
| Aatu Laakso     | 18          |
| Janette Kotanen | 25          |
| Sonja Meskus    | 20          |
