#!/bin/bash

#-----------------------------
#	count file in current directory	
#------------------------------

count=0

for entry in `ls`
do
	if [ -f $entry ]
	then
		# count=`expr $count + 1`

		# using bc
		count=$(echo "$count + 1" | bc)
	fi
done

echo "File count = $count"



























