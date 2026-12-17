package mg.insi.devops;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class HelloTest {
    @Test
    public void messageIsCorrect() {
        assertEquals("Hello Nexus!", Hello.message());
    }
}
