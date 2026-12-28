package Runner;




import com.intuit.karate.junit5.Karate;
import com.intuit.karate.junit5.Karate.Test;


public class TestRunner {

    @Test
  public   Karate testAll() {

        System.out.println("Karate execution started");

        return Karate.run("Assertion").relativeTo(getClass());
    }
}
