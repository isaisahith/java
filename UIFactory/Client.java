package UIFactory;

import Uber.Uber;

public class Client {
    public static void main(String[] args){
        UIFactory factory = new AndroidFactory();

        Button andridButton = factory.createButton();
        andridButton.clickButton();

        UIFactory factory1 = new IOSFactory();
        Button iosButton = factory1.createButton();
        iosButton.clickButton();
    }
}


