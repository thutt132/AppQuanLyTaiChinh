package n5.dacn.com.API;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class HTTPService {
    public static final String baseURL = "http://192.168.1.12:8080/";
    private static Retrofit retrofit;
    static HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY);
    private static OkHttpClient client = new OkHttpClient.Builder().addInterceptor(interceptor).addInterceptor(new MyInterceptor()).build();
    public static Retrofit getInstance()
    {
        retrofit = new Retrofit.Builder()
                .baseUrl(baseURL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        return retrofit;
    }
//    public class RetrofitClient {
//        // Thay số này bằng IPv4 bạn tìm được từ cmd (ipconfig)
//        private static final String BASE_URL = "http://192.168.1.15:8080/";
//        private static Retrofit retrofit = null;
//
//        public static Retrofit getClient() {
//            if (retrofit == null) {
//                retrofit = new Retrofit.Builder()
//                        .baseUrl(BASE_URL)
//                        .addConverterFactory(GsonConverterFactory.create())
//                        .build();
//            }
//            return retrofit;
//        }
//    }

}
