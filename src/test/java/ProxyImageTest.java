import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import ucu.apps.task3.*;

class ProxyImageTest {

    @Test
    void proxyImageCanBeCreated() {
        MyImage image = new ProxyImage("lapland.jpg");
        assertNotNull(image);
    }
}
