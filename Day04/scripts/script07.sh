#!/bin/bash

#-----------------------------
#	decision control structure (if else)
#------------------------------

#	if [ condition ]
#	then
#		...
#	fi

#	if [ condition ]
#	then
#		...
#	else
#		...
#	fi

#	if [ condition ]
#	then
#		...
#	elif [ condition ]
#	then
#		...
#	else
#		...
#	fi

# Relational operators
#	-gt, -lt, -ge, -le, -eq, -ne

# Logical operators
#	-a, -o, !

echo -n "Enter two numbers : "
read num1 num2

max=0

if [ $num1 -eq $num2 ]
then
	echo "num1 and num2 are equal"
	max=$num1
elif [ $num1 -gt $num2 ]
then
	max=$num1
	echo "num1 is greater"
else
	max=$num2
	echo "num2 is greater"
fi

echo "Maximum value = $max"

























