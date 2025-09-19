package com.videostore;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class FileReaderTester extends TestCase {
	public FileReaderTester(String name) {
		super(name);
	}
	private FileReader input;
	protected void setUp() {
		try {
			this.input = new FileReader("/Users/christofh/dev-courses/videostore/videostore/src/test/java/com/videostore/data.txt");
		} catch (FileNotFoundException e) {
			throw new RuntimeException("unable to open file");
		}
	}
	
	protected void tearDown() {
		try {
			this.input.close();
		} catch (IOException e) {
			throw new RuntimeException("unable to close file");
		}
	}
	
	public void testRead() throws IOException {
		char ch='&';
		for (int i=0; i<4; i++) {
			ch = (char)this.input.read();
		}
		assertEquals('d', ch);
	}
	public static Test suite() {
		TestSuite suite = new TestSuite();
		suite.addTest(new FileReaderTester("testRead"));
		return suite;
	}

}
