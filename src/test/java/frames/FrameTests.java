package frames;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FrameTests extends  BaseTest{
//    @Test
//    public void testWysiwyg(){
//        var editorPage =  homePage.clickWysiwygEditorPage();
//        editorPage.clearTextArea();
//        String text1 = "hello";
//        String text2 = "World";
//        editorPage.setTextArea(text1);
//        editorPage.decr easeIndent();
//        editorPage.setTextArea(text2);
//        assertEquals(editorPage.getTextFromEditor(),text1 + text2,"Text from Editor fails");
//    }

    @Test
    public void testFrameLeft(){
        var frame =  homePage.clickFrames();
        frame.clickNestedFrames();
        assertEquals(frame.getFrameLeftText(),"LEFT","Incorrect Test");

    }
}
