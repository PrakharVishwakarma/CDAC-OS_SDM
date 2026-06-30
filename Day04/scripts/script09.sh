#!/bin/bash

#-----------------------------
#	string conditionals
#------------------------------

#	-z $str			:	true if str is empty
#	-n $str			:	true if str is not empty
#	$str1 = $str2	:	true if str1 and str2 are equal
#	$str1 != $str2	:	true if str1 and str2 are not equal

echo -n "Enter string : "
read str

if [ -z $str ]
then
	echo "str is empty"
else
	r_str=`echo $str | rev`
	echo "str = $str, r_str = $r_str"

	if [ $str = $r_str ]
	then
		echo "str is palindrome"
	else
		echo "str is not palindrome"
	fi
fi

# -z means : true if str is empty
# rev : command to reverse a string


























