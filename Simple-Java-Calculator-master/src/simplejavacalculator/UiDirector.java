package simplejavacalculator;

public class UiDirector {
    private BuilderUI builderUI;
    public UiDirector(BuilderUI builder){
        this.builderUI = builder;
    }
    public UI1 constructUI(){
        builderUI.buildFrame();
        builderUI.buildPanel();
        builderUI.buildSubPanel();
        builderUI.buildJButton();
        builderUI.buildJTextArea();
        return builderUI.getUI();
    }
}
