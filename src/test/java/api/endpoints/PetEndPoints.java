package api.endpoints;




import api.payload.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
public class PetEndPoints {

    public static Response createPet(Pet Payload){
       Response response= given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(Payload)
                .when()
                .post(Routes.POST_PET);
        return response;

    }

    public static Response readPet(long petId ){
        Response response=given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("petId", petId)
                .when()
                .get(Routes.GET_PET);
        return response;

    }
    public static Response updatePet(Pet Payload){
        Response response=given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                //.pathParam("petId", petId)
                .body(Payload)
                .when()
                .put(Routes.UPDATE_PET);
        return response;

    }
    public static Response deletePet(long petId){
        Response response=given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("petId", petId)
                .when()
                .delete(Routes.DELETE_PET);
        return response;
    }

}
