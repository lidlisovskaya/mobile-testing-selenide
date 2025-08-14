package com.lida.mobile.testing;

import org.testng.annotations.Test;

public class TestClass extends BaseTest{

    @Test
    public void test() {
        mainPage.echoBoxClick();
        mainPage.messageInputSendKeys("hello world");
        mainPage.messageSaveButtonClick();
    }
}
