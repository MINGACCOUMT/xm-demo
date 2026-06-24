package com.neuedu.yyzx.handler;

import com.neuedu.yyzx.utils.ResultVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 全局异常处理。
 * <p>
 * 监听 Controller 抛出的异常，统一返回 {@link ResultVo}。
 *
 * @author neuedu
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ResultVo<Void> exceptionHandler(Exception e) {
        log.error("系统异常：", e);
        String msg = e.getMessage();
        if (msg == null || msg.trim().isEmpty()) {
            msg = "系统繁忙，请稍后再试";
        }
        return ResultVo.fail(msg);
    }

}
