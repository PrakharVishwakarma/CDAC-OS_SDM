#!/bin/bash

#-----------------------------
#	find area of reactangle	
#------------------------------

# command substitution
#	result of a command is substituted at the place of command
#	method 1 :	`command`
#	method 2 :	$(command)

echo -n "Enter length and breadth of a reactangle : "
read le br

area=$(expr $le \* $br)
areaUsingEcho=$(echo "$le * $br" | bc)

echo "Area of a reactangle : $area"
echo "Area of a reactangle (using bc) : $areaUsingEcho"



























