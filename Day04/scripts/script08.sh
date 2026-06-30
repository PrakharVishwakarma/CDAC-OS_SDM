#!/bin/bash

#-----------------------------
#	strings	
#------------------------------

str=sunbeam

echo "string = $str"

str1=sunbeam 
str2=infotech

str=$str1" "$str2
echo "str1 = $str1, str2 = $str2"
echo "str = $str"

echo "str:7 = ${str:7}"			# remianing string from 7 index
echo "str:7:4 = ${str:7:4}"		# 4 characters from 7 index



























