package alerts;

import base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;


public class ContextMenu extends BaseTest {
    @Test
    public void testRightClickContextMenu(){
        var contextMenuPage = homePage.clickContextMenu();
        contextMenuPage.rightClickContextMenu();
        assertEquals(contextMenuPage.alert_getText(),"You selected a context menu","Alert Text Fails");
        contextMenuPage.alert_clickToConfirm();
    }
}
