# Ce Makefile compile tout le projet, en tenant compte des packages
# et permet d'exécuter facilement chaque simulateur et chaque test.

SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib

GUI_JAR = $(LIB_DIR)/gui.jar

JAVAC = javac
JAVA = java

CP = $(BIN_DIR):$(GUI_JAR)

all: compile

compile:
	$(JAVAC) -d $(BIN_DIR) -cp $(GUI_JAR) $(SRC_DIR)/**/*.java

# Exécution des simulateurs

runInvader: compile
	$(JAVA) -cp $(CP) simulateur.TestInvader

runImmigration: compile
	$(JAVA) -cp $(CP) simulateur.TestImmigrationSimulator

runSchelling: compile
	$(JAVA) -cp $(CP) simulateur.TestSchellingSimulator

# Exécution des tests internes (dans automates/…)

runSchellingTest: compile
	$(JAVA) -cp $(CP) automates.schelling.TestSchelling

runImmigrationTest: compile
	$(JAVA) -cp $(CP) automates.immigration.TestImmigration

clean:
	rm -rf $(BIN_DIR)/*
