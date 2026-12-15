/*
 * Copyright (c) 2014 Qualcomm Atheros, Inc.
 *
 * Permission to use, copy, modify, and/or distribute this software for any
 * purpose with or without fee is hereby granted, provided that the above
 * copyright notice and this permission notice appear in all copies.
 *
 * THE SOFTWARE IS PROVIDED "AS IS" AND THE AUTHOR DISCLAIMS ALL WARRANTIES
 * WITH REGARD TO THIS SOFTWARE INCLUDING ALL IMPLIED WARRANTIES OF
 * MERCHANTABILITY AND FITNESS. IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR
 * ANY SPECIAL, DIRECT, INDIRECT, OR CONSEQUENTIAL DAMAGES OR ANY DAMAGES
 * WHATSOEVER RESULTING FROM LOSS OF USE, DATA OR PROFITS, WHETHER IN AN
 * ACTION OF CONTRACT, NEGLIGENCE OR OTHER TORTIOUS ACTION, ARISING OUT OF
 * OR IN CONNECTION WITH THE USE OR PERFORMANCE OF THIS SOFTWARE.
 */


/* Utility to Write/to or read from an I2C device.
 * Supports burst mode operation. Required only for master
 * since the master only initiates an I2C transaction */

#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <fcntl.h>
#include <signal.h>
#include <errno.h>
#include <sys/ioctl.h>
#include <string.h>
#include <linux/i2c.h>
#include <linux/i2c-dev.h>

/* I2C File descriptor */
int fd,fd1;

#define MAX_DATA 4096

/* i2c_write_single: Write a single byte of data in to the addr offset specified
 *  Args:
 *      slave     : Address of the slave to which write is to be performed
 *      addr      : Offset address at which data is to be written
 *      addr_size : Number of bytes of offset
 *      data      : Data to be written to the specified offset
 *  Returns:
 *      0 on Success, -ve on failure */
int i2c_write_single(unsigned short slave, unsigned short addr, unsigned long addr_size, char data)
{
	struct i2c_msg temp[2];
	int ret;
    unsigned char buff[3];
	  struct i2c_ioctl_rdwr_data {

            struct i2c_msg *msgs;  /* ptr to array of simple messages */
            int nmsgs;             /* number of messages to exchange */
    } msgst;


	buff[0] = (addr & 0xFF00) >> 8;
	buff[1] = (addr & 0xFF);
	buff[2] = data;


	temp[0].addr = slave;
	temp[0].flags = 0;
	temp[0].len = 3;
	temp[0].buf = buff;

//	temp[1].addr = slave;
///	temp[1].flags = I2C_M_NOSTART;
//	temp[1].len = 1;
  //  temp[1].buf = &data;

	  msgst.msgs = temp;
    msgst.nmsgs = 1;

	//printf("Write single \n");
    if ((ret = ioctl(fd, I2C_RDWR, &msgst)) < 0) {

        //    fprintf(stderr,
      //                "Error: Write error");

    }
	return ret;
}

/* i2c_write_burst: Write burst data at the specified addr offset. The address
 *                  increment happens at the slave end
 *  Args:
 *      slave     : Address of the slave to which write is to be performed
 *      addr      : Offset address at which data is to be written
 *      addr_size : Number of bytes of offset
 *      *data     : Pointer to burst data
 *      len       : Number of bytes of data
 *  Returns:
 *      0 on Success, -ve on failure */
int i2c_write_burst (unsigned short slave, unsigned short addr, unsigned long addr_size, unsigned char *data, int index, unsigned long len)
{
	struct i2c_msg temp[2];
	int ret;
	unsigned char wr_data[MAX_DATA];
	unsigned char buffer[MAX_DATA + 2];
	unsigned char *buf_start;
	int i;
	unsigned char buff[2];
	struct i2c_ioctl_rdwr_data {

            struct i2c_msg *msgs;  /* ptr to array of simple messages */
            int nmsgs;             /* number of messages to exchange */
    } msgst;



    temp[0].addr = slave;
    temp[0].flags = 0;
    temp[0].len = (len + 2);
    buff[0] = (addr & 0xFF00) >> 8;
    buff[1] = (addr & 0xFF);
   // temp[0].buf= buff;

	for (i = 0; i < len; i++,index++)
		wr_data[i] = ((*(data + index)) & 0xff);

	for (i = 0; i < 2; i++)
			buffer[i] = buff[i];

	for (i = 2; i < (len + 2); i++)
		buffer[i] = wr_data[i - 2];

	#if 0
    temp[1].addr = slave;
    temp[1].flags = I2C_M_NOSTART;
    temp[1].len = len;
	#endif
    temp[0].buf= buffer;

    msgst.msgs = temp;
    msgst.nmsgs = 1;

	printf("Len = %d \n", len);
	buf_start = buffer;
	//printf("Wr burst \n");
	for (i = 0; i < (len+2); i++) {
		//printf("data = %d \n", *buf_start);
		buf_start++;
	}

	if ((ret = ioctl(fd, I2C_RDWR, &msgst)) < 0) {

        //    fprintf(stderr,
      //                "Error: Write error");

    }

	return ret;
}

/* i2c_read_single: Read a single byte of data from the addr offset specified
 *  Args:
 *      slave     : Address of the slave from which read is to be performed
 *      addr      : Offset address from which data is to be read
 *      addr_size : Number of bytes of offset
 *      data      : Data to be read from the specified offset
 *  Returns:
 *      data on Success, -ve on failure */
char i2c_read_single(unsigned short slave, unsigned short addr, unsigned long addr_size)
{
	struct i2c_msg temp[2];
    int ret;
    char buf[2];
	static char data;
	unsigned char buff[2];

	buff[0] = (addr & 0xFF00) >> 8;
	buff[1] = (addr & 0xFF);



    struct i2c_ioctl_rdwr_data {

            struct i2c_msg *msgs;  /* ptr to array of simple messages */
            int nmsgs;             /* number of messages to exchange */
    } msgst;

    temp[0].addr = slave;
    temp[0].flags = 0;
    temp[0].len = 2;
    temp[0].buf  = buff;

	temp[1].addr = slave;
    temp[1].flags = I2C_M_RD;
    temp[1].len = 1;
    temp[1].len = 1;
    temp[1].buf = &data;

	msgst.msgs = temp;
    msgst.nmsgs = 2;

	//printf("Rd single \n");
    if ((ret = ioctl(fd, I2C_RDWR, &msgst)) < 0) {

    //        fprintf(stderr,
  //                    "Error: Read error");
    }

	return data;
}

/* i2c_read_burst: Read burst data from the specified addr offset. The address
 *                  increment happens at the slave end
 *  Args:
 *      slave     : Address of the slave from which read is to be performed
 *      addr      : Offset address from which data is to be read
 *      addr_size : Number of bytes of offset
 *      *data     : Pointer to burst data
 *      len       : Number of bytes of data
 *  Returns:
 *      0 on Success, -ve on failure */
int i2c_read_burst (unsigned short slave, unsigned short addr, unsigned long addr_size, unsigned char *data, unsigned long len)
{
	struct i2c_msg temp[2];
	unsigned char buff[2];
	int ret;
	int i;
	 struct i2c_ioctl_rdwr_data {

            struct i2c_msg *msgs;  /* ptr to array of simple messages */
            int nmsgs;             /* number of messages to exchange */
    } msgst;

	buff[0] = (addr & 0xFF00) >> 8;
	buff[1] = (addr & 0xFF);

    temp[0].addr = slave;
    temp[0].flags = 0;
    temp[0].len = 2;
    temp[0].buf = buff;

    temp[1].addr = slave;
    temp[1].flags = I2C_M_RD;
    temp[1].len = len;
    temp[1].buf = data;

    msgst.msgs = temp;
    msgst.nmsgs = 2;

//	printf("Rd burst \n");
    if ((ret = ioctl(fd1, I2C_RDWR, &msgst)) < 0) {

       //     fprintf(stderr,
         //             "Error: Read error");
    }//printf("\n------------------IOCTL CALL CHECK----------------%d\n",ret);
	return ret;
}

int main(int argc, const char *argv[])
{
	FILE *fp, *fp1;
	int val = 0, cnt, j, index;
	unsigned int wr_data = 0;
	unsigned char rd_data;
	unsigned char wr_array[MAX_DATA];
	unsigned char rd_array[MAX_DATA];
	int option = 0;
	unsigned short slave_addr;
	int rw, clk_mode, rw_mode;
	int ret = 0;
	unsigned short addr_offset;
	unsigned long offset_size, count, count_1, w_count;
	int i;
	char buf[MAX_DATA],buf1[MAX_DATA];
	if (argc < 2) {
	//	printf("USAGE : %s <slave_addr> \n", argv[0]);
		ret = -EINVAL;
		return ret;
	}

	/* The slave address is the first argument passed
     * in the command line */
	slave_addr = strtol(argv[1], NULL, 16);
	/* Slave could be 7bit or 10bit. Hence max possible
     * address is 0x3FF */
	if (slave_addr <= 0 || slave_addr > 0x3FF) {
		ret = -EINVAL;
		return ret;
	}
	/* Open I2C device node and return a descriptor
     * to the I2C device */
	fd = open("/dev/i2c-0", O_RDWR);
	if (fd == -1)
	{
	//	printf("Device open failed \n");
		ret = -ENODEV;
		return ret;
	}

	  /* The I2C address */
    if (ioctl(fd,I2C_SLAVE, slave_addr) < 0) {
          /* ERROR HANDLING; you can check errno to see what went wrong */
        //fprintf(stderr,
        //              "Error: Cannot communicate with slave");

        close(fd);
        return 0;
    }

	/* Get the required inputs from user. A typical
     * transaction requires the following inputs.
     * Slave address: Entered through command line,
	 * offset size : number of bytes required to frame the
                     address offset ex: 2 for 16 bit
     * addr offset : The address offset to which write/read is
                     to be performed.
     * data size   : The number of data for read/write. 1 for a
				     single transaction and more than 1 for a burst
                     transaction
     * data        : Data to be written/read from the given addr
                     offset */

	/* Number of bytes of addr offset */
	offset_size = 2;
	addr_offset=0;

			count = strtol(argv[3], NULL, 10);
			printf("\n===count ==== %d\n",count);
			fp = fopen(argv[2], "r");
                        if (fp == NULL){
      //                  	printf("File open failed \n");
                                //ret = -ENODEV;
                                //return ret;
                        }
		fread(buf,count, 1, fp);
                        for (i = 0; i < count; i++) {
                                wr_array[i]=buf[i];
                        }

	#if 0
			w_count=count/32;
			if(count%32!=0){
				w_count++;
			}
			index=0;
	#endif
			index = 0;
			w_count = count;
// 			while(w_count--){
#if 0
				if(count>32)
					ret=i2c_write_burst(slave_addr, addr_offset, offset_size, wr_array, index, 32);
				else
#endif
					ret=i2c_write_burst(slave_addr, addr_offset, offset_size, wr_array, index, count);
				if (ret < 0) {
  //      			        printf("Burst Write error: Error code %d \n", ret);
					for(j=1;j<=5;j++){
//						printf("\n---RETRYING FOR ADDRESS------%x------ FOR THE %d TIME\n",addr_offset,j);

#if 0
						if(count>32)
							ret=i2c_write_burst(slave_addr, addr_offset, offset_size, wr_array, index, 32);
						else
#endif
							ret=i2c_write_burst(slave_addr, addr_offset, offset_size, wr_array, index, count);
						if(ret>=0){
//							printf("\n------------------Write success------------------\n");
							break;
						}
					}
				}
#if 0
				addr_offset+=32;
				index+=32;
				count-=32;
			}
#endif
//	if(ret < 0)
//		printf(" ***** I2C Failure ***** \n");
//	else
//		printf(" ***** I2C Success ***** \n");

	return 0;
}





