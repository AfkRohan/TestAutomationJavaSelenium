package com.commonutilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class PropertyUtilities {
	private String URL;
	private String browser;
	private String username;
	private String password;
	FileInputStream fis;
	Properties prop;
	
	public PropertyUtilities(String filepath) throws IOException{
		fis = new FileInputStream(filepath);
		prop = new Properties();
		prop.load(fis);
		this.URL=prop.getProperty("URL");;
		this.browser=prop.getProperty("BROWSER");
		this.username=prop.getProperty("USERNAME");
		this.password=prop.getProperty("PASSWORD");
	}
	
	public String getURL() {
		return URL;
	}
	public String getBrowser() {
		return browser;
	}
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	
}
