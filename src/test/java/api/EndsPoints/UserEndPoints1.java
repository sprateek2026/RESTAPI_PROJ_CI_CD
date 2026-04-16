package api.EndsPoints;

import api.Payloads.User;
import io.restassured.response.Response;

import java.util.ResourceBundle;

import static api.EndsPoints.Routes.*;
import static io.restassured.RestAssured.given;


public class UserEndPoints1 {

    public static ResourceBundle geturl(){

        ResourceBundle routes = ResourceBundle.getBundle("Routes");
        return routes;
    }

    public static final String TOKEN ="4c3d943109b1da7780d8da33a13a11f340e868b36ae82cd5ff04f06fd38239a5";


    public static Response createuser(User payload){

      String post_url = geturl().getString("post_url");

   Response res = given()
           .header("Accept", "application/json")
           .header("Content-Type", "application/json")
           .header("Authorization", "Bearer " + TOKEN)
           .body(payload)

           .when().post(post_url);

          return res;


 }

    public static Response getuser(int id){

        String get_url = geturl().getString("get_url");

        Response res = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + TOKEN)
                .pathParam("id", id)
                .when().get(get_url);

        return res;


    }


    public static Response updateuser(int id, User payload){

        String update_url = geturl().getString("update_url");

        Response res = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + TOKEN)
                .pathParam("id",id)
                .body(payload)

                .when().put(update_url);

        return res;


    }

    public static Response deleteuser(int id){

        String delete_url = geturl().getString("delete_url");
        Response res = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + TOKEN)
                .pathParam("id",id)


                .when().delete(delete_url);

        return res;


    }


}
