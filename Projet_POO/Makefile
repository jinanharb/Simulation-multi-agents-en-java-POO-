
# Projet POO - Makefile
# Compilation et exécution des simulateurs + tests

SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib


GUI_JAR      = $(LIB_DIR)/gui.jar
JUNIT_JAR    = $(LIB_DIR)/junit-4.13.2.jar
HAMCREST_JAR = $(LIB_DIR)/hamcrest-core-1.3.jar


JAVAC = javac
JAVA  = java

CP = $(BIN_DIR):$(GUI_JAR):$(JUNIT_JAR):$(HAMCREST_JAR)


SOURCES = $(shell find $(SRC_DIR) -name "*.java")


all: compile

# Compilation


compile:
	mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) -cp "$(GUI_JAR):$(JUNIT_JAR):$(HAMCREST_JAR)" $(SOURCES)

runInvader: compile
	$(JAVA) -cp $(CP) simulateur.TestInvader

# Automate Conway
runConway: compile
	$(JAVA) -cp $(CP) simulateur.TestConwaySimulator

# Automate Immigration
runImmigration: compile
	$(JAVA) -cp $(CP) simulateur.TestImmigrationSimulator

# Modèle de Schelling
runSchelling: compile
	$(JAVA) -cp $(CP) simulateur.TestSchelling

# Modèle de Boids
runBoids: compile
	exec $(JAVA) -cp $(CP) Boids.TestBoidsSimulator

# Modèle de Balls
runBoids: compile
	exec $(JAVA) -cp $(CP) Balls.TestBallsSimulator


# Tests 

runConwayTest: compile
	$(JAVA) -cp $(CP) automates.TestConway

runImmigrationTest: compile
	$(JAVA) -cp $(CP) org.junit.runner.JUnitCore automates.TestImmigration

clean:
	rm -rf $(BIN_DIR)
