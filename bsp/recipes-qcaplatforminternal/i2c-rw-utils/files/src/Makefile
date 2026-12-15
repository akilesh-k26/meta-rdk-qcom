

i2c_rw: i2c_test_rd.o i2c_test_wr.o i2c_test_wr_same_page.o
	$(CC) -o i2c_test_rd i2c_test_rd.o
	$(CC) -o i2c_test_wr i2c_test_wr.o
	$(CC) -o i2c_test_wr_same_page i2c_test_wr_same_page.o
clean:
	rm i2c_test_rd i2c_test_wr i2c_test_wr_same_page
