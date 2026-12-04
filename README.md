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


### Design and Development Methodology

The main program uses the MVC model, with multiple controller classes to handle the individual pages of the program.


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
The product vision can be found in the Reports folder or by clicking [here]().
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
- development methology eg agile scrum
- Sprint lenght
- Overview of all sprints
  ### Sprint 1
  [Sprint 1 documents]()
  ### Sprint 2
  [Sprint 2 documents]()
  ### Sprint 3
  [Sprint 3 documents]()
  ### Sprint 4
  [Sprint 4 documents]()
  ### Sprint 5
  [Sprint 5 documents]()
  ### Sprint 6
  [Sprint 6 documents]()
  ### Sprint 7
  [Sprint 7 documents]()
  ### Sprint 8
  [Sprint 8 documents]()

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
- Janette Kotanen
- Aatu Laakso
- Sonja Meskus

Course project:
- S26 - Ohjelmistotuotantoprojekti 1&2
