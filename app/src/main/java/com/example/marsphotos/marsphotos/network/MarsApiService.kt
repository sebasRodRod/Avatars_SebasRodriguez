import com.example.marsphotos.marsphotos.model.Avatar
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.POST

private const val BASE_URL = "https://6942aa5f69b12460f3124a69.mockapi.io/api/"

private val retrofit1 = Retrofit.Builder()

private val retrofit2 = Retrofit.Builder()
    .addConverterFactory(ScalarsConverterFactory.create())

private val retrofit = Retrofit.Builder()
    //.addConverterFactory(ScalarsConverterFactory.create())
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

interface MarsApiService {
    @GET("avatars")
    suspend fun getPhotos(): List<Avatar>//String

    @POST("avatars")
    suspend fun setPhoto(photo: Avatar): Avatar
}

object MarsApi {
    val retrofitService : MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)
    }
}