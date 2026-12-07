clean:
	find . -name "*.class" -delete

Project03_01.class: *.java
	make clean
	javac Project03_01.java

run: Project03_01.class
	java Project03_01

.PHONY: clean run