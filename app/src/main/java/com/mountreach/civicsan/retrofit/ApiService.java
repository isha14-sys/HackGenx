package com.mountreach.civicsan.retrofit;


import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface ApiService {

    @Multipart
    @POST("submit_report.php")   // change if your endpoint name is different
    Call<ResponseModel> submitReport(

            @Part("toilet_id") RequestBody toiletId,
            @Part("name") RequestBody name,
            @Part("issue_type") RequestBody issueType,
            @Part("description") RequestBody description,
            @Part("latitude") RequestBody latitude,
            @Part("longitude") RequestBody longitude,
            @Part MultipartBody.Part image
    );
}