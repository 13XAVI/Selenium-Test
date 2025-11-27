package slider;

import base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class HorizontalSlider extends BaseTest {
    @Test
    public void testSliderToFour(){
        var keyPage = homePage.clickHorizintalSlier();
        keyPage.sendKeysToSlider();
        assertEquals(keyPage.getSliderValue(),"4");
    }
}
