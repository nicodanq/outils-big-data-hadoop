# Makefile pour compiler et lancer les projets Hadoop

run:    projet.jar
	hadoop jar $<

SOURCES=$(shell find src -name *.java)

projet.jar:     $(shell fgrep -l 'void main' $(SOURCES)) $(SOURCES)
	@mkdir -p bin
	javac -cp $(subst $(eval) ,:,$(wildcard ~/MIN1/TP_Hadoop/tools/*.jar)) $^ -d bin
	jar cfe $@ $(subst /,.,$(basename $(<:src/%=%))) -C bin $(dir $(<:src/%=%))

clean:
	rm -fr projet.jar bin

