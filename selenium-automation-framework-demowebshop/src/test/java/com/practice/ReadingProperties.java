package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingProperties {
public static void main(String[] args) throws IOException {
	//convert property file to java format
	File file=new File("./src/test/resources/common_data/login.properties");
	//file to input stream
	FileInputStream fis=new FileInputStream(file);
	//create object of properties class
	Properties property= new Properties();
	//Load the input stream into properties object
	property.load(fis);
	//Read date using key
	String browser=property.getProperty("browser");
	String url=property.getProperty("applicationUrl");
	String mail=property.getProperty("email");
	String password=property.getProperty("password")	;
    //display
	System.out.println("browser name:"+browser);
	System.out.println("browser name:"+url);
	System.out.println("browser name:"+mail);
	System.out.println("browser name:"+password);
	
}
}
