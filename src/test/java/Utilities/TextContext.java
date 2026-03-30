package Utilities;

import PageObject.PageObjectManager;

import java.io.IOException;

public class TextContext {
    public BaseClass baseClass;
    public PageObjectManager pageObjectManager;
    public TextContext () throws IOException
    {
        baseClass = new BaseClass();
        baseClass.Driver_initiate();
        pageObjectManager=new PageObjectManager(baseClass.driver);
    }
}
