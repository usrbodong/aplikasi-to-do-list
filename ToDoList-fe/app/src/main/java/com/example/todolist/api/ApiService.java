package com.example.todolist.api;

import com.example.todolist.model.ApiResponse;
import com.example.todolist.model.Reminder;
import com.example.todolist.model.Todo;
import com.example.todolist.model.TodoReport;
import com.example.todolist.model.User;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    // Auth
    @POST("api/auth/register.php")
    Call<ApiResponse<User>> register(@Body Map<String, Object> body);

    @POST("api/auth/login.php")
    Call<ApiResponse<User>> login(@Body Map<String, Object> body);

    // Users & Konfirmasi Admin
    @POST("api/users/request_admin.php")
    Call<ApiResponse<Map<String, String>>> requestAdmin();

    @GET("api/users/list.php")
    Call<ApiResponse<List<User>>> getUsers(@Query("role") String role);

    @POST("api/users/confirm_admin.php")
    Call<ApiResponse<Object>> confirmAdmin(@Body Map<String, Object> body);

    // Todos
    @GET("api/todos/index.php")
    Call<ApiResponse<List<Todo>>> getTodos(
            @Query("kategori") String kategori,
            @Query("status") String status,
            @Query("user_id") Integer userId
    );

    @POST("api/todos/create.php")
    Call<ApiResponse<Todo>> createTodo(@Body Map<String, Object> body);

    @POST("api/todos/update.php")
    Call<ApiResponse<Object>> updateTodo(@Body Map<String, Object> body);

    @POST("api/todos/delete.php")
    Call<ApiResponse<Object>> deleteTodo(@Body Map<String, Object> body);

    @POST("api/todos/set_timer.php")
    Call<ApiResponse<Object>> setTodoTimer(@Body Map<String, Object> body);

    // Reports
    @GET("api/reports/index.php")
    Call<ApiResponse<List<TodoReport>>> getReports(
            @Query("status_review") String statusReview,
            @Query("kategori") String kategori
    );

    @POST("api/reports/submit.php")
    Call<ApiResponse<Object>> submitReport(@Body Map<String, Object> body);

    @POST("api/reports/review.php")
    Call<ApiResponse<Object>> reviewReport(@Body Map<String, Object> body);

    // Reminders
    @GET("api/reminders/index.php")
    Call<ApiResponse<List<Reminder>>> getReminders(@Query("unread") Integer unread);

    @POST("api/reminders/send.php")
    Call<ApiResponse<Object>> sendReminder(@Body Map<String, Object> body);

    @POST("api/reminders/mark_read.php")
    Call<ApiResponse<Object>> markReminderRead(@Body Map<String, Object> body);
}
