#!/bin/bash

#-----------------------------
#	loop control structure - while and until	
#------------------------------

#	initialization
#	while [ condition ]		# while condition is true execute body
#	do							# condition is false then break the loop
#		body
#		modification
#	done

#	initialization
#	until [ condition ]		# until condition is true execute body
#	do							# condition is true then break the loop
#		body
#		modification
#	done


num=10

echo "Table of $num : "

i=1
# while [ $i -lt 11 ]
until [ $i -eq 11 ]
do
	echo `expr $num \* $i`
	i=`expr $i + 1`

	# Using bc 
	# echo "$num * $i" | bc
	# i=$(echo "$i + 1" | bc)
done
























