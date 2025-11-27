package hover;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;

public class HoverTests extends BaseTest {

    @Test
    public void testHoversUser1(){
        var hoversPage = homePage.clickHovers();
        var caption = hoversPage.hoverOverFigure(1);
        assertTrue(caption.isCaptionDisplayed(),"Caption not displayed");
        assertEquals(caption.getTitle(),"name: user1","Caption title incorrect");
        assertEquals(caption.getLinkText(),"View profile","Caption link incorrect");
        assertTrue(caption.getLink().endsWith("/users/1"),"Link incorrect");
    }

}
