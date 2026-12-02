package com.tartsaigon.ui.testng;
import java.io.IOException;
import java.nio.file.*;
import org.openqa.selenium.*;
import org.testng.*;
public class ScreenshotOnFailureListener implements ITestListener {
 @Override public void onTestFailure(ITestResult result){
  Object instance=result.getInstance(); if(!(instance instanceof LoginSmokeTest))return;
  WebDriver driver=((LoginSmokeTest)instance).getDriverForListener(); if(!(driver instanceof TakesScreenshot))return;
  try {Path dir=Path.of("screenshots");Files.createDirectories(dir);String name=result.getMethod().getMethodName()+"-"+System.currentTimeMillis()+".png";Files.write(dir.resolve(name),((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES));}
  catch(IOException ex){System.err.println("Screenshot error: "+ex.getMessage());}
 }
}