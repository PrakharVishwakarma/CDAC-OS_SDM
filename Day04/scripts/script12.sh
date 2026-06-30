#!/bin/bash

#-----------------------------
#	for loop	
#------------------------------

#	for (( init ; cond ; mod ))
#	do
#		body
#	done

#	for var in collection
#	do
#		body
#	done

num=10

echo "Table of $num : "
# for (( i = 1 ; i < 11 ; i++ ))
# for i in 1 2 3 4 5 6 7 8 9 10
for i in `seq 10`
do
	# echo $(expr $num \* $i)

	# Using bc
	echo "$num * $i" | bc
done


# seq 10 means : 1 2 3 4 5 6 7 8 9 10





































