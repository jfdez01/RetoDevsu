package runner;

import com.intuit.karate.junit5.Karate;

public class PetRunner {
    @Karate.Test
    Karate testReq() {
        return Karate.run("classpath:Feature/petstore.feature");
    }
}
