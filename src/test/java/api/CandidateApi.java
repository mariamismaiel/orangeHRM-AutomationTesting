package api;


import io.restassured.response.Response;


public class CandidateApi extends BaseApi {


    public CandidateApi(String cookie){
        super(cookie);
    }



    public Response createCandidate(String candidate){


        return request
                .body(candidate)
                .post(ApiRoutes.ADD_CANDIDATE);

    }



    public Response deleteCandidate(int candidateId){


        return request
                .body("""
                        {
                          "ids":[%d]
                        }
                        """.formatted(candidateId))
                .delete(ApiRoutes.DELETE_CANDIDATE);

    }

}