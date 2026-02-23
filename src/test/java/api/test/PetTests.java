package api.test;

import api.payload.Category;
import api.payload.Pet;
import api.payload.Tag;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import api.endpoints.PetEndPoints;
import org.testng.annotations.Test;

public class PetTests {
    Faker faker;
    Pet petPayload;
    Logger logger;
    @BeforeClass

    public void setupData() {

        faker = new Faker();
        petPayload = new Pet();
        logger = LogManager.getLogger(PetTests.class);
        logger.info("========== Test Data Setup Started ==========");
        long petId = System.currentTimeMillis();
        Category category= new Category();
        category.setId(1);
        category.setName("Dogs");

        Tag tag = new Tag();
        tag.setId(1);
        tag.setName("Rosy");

        List<Tag> tags=new ArrayList<>();
        tags.add(tag);

        List<String> photoUrls = new ArrayList<>();
        photoUrls.add("http://image1.com");

        Pet petPayload=new Pet();
        petPayload.setPetId(petId);
        petPayload.setCategory(category);
        petPayload.setName("Jerry");
        petPayload.setPhotoUrls(photoUrls);
        petPayload.setTags(tags);
        petPayload.setStatus("available");

        logger.info("Generated User Test Data: " + petPayload.toString());
        logger.info("========== Test Data Setup Completed ==========");
    }
@Test(priority=1)



public void testPostPet() {

    logger.info("========== Creating New Pet ==========");

    Response response = PetEndPoints.createPet(petPayload);

    Assert.assertEquals(response.getStatusCode(), 200);

    // 🔥 Extract ID from response
    long returnedId = response.jsonPath().getLong("id");

    // 🔥 Update class-level payload
    petPayload.setPetId(returnedId);

    logger.info("Pet created successfully with ID: " + returnedId);
}


    @Test(priority=2)
        public  void testGetPet(){
            logger.info("========== Fetching Created Pet ==========");
            logger.info("Fetching pet with petid: " + petPayload.getPetId());

            Response response= PetEndPoints.readPet(petPayload.getPetId());

            logger.info("Response Status Code: " + response.getStatusCode());
            logger.debug("Response Body: " + response.asPrettyString());

            Assert.assertEquals(response.getStatusCode(), 200);
            logger.info("Pet details retrieved successfully.");

    }
    @Test(priority=3)
    public void testUpdatePet(){
        logger.info("========== Updating Pet Details ==========");
        Response response= PetEndPoints.updatePet(petPayload);
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("User update validated successfully.");

    }
    @Test(priority=4)
    public void testDeletePet(){

        logger.info("========== Deleting User ==========");

        Response response= PetEndPoints.deletePet(petPayload.getPetId());
        Assert.assertEquals(response.getStatusCode(),200);

        logger.info("User deleted successfully.");
    }

}
