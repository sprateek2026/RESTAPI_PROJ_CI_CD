package api.TestCases;

import api.EndsPoints.UserEndPoints1;
import api.Payloads.User;

import io.restassured.response.Response;
import net.datafaker.Faker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTest1 {

    Faker faker;
    private int createdId;
    static User userpayload;
    public static Logger logger;


    @BeforeClass
    public void generateTestData() {

        faker = new Faker();
        userpayload = new User();

        userpayload.setId(faker.idNumber().hashCode());
        userpayload.setName(faker.name().fullName());
        userpayload.setEmail((faker.internet().emailAddress()));
        userpayload.setGender(faker.options().option("male","female"));
        userpayload.setStatus(faker.options().option("active","inactive"));

        logger= LogManager.getLogger("API testing ");

    }

    @Test(priority = 1)
    public void CreateUser() {

        Response res = UserEndPoints1.createuser(userpayload);
        res.then().log().all();
        Assert.assertEquals(res.getStatusCode(), 201);

        logger= LogManager.getLogger("API testing to generate users");

        createdId = res.jsonPath().getInt("id");



    }

    @Test(priority = 2)
    public void GetUser() {


        Response res = UserEndPoints1.getuser(createdId);

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);

        logger= LogManager.getLogger("API testing to Get users");

    }

    @Test(priority = 3)
    public void UpdateUser() {

        userpayload.setName(faker.name().fullName());

        Response res = UserEndPoints1.updateuser(createdId, userpayload);

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);
        logger= LogManager.getLogger("API testing to generate users");

    }


    @Test(priority = 4)
    public void DeleteUser() {


        Response res = UserEndPoints1.deleteuser(createdId);

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 204,"Expected status code 204");
        logger= LogManager.getLogger("API testing to delete users");

    }


}
