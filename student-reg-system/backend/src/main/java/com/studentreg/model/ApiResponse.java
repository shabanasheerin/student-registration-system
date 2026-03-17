package com.studentreg.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;
    private String  message;
    private T       data;
    private Integer statusCode;

    /* ── factories ── */

    public static <T> ApiResponse<T> ok(String message, T data) {
        return build(true, message, data, 200);
    }

    public static <T> ApiResponse<T> created(String message, T data) {
        return build(true, message, data, 201);
    }

    public static <T> ApiResponse<T> error(String message, int code) {
        return build(false, message, null, code);
    }

    private static <T> ApiResponse<T> build(boolean s, String m, T d, int c) {
        ApiResponse<T> r = new ApiResponse<>();
        r.success    = s;
        r.message    = m;
        r.data       = d;
        r.statusCode = c;
        return r;
    }

    /* ── getters / setters ── */
    public boolean isSuccess()              { return success; }
    public void    setSuccess(boolean s)    { this.success = s; }
    public String  getMessage()             { return message; }
    public void    setMessage(String m)     { this.message = m; }
    public T       getData()                { return data; }
    public void    setData(T d)             { this.data = d; }
    public Integer getStatusCode()          { return statusCode; }
    public void    setStatusCode(Integer c) { this.statusCode = c; }
}
