package com.neuedu.yyzx.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录拦截器：校验 Session 中的登录态。
 * <p>
 * 未登录（session 中无 user）时重定向到登录页。白名单路径见 {@code WebMvcConfig}。
 *
 * @author neuedu
 */
public class LoginInterceptor implements HandlerInterceptor {

    public static final String SESSION_USER = "user";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession(false);
        Object user = session == null ? null : session.getAttribute(SESSION_USER);
        if (user == null) {
            // 区分 AJAX 请求与页面请求
            String requestedWith = request.getHeader("X-Requested-With");
            if ("XMLHttpRequest".equals(requestedWith)) {
                response.setContentType("application/json;charset=UTF-8");
                response.setStatus(401);
                response.getWriter().write("{\"success\":false,\"code\":401,\"message\":\"登录已失效，请重新登录\"}");
            } else {
                response.sendRedirect(request.getContextPath() + "/login");
            }
            return false;
        }
        return true;
    }

}
