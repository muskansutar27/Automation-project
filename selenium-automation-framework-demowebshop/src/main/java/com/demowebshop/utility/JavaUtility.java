package com.demowebshop.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
 public int getRandom() {
	 Random random=new Random();
	 return random.nextInt(99999);
 }
 public String getTimeStamp() {
	 return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddhhmmss"));
 }
}
