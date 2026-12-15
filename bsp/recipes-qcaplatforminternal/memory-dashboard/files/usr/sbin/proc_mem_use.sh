#!/bin/ash
# Make sure only root can run our script

#set -x
if [ "$(id -u)" != "0" ]; then
	echo "This script must be run as root" 1>&2
	exit 1
fi

sum_up()
{
	sum=0
	echo "val = $1"
	for a in `eval $1`
	do
		echo $a
		#sum=`expr $a + $sum`
	done
	return $sum
}

### Functions
#This function will count memory statistic for passed PID
get_process_mem ()
{
	PID=$1
	#we need to check if 2 files exist
	if [ -f /proc/$PID/status ];
	then
		if [ -f /proc/$PID/smaps ];
		then
			#here we count memory usage, Pss, Private and Shared = Pss-Private
			#Pss=`cat /proc/$PID/smaps | grep -e "^Pss:" | awk '{print $2}'| paste -sd+ | bc `
			#Pss=`sum_up "cat /proc/$PID/smaps | grep -e '^Pss:' | awk '{print \$2}'"`
			Pss=0
			for a in `cat /proc/$PID/smaps | grep -e '^Pss:' | awk '{print $2}'`
			do
				Pss=`expr $Pss + $a`
			done
			#Private=`cat /proc/$PID/smaps | grep -e "^Private" | awk '{print $2}'| paste -sd+ | bc `
			#Private=`sum_up "cat /proc/$PID/smaps | grep -e '^Private' | awk '{print \$2}"`
			Private=0
			for a in `cat /proc/$PID/smaps | grep -e "^Private" | awk '{print $2}'`
			do
				Private=`expr $Private + $a`
			done
			#we need to be sure that we count Pss and Private memory, to avoid errors
			if [ x"$Rss" != "x" -o x"$Private" != "x" ];
			then
				Shared=`expr ${Pss} - ${Private}`
				Name=`cat /proc/$PID/status | grep -e "^Name:" |cut -d':' -f2`
				#we keep all results in bytes
				Shared=`expr ${Shared} \* 1024`
				Private=`expr ${Private} \* 1024`
				Sum=`expr ${Shared} + ${Private}`

				echo -e "$Private + $Shared = $Sum \t $Name"
			fi
		fi
	fi
}

#this function make conversion from bytes to Kb or Mb or Gb
convert()
{
	value=$1
	power=0

	if [ $value -eq 0 ]
	then
		echo -n "0 b"
		return
	fi

	#We make conversion till value bigger than 1024, and if yes we divide by 1024
	#while [ $(echo "${value} > 1024"|bc) -eq 1 ]
	power=0
	while [ $value -ge 1024 ]
	do
		#value=$(echo "scale=2;${value}/1024" |bc)
		value=`expr $value / 1024`
		power=`expr $power + 1`
	done

	#this part get b,kb,mb or gb according to number of divisions
	case $power in
	0) reg=b;;
	1) reg=KB;;
	2) reg=MB;;
	3) reg=GB;;
	esac

	echo -n "${value} ${reg} "
}

#to ensure that temp files not exist
[[ -f /tmp/res ]] && rm -f /tmp/res
[[ -f /tmp/res2 ]] && rm -f /tmp/res2
[[ -f /tmp/res3 ]] && rm -f /tmp/res3

#if argument passed script will show statistic only for that pid, of not – we list all processes in /proc/ #and get statistic for all of them, all result we store in file /tmp/res
if [ $# -eq 0 ]
then
	pids=`ls /proc | grep -e [0-9] | grep -v [A-Za-z] `
	for i in $pids
	do
		echo PID = $i
		get_process_mem $i >> /tmp/res
	done
else
	get_process_mem $1>> /tmp/res
fi

#This will sort result by memory usage
cat /tmp/res | sort -r -k 5 > /tmp/res2

#this part will get uniq names from process list, and we will add all lines with same process list
#we will count nomber of processes with same name, so if more that 1 process where will be
# process(2) in output
for Name in `cat /tmp/res2 | awk '{print $6}' | sort | uniq`
do
	count=`cat /tmp/res2 | awk -v src=$Name '{if ($6==src) {print $6}}'|wc -l| awk '{print $1}'`
	if [ $count = "1" ];
	then
		count=""
	else
		count="(${count})"
	fi

	#VmSizeKB=`cat /tmp/res2 | awk -v src=$Name '{if ($6==src) {print $1}}' | paste -sd+ | bc`
	#VmSizeKB=`sum_up "cat /tmp/res2 | awk -v src=$Name '{if (\$6==src) {print \$1}}"`
	VmSizeKB=0
	for a in `cat /tmp/res2 | awk -v src=$Name '{if ($6==src) {print $1}}'`
	do
		VmSizeKB=`expr $VmSizeKB + $a`
	done
	#VmRssKB=`cat /tmp/res2 | awk -v src=$Name '{if ($6==src) {print $3}}' | paste -sd+ | bc`
	#VmRssKB=s`um_up "cat /tmp/res2 | awk -v src=$Name '{if (\$6==src) {print \$3}}"`
	VmRssKB=0
	for a in `cat /tmp/res2 | awk -v src=$Name '{if ($6==src) {print $3}}'`
	do
		VmRssKB=`expr $VmRssKB + $a`
	done
	#total=`cat /tmp/res2 | awk '{print $5}' | paste -sd+ | bc`
	#total=`sum_up "cat /tmp/res2 | awk '{print \$5}'"`
	total=0
	for a in `cat /tmp/res2 | awk '{print $5}'`
	do
		total=`expr $total + $a`
	done
	Sum=`expr ${VmRssKB} + ${VmSizeKB}`
	#all result stored in /tmp/res3 file
	echo -e "$VmSizeKB + $VmRssKB = $Sum \t ${Name}${count}" >>/tmp/res3
done

#this make sort once more.
cat /tmp/res3 | sort -r -k 5 | uniq > /tmp/res

#now we print result , first header
echo -e "Private \t + \t Shared \t = \t RAM used \t Program"
#after we read line by line of temp file
while read line
do
echo $line | while read a b c d e f
do
#we print all processes if Ram used if not 0
if [ $e != "0" ]; then
#here we use function that make conversion
echo -en "`convert $a` \t $b \t `convert $c` \t $d \t `convert $e` \t $f"
echo ""
fi
done
done < /tmp/res
#this part print footer, with counted Ram usage
echo "--------------------------------------------------------"
echo -e "\t\t\t\t\t\t `convert $total`"
echo "========================================================"
# we clean temporary file
[[ -f /tmp/res ]] && rm -f /tmp/res [[ -f /tmp/res2 ]] && rm -f /tmp/res2 [[ -f /tmp/res3 ]] && rm -f /tmp/res3
