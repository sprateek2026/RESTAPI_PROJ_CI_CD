package api.TestCases;

import api.EndsPoints.UserEndPoints;
import api.Payloads.User;
import api.Utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class UserTestDataDriven {

    private static Map<String, Integer> createdUsers = new HashMap<>();



@Test(priority = 1,dataProvider = "Alldata",dataProviderClass = DataProviders.class)

public void testcreateuser(String id,String name,String email,String gender,String status){

    User userpayload = new User();

    userpayload.setId(Integer.parseInt(id));
    userpayload.setName(name);
    userpayload.setEmail(email);
    userpayload.setGender(gender);
    userpayload.setStatus(status);

    Response res = UserEndPoints.createuser(userpayload);

    res.then().log().all();

    Assert.assertEquals(res.getStatusCode(),201);

    int createdId = res.jsonPath().getInt("id");

    createdUsers.put(id, createdId);

}

    @Test(priority = 2)
    public void GetUser() {


        for (Map.Entry<String, Integer> entry : createdUsers.entrySet()) {
            int createdId = entry.getValue();
            Response res = UserEndPoints.getuser(createdId);
            res.then().log().all();
            Assert.assertEquals(res.getStatusCode(), 200);
        }

    }

    @Test(priority = 3)
    public void DeleteUser()  {


        for (Map.Entry<String, Integer> entry : createdUsers.entrySet()) {
            int createdId = entry.getValue();
            Response res = UserEndPoints.deleteuser(createdId);
            res.then().log().all();
            Assert.assertEquals(res.getStatusCode(), 204, "Expected status code 204");
        }


    }


}
