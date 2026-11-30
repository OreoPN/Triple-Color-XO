# Triple Color XO

Triple Color XO is a two-player desktop game built with Java Swing. Players take turns placing their symbols on a 3×3 board and win by getting three in a row, column, or diagonal.

## How to play

Choose a color before placing your symbol. Each player starts with two red, three yellow, and three green pieces. You can place any available color on an empty square. Red can replace an opponent’s yellow or green piece, and yellow can replace an opponent’s green piece. Green can only be placed on an empty square.

Use **setting** in the main menu to choose player names, symbols, and who goes first.

## Build and run

Use JDK 22 or newer with Apache Ant. Run these commands from the repository root.

```sh
ant -f Project/build.xml clean jar
java -jar Project/dist/Project.jar
```

In Apache NetBeans, open the `Project` folder as an existing project, then choose **Run Project**.
