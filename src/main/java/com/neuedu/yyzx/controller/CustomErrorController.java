package com.neuedu.yyzx.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;

/**
 * 自定义错误页：404 等渲染到 error/404 模板。
 *
 * @author neuedu
 */
@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request) {
        // 简化处理：未找到资源或服务器错误统一进入 404 友好页
        return "error/404";
    }

}
