#!/bin/bash

#-----------------------------
#	Array
#------------------------------

#	create array
#		method 1 : arr=(11 22 33 44 55)
#		method 2 : declare -a arr

#	${arr[*]}		:	all array element
#	${#arr[*]}		:	array length
#	${arr[$i]}		:	ith index element
#	${arr[*]:m}		:	elements from m index
#	${arr[*]:m:n}	:	n elements from m index

arr=(11 22 33 44 55)

echo "Array elements : ${arr[*]}"
echo "Array length : ${#arr[*]}"

echo "array using loop : "
i=0
while [ $i -lt 5 ]
do
	echo "arr[$i] = ${arr[$i]}"
	i=`expr $i + 1`
done


























