package javascript;

import base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class JavaScripts extends BaseTest {

    @Test
    public void testScrollToTable(){
        homePage.clickLargeAndDeepDom().ScrollToTable();

    }


    @Test
    public void testScrollToFifthParagraph(){
        homePage.clickInfiniteScrollPage().scrollParagraph(5);
    }

    @Test
    public  void  testSetDropDownAttribute(){
        var dropDownLink = homePage.clickDropDownLink();
        dropDownLink.setDropdownAttribute();
        dropDownLink.selectOptions();
        assertTrue(dropDownLink.areTwoOptionSelected(),"Both Options should be selected.");


    }
}
