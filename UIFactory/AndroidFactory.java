package UIFactory;

public class AndroidFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public Button createScreen() {
        return null;
    }
}
