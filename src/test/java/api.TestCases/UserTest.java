package api.TestCases;

import api.EndsPoints.UserEndPoints;
import api.Payloads.User;

import io.restassured.response.Response;
import net.datafaker.Faker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTest {

    Faker faker;
    private int createdId;
    static User userpayload;


    @BeforeClass
    public void generateTestData() {

        faker = new Faker();
        userpayload = new User();

        userpayload.setId(faker.idNumber().hashCode());
        userpayload.setName(faker.name().fullName());
        userpayload.setEmail((faker.internet().emailAddress()));
        userpayload.setGender(faker.options().option("male","female"));
        userpayload.setStatus(faker.options().option("active","inactive"));



    }

    @Test(priority = 1)
    public void CreateUser() {

        Response res = UserEndPoints.createuser(userpayload);
        res.then().log().all();
        Assert.assertEquals(res.getStatusCode(), 201);



        createdId = res.jsonPath().getInt("id");



    }

    @Test(priority = 2)
    public void GetUser() {


        Response res = UserEndPoints.getuser(createdId);

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);



    }

    @Test(priority = 3)
    public void UpdateUser() {

        userpayload.setName(faker.name().fullName());

        Response res = UserEndPoints.updateuser(createdId, userpayload);

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);

    }


    @Test(priority = 4)
    public void DeleteUser() {


        Response res = UserEndPoints.deleteuser(createdId);

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 204,"Expected status code 204");


    }


}
