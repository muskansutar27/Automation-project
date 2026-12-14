package com.demowebshop.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
public String readKeyValue(String filepath,String key) throws FileNotFoundException, IOException {
	Properties property=new Properties();
	property.load(new FileInputStream(filepath));
	return property.getProperty(key);
}
}
