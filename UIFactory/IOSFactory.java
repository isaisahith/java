package UIFactory;

public class IOSFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new IOSButton();
    }

    @Override
    public Button createScreen() {
        return null;
    }
}
