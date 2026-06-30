#!/bin/bash

#-----------------------------
#	selection control structure - case	
#------------------------------

#	case $choice in
#	1|3|one|three)
#		...
#		;;
#	2|4)
#		...
#		;;
#	*)
#		...
#		;;
#	esac

echo -n "Enter two operands : "
read op1 op2

echo -e "1. Add\n2. Sub\n3. Mul\n4. Div"
echo -n "Enter your choice : "
read choice

case $choice in
1)
	echo "$op1 + $op2 = $(expr $op1 + $op2)"
	;;
2)
	echo "$op1 - $op2 = $(expr $op1 - $op2)"
	;;
3)
	echo "$op1 * $op2 = $(expr $op1 \* $op2)"
	;;
4)
	echo "$op1 / $op2 = $(expr $op1 / $op2)"
	;;
*)
	echo "invalid operation"
	;;
esac























