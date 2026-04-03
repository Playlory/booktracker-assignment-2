# Booktracker - PI 6 Assignment 2

## Short description
This is a simple command line Java application for the Booktracker case.  
The program uses Java, JDBC and SQLite. The database was created from the provided dataset.  
The goal was to keep the solution simple, clear and easy to explain.

The assignment asks for 9 functionalities, and they are all included in the menu.

## Project structure
- `src/Main.java` -> menu and user input
- `src/DatabaseManager.java` -> database connection
- `src/BooktrackerService.java` -> SQL queries and database actions
- `booktracker.db` -> SQLite database with dataset
- `schema.sql` -> SQL to create the tables
- `explanation_for_student.md` -> short explanation in simple language

## Database design
There are 2 tables:

### User
- `userID` (Primary Key)
- `age`
- `gender`
- `Name`

### ReadingHabit
- `habitID` (Primary Key)
- `userID` (Foreign Key to User)
- `pagesRead`
- `book`
- `submissionMoment`

Relationship:
- One user can have multiple reading habits.

## Important note about the Name column
The original dataset only had:
- `userID`
- `age`
- `gender`

The assignment also requires adding a column called `Name` to the `User` table with TEXT data.  
That was done with `ALTER TABLE`, and the existing users were given simple placeholder names like:
- User 1
- User 2
- User 3

This keeps the database complete and easy to understand.

## Functionalities in the program
1. Add a user  
2. Show all reading habit data for one user  
3. Change the title of a book  
4. Delete a row from `ReadingHabit`  
5. Show the mean age of users  
6. Show the total number of users that read pages from a specific book  
7. Show the total number of pages read by all users  
8. Show the total number of users that read more than one book  
9. Add/check the `Name` column in the `User` table  

## SQL used for the calculations
The assignment says calculations should be done in SQL, not in Java.  
That is why the program uses SQL queries such as:
- `AVG(age)`
- `COUNT(DISTINCT userID)`
- `SUM(pagesRead)`
- `GROUP BY ... HAVING COUNT(DISTINCT book) > 1`

## How to run
### What you need
- Java installed
- SQLite JDBC driver jar file

Example file name:
- `sqlite-jdbc-x.x.x.x.jar`

Place the JDBC jar in the same folder as the Java files or project folder.

### Compile
Open a terminal in the project folder and run:

```bash
javac -cp ".;sqlite-jdbc-x.x.x.x.jar" src/*.java
```

On Mac/Linux use:

```bash
javac -cp ".:sqlite-jdbc-x.x.x.x.jar" src/*.java
```

### Run
On Windows:

```bash
java -cp ".;src;sqlite-jdbc-x.x.x.x.jar" Main
```

On Mac/Linux:

```bash
java -cp ".:src:sqlite-jdbc-x.x.x.x.jar" Main
```

## Example use
- Choose option `5` to show the mean age.
- Choose option `7` to show the total pages read.
- Choose option `2` and enter a user ID to show the reading habit data for that user.

## Why this solution is simple
This solution is intentionally basic:
- only 3 Java classes
- no GUI
- no unnecessary extra features
- clear SQL queries
- easy menu structure

This makes it easier to explain the code to a teacher.

## Deliverables from the assignment
The assignment asks for:
- a Github repository with Java source code, SQLite database and README
- a zip of the repository.

A ready-to-upload project folder and zip have been prepared here.


## Important note for Visual Studio Code
This project uses the SQLite JDBC driver. If you run the Java file directly, you may get the error:

`No suitable driver found for jdbc:sqlite:booktracker.db`

To avoid that, run the project as a **Maven project**:

1. Open the terminal in the project folder
2. Run: `mvn compile`
3. Run: `mvn exec:java`

The first time Maven runs, it downloads the SQLite JDBC dependency automatically.
