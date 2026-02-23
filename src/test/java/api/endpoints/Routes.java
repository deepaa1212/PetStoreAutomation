package api.endpoints;

public class Routes {
    //post-https://petstore.swagger.io/v2/user
    //get-https://petstore.swagger.io/v2/user/{username}
    //put-https://petstore.swagger.io/v2/user/{username}
    //delete-https://petstore.swagger.io/v2/user/{username}




    public static String base_url="https://petstore.swagger.io/v2";

    // user

    public static String post_url=base_url+"/user";
    public static String get_url=base_url+"/user/{username}";
    public static String update_url =base_url+"/user/{username}";
    public static String delete_url=base_url+"/user/{username}";

    // pet

    //public static String UPDATE_PET = "/pet";

        public static String POST_PET = base_url+ "/pet";
        //public static String GET_PET =  base_url+"/pet";
    public static String UPDATE_PET = base_url+"/pet";;
        //public static String DELETE_PET =  base_url+"/pet";
    public static String GET_PET = base_url + "/pet/{petId}";
    public static String DELETE_PET = base_url + "/pet/{petId}";
    }




