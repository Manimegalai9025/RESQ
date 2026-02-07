package com.example.RESQ.api;

import com.example.RESQ.models.Donor;
import com.example.RESQ.models.EligibilityResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("predict")
    Call<EligibilityResponse> checkEligibility(@Body Donor donor);
}