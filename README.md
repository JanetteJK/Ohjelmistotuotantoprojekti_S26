# Flashers - flashcard application for studying

## Overview and Project Objectives

Flashers is a software that allows for the easy creation of and use of digital flashcards. By handling the flashcards digitally, they can be shared with users remotely and in multiples. This way, students and teachers can share their study materials with other students without unnecessary waste of resources or time,
while also removing the need for paper flashcards.

The target audience for the application is students and teachers. Users are able to create an account, log in and create, delete and view their own flashcards, as
well as create quizzes to test their knowledge.

The application is designed to be straightforward to use and support multiple languages.

The overall duration of the project is divided into eight sprints with a two-week sprint length.
The first four sprints are dedicated to the development of the application and the final four sprints are dedicated to the final testing, localization and quality assurance.

### Technologies and Dependencies

| Area           | Technology       |
|----------------|------------------|
| Language       | Java JDK 25      |
| Build tool     | Maven            |
| User Interface | JavaFX 20        |
| Database       | MariaDB          |
| Testing        | JUnit 5, Mockito |
| Code coverage  | JaCoCo           |
| CI/CD          | Jenkins          |
| Code Cleanup   | SonarQube        |

### Functional Testing
#### Unit testing
Unit test were implemented by using JUnit 5. Mockito was used to mock database and especially JavaFX components to prevent tests from opening GUI windows.
#### Jenkins
Jenkins was integrated to for CI/CD. The pipeline is as follows: 
1. Git repository
2. Jenkins
3. Maven build
4. JUnit tests
5. JACOCO
6. SonarQube Analysis
7. Docker image
8. Docker Hub
### Localisation
Localisation was implemented by using resource bundles. 
The user can change the language before signing in. The database localisation is handled by a translation table, which contains the translations for the flashcards.
#### Supported languages
- English
- Finnish
- Korean
- Japanese
## Product Vision
The product vision can be found in the Reports folder or by clicking [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Documents/Reports/Flashers_vision-1.pdf).
The main goal is to create an easy-to-use application that
excites and motivates users to study.

#### Key features
- Supports multiple languages
- Personal account creation
- Easy flashcard creation
- Library to view created flashcards
- Flashcard deletion
- Quiz creation to test knowledge

#### Definition of success
- Users can create an account
- Users can create and use flashcards
- Users can create quizzes to test their knowledge
- Users can view their own flashcards
- Users can delete their own flashcards


## Project Plan & Sprint Structure
The project is developed during autumn semester 2026.
The chosen development methodology was agile and scrum, with 12 weeks to complete the project.
The time was divided into eight sprints with each sprint spanning two weeks.

For each sprint a project plan
was created, and a user story backlog was created in Trello. The sprint backlog was then prioritized and divided into tasks.
After each sprint, a sprint review was held and documented to reflect on the sprint and to plan for the next sprint.

The following chapters hold summaries of the sprints along with links to all mentioned documentation.

### Sprint 1
##### Overview
During the first sprint, we planned the project
by creating a project plan and vision. We also created user stories to
describe the features of the application while also creating a user
story backlog in Trello. We also needed to think about the risks and scope of the
project.

##### Project plan summary
Flashes app is intended to help students and teachers
 aid studies through interactive flashcards and quizzes.
##### Vision
The vision of the project is to create an easy-to-use application that
excites and motivates users to study.
The actual project vision can be found in the Reports folder or by clicking [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Documents/Reports/Flashers_vision-1.pdf).

##### Risk and Scope definition
The main risk is that the team will not be able to deliver the project on time, or
that the scope defined will be too large.

In the application, the user will be able to create a personal account. While logged in the user will be able to create, modify and categorize flashcards and create quizzes of the flashcards.


  [Sprint 1 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_1)
  ### Sprint 2
##### Overview
In the second sprint, we focused primarily on finalising the initial design of the application
and preparing the app itself for continuous integrated testing. On the design side, we created an SQL database code
and implemented the design of the UI. On the testing side, we integrated JaCoCo and Unit Testing.
##### Original design
In the original design, a quiz table was also implemented with the intention being for the user to be able to save and share the quizzes they created.
We scrapped this functionality later, and so we removed the table from the final design.
The inclusion of a language table was also a later addition, as internationalisation was not in the original outline of the project's scope.

[Finalised database design](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Documents/Diagrams/database_diagram.png)

The UI has remained functionally the same throughout, with little variation in overall design.

##### Continuous Testing
JUnit was used to handle unit testing and JaCoCo was used to handle code coverage.
JaCoCo implementation was minimal until later integration of Jenkins,
which allowed for continuous code coverage and unit test monitoring.

[Sprint 2 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_2)
  
  ### Sprint 3
  ##### Overview
During the third sprint, we focused on implementing functionality for user registration and login and flashcard creation. We also integrated Jenkins to automate the build and testing process.

#####	UI Framework and Design Approach
The user interface was implemented using JavaFX. The design is a retro-inspired visual style. The UI was designed to be simple and easy to navigate.

#####	Screens Implemented
The following screens were implemented during Sprint 3:
-	User registration page
-	User login page
-	User welcome page
-	Flashcard creation page
  
#####	Code Coverage Goals and Tools
The goal was to achieve at least 80% code coverage. Code coverage was measured using JaCoCo.

#####	Jenkins Pipeline
Jenkins was integrated to automate the application's build, testing, and deployment-related processes. The pipeline consists of the following stages:
1.	Git Repository: Clones the project repository from GitHub.
2.	Maven Build: Installs the required dependencies and builds the application.
3.	JUnit Tests: Runs automated tests to verify the functionality of the application.
4.	JaCoCo: Measures code coverage and generates a coverage report.
5.	Docker Image: Builds a Docker image of the application.
6.	Docker Hub: Pushes the Docker image to Docker Hub.
   
SonarQube analysis was added to the Jenkins pipeline later in Sprint 7 to provide additional code quality analysis.

  [Sprint 3 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_3)
  
  ### Sprint 4
##### Overview
During the fourth sprint, we focused on getting the
application to Docker. Docker is a containerization platform that allows us to package our application and its dependencies into a lightweight,
self-sufficient container that can run on any machine.

The main purpose of Docker is to make it easier to deploy and run applications,
especially applications that require complex dependencies or are not easily
installed on a user's machine. Using Docker, the application can be tested while eliminating the
'it works on my machine' problem.

During sprint 4, the application was packaged into a Docker image and pushed to Docker Hub.
From there, the image could be run on Xming.

See our Docker file [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Dockerfile)

  [Sprint 4 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_4)
  ### Sprint 5
##### Overview
Sprint 5 was primarily focused on internationalization of the app,
by localizing the text of the app into Finnish, Japanese and Korean and implementing a language selection.

##### Localisation
Translating the in-app text proved basic, as most table editing software nowadays comes with an in-built translation service. The overall process took less than half an hour.
Later UI additions would be manually translated.

[Initial localisation table](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Documents/Diagrams/Localization_tables_g4.pdf)

##### Language Selection
Implementing the language selection itself proved also to be quite simple, as we decided to only allow changing language before logging in, to minimise possible edge-cases and bugs.
This proved to be wise, since fixing the resulting bugs in JavaFX proved to be the most laborious part of the implementation as a whole.

[Sprint 5 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_5)

  ### Sprint 6
  ##### Overview
During the sixth sprint we focused on database localization, architecture design documentation, stastistical code review, code clean-up and refactoring and acceptance test planning. We also implemented flashcard categories.

##### Language- or region-specific data handling
We added a new database table called ‘languages’ for database localization. The translated_lang field is used to display the full language names when the user selects the application language during login.

##### Migration or schema changes
We added new table to the database schema. It contains the following columns:
-	lang: the language code (e.g., ‘en’)
-	translated_lang: full language name translated in the corresponding language (e.g., ‘English’)
-	db_message: a message intended to be displayed when user submits a flashcard (e.g., ‘Flashcard saved.’) 

##### Validation approach
The database localization functionality was validated using JUnit tests. The tests were used to verify that language information was retrieved correctly.

Architectural design documents can be found [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Diagrams).

Statistical code review can be found [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Documents/Reports/statiscticalcodereview.pdf).

Acceptance test plan can be found [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/blob/main/Documents/Reports/Acceptance_test_planning_G4.pdf).

  [Sprint 6 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_6)

  ### Sprint 7
##### Overview
During the seventh sprint, we focused on quality assurance
and testing. We installed SonarQube and added it to the pipeline and
fixed the code quality issues. Functional and non-functional tests were conducted.

##### SonarQube and code quality
SonarQube was used to analyze the code quality of the application. 
We cleaned the code according to SonarQube recommendations and
fixed the code quality issues. The goal was to make the code more readable and maintainable,
while keeping up with quality standards.

##### Functional and non-functional tests
We conducted functional and non-functional tests to ensure that the application
works as expected and heuristic evaluation to ensure that the application is usable.
We also conducted user acceptance tests to ensure that the application meets the user's expectations.
The tests all passed, though there were some small issues that were found and fixed.

The User acceptance test results can be found in the Reports folder or by clicking [here.](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Reports)

The Heuristic evaluation results can be found in the Reports folder or by clicking [here](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Reports/Heuristics).

  [Sprint 7 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_7)
  ### Sprint 8
##### Overview
Sprint 8 consisted of finalising the Git. This included some code cleanup, but mostly consisted of updating the readme and including all relevant diagrams.
  
  [Sprint 8 documents](https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26/tree/main/Documents/Sprint_8)

## Set-Up
### Requirements
##### Install:
- Java JDK 25
- Maven
- MariaDB

##### For Docker setup:
- Docker Desktop
- Xming

### Getting the application
- Clone repository
  - git clone <https://github.com/JanetteJK/Ohjelmistotuotantoprojekti_S26.git> 
- Set up database using the sql script that can be found in Documents
- Build and run the project
  - mvn clean install
- Launch the application from the Main class

### Structure
- entity: Classes for handling the data from tables User, Card and Language
- dao & datasource: Classes for retrieving that data from the database
- controller: Classes that handle the operations of different views

## Authors

Team members:
- Janette Kotanen – Scrum Master, UI/UX Designer, Front-end Developer, Back-end Developer, Localization, Graphic Designer
- Aatu Laakso – Scrum Master, Back-end Developer, Localization, Code Cleanup
- Sonja Meskus – Scrum Master, Back-end Developer, Database Developer, Tester, Pipeline Developer

Course project:
- S26 - Ohjelmistotuotantoprojekti 1&2
