# Exemple de Makefile pour compiler le squelette de code distribué
# Vous pouvez compléter ce Makefile, mais étant donnée la taille du projet, 
# il est FORTEMENT recommandé d'utiliser un IDE!

# Organisation:
#  1) Les sources (*.java) se trouvent dans le répertoire src
#     Les classes d'un package toto sont dans src/toto
#     Les classes du package par defaut sont dans src
#
#  2) Les bytecodes (*.class) sont générés dans le répertoire bin
#     La hiérarchie des sources (par package) est conservée.
#
#  3) Une librairie gui.jar est distribuée pour l'interface graphique. 
#     Elle se trouve dans le sous-répertoire lib.
#
# Compilation:
#  Options de javac:
#   -d : répertoire dans lequel sont générés les .class compilés
#   -sourcepath : répertoire dans lequel sont cherchés les .java
#   -classpath : répertoire dans lequel sont cherchées les classes compilées (.class et .jar)

SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib
GUI_JAR = $(LIB_DIR)/gui.jar


all: runTestInvader

compileTestInvader:
	javac -d $(BIN_DIR) -classpath $(GUI_JAR) $(SRC_DIR)/TestInvader.java

runTestInvader: compileTestInvader
	java -classpath $(BIN_DIR):$(GUI_JAR) TestInvader

#Conway

compileConway:
	javac -d bin -classpath lib/gui.jar $(find src -name "*.java")
runConway: compileConway
	java -classpath "bin:lib/gui.jar" simulateur.TestConwaySimulator

#Immigration

compileImmigration:
	javac -d $(BIN_DIR) -classpath $(GUI_JAR) $(SRC_DIR)/Immigration/*.java

runImmigration: compileImmigration
	java -classpath $(BIN_DIR):$(GUI_JAR) Immigration.TestImmigrationSimulator


clean:
	rm -rf $(BIN_DIR)/*
