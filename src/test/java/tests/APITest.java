package tests;

import api.UserAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class APITest {

    @Test
    public void testUserAPI(){
        Response response = UserAPI.getUser();
        Assert.assertEquals(response.getStatusLine(), 200);
    }
}
