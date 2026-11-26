package com.arcrevisor.sonette.services

import retrofit2.http.GET

class ApiService {

    @GET(
        "/album/{album_id}/detailed"
    )
    suspend fun album() {

    }
}