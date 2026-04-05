
------------------------------------------------{Descripton}---------------------------------------------------------
Keyboard soldier is a project created for CS2212, and serves as a typing game to help those who lack proficency with
computers to level up their typing abilities. Destroy hordes of zombies by typing the correct words on your keyboard,
before they reach you and eat your brains!

------------------------------------------------{Requirements}------------------------------------------------------
In order to run this program, the following must be installed:
- Java (Version 23 or newer)
- Apache Maven (Version 3.9 or newer)
- Internet Connection (to download dependencies on the first build)

Dependencies (Handled Automatically by Maven)
- Gson (v2.10.1)
- Junit 5 (v5.11.3, for testing only)

------------------------------------------------{Compiling}---------------------------------------------------------
To compile the project into a runnable JAR file, navigate to the root directory and run: 
mvn clean package

------------------------------------------------{Running}-----------------------------------------------------------
After compiling the project, navigate to the root directory and run the program with:
java -jar target/keyboard-soldier-1.0-SNAPSHOT.jar

------------------------------------------------{How to use}--------------------------------------------------------
1. Open the application and Login/Create account
2. Click Play
3. Select the first level
4. Type the words of the zombies correctly before they fall!

------------------------------------------------{Accounts}----------------------------------------------------------
Keyboard soldier requires that you create and log into an account before starting the game. The account file is
stored in /src/main/resources/data/players.json. Accounts can be created by clicking the add account button in the main 
menu. 

------------------------------------------------{Parental controls}-------------------------------------------------
If you are a parent or teacher who wants to manage the accounts of others, you can access the parental controls from
the main menu. 

