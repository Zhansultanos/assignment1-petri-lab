# OOPassignment1

# Petri Lab — OOP Assignment 1

1) What the program does
   This is a program that simulates microbes living in petri dish. Microbes eat food and burn energy with metabolism, they die if they dont have energy and can make daughter microbes when they have more than 80. Petri dish stores those microbes and has configurable amount of microbes and works using ticks. With tick microbes lose energy/die/make new microbes and you can remove their corpses so you free space.
2) How to compile 
use these if you dont have IntelliJ (use java version17+)

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```
   
3) Screenshots
<img width="803" height="781" alt="main1" src="https://github.com/user-attachments/assets/716a72d5-af54-4bae-9088-9e598ce93e0f" />
<img width="837" height="838" alt="main2" src="https://github.com/user-attachments/assets/7642ec41-9bc5-4006-9b88-3f1decfa6399" />
<img width="856" height="520" alt="main3" src="https://github.com/user-attachments/assets/cd3bb6ad-acf2-4a2a-afe5-829201b9c865" />

<img width="630" height="473" alt="tests" src="https://github.com/user-attachments/assets/7b930680-cc96-4073-96ae-173bd49ca85e" />

4) Why is there no setter for species, energy and generation?
   Because microbe cant change a species, generation is changes only when microbe is born from another microbe with divide() and energy changes only depending on eat(), live() and divide(). Setters would make other classes put values in those and make the intended methods not work
   
   Why does tick() save "before" , even though a daguhter could not divide in its first tick anyway?
   Because the code must not depend on daughter not being able to divide. For example if we change rule to division to happen at lower energy, daughters will divide endlessly and break the game. To prevent that we add before to ensure newborn microbes dont act on tick that they were born.
   
   Bug i meet and how i fixed it:
   When i tried to set boundaries like to return false for sizes if (size < 0.5 || size > 10.0) { return false; }
   Claude(AI) during checking my code for bugs when i decided to run a quick check for my mistakes pointed this bug out that NaN will seep through this condition and set not a number as size because it will give false to both conditions therefore not returning false. So i changed it to "if (!(size>=0.5 && size<=10)) {" to ensure that every invalid size will return false.

5)AI use 
as i stated before in part 4, Claude helped me to review bugs in my code, like missing semicolons, messed up brackets and some logic errors. It also helped me create the class diagram, i explained the logic to it and it created prompt for PlantUML. Also github didnt show compilation guide properly so i asked claude to fix it.
   
