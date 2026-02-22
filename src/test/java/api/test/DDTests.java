package api.test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import jdk.jfr.RecordingState;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DDTests {
    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostuser( String userID, String userName, String fname, String lname, String usermail, String pwd, String phonenum){
        User payLoad = new User();
        payLoad.setUsername(userID);
        payLoad.setUsername(userName);
        payLoad.setFirstname(fname);
        payLoad.setLastname(lname);
        payLoad.setEmail(usermail);
        payLoad.setPassword(phonenum);
        payLoad.setPassword(pwd);

        Response response= UserEndPoints.createUser(payLoad);
        Assert.assertEquals(response.getStatusCode(), 200);

    }

    @Test(priority = 2, dataProvider="UserName", dataProviderClass = DataProviders.class)
    public void testDeleteUserByName(String userName ){
        Response response= UserEndPoints.deleteUser(userName);
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
