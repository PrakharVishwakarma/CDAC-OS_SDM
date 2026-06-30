#!/bin/bash

#-----------------------------
#	file conditionals	
#------------------------------

#	-e $path	:	true if path exists
#	-f $file	:	true if file is a regular file
#	-d $file	:	true if file is a directory
#	...
#	-r $file	: 	ture if file has read permissions
#	-w $file	: 	ture if file has write permissions
#	-x $file	: 	ture if file has execute permissions

echo -n "Enter path : "
read path

if [ -e $path ]
then
	echo "path exist"
	if [ -f $path ]
	then
		echo "it is a regular file"
	elif [ -d $path ]
	then
		echo "it is a directory"
	else
		echo "it is something else"
	fi
else
	echo "path doesn't exist"
fi

























