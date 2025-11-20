package network;

import java.util.List;

import models.Empresa;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {
    @GET("empresas")
    Call<List<Empresa>> getProducts();

    @GET("empresas/{id}")
    Call<Empresa> getProduct(@Path("id") int id);

    @POST("empresas")
    Call<Empresa> createProduct(@Body Empresa empresa);
}
