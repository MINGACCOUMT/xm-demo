package com.neuedu.yyzx.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日期解析工具：兼容 laydate 常见格式。
 *
 * @author neuedu
 */
public final class DateUtil {

    private static final String[] PATTERNS = {"yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy-MM-dd"};

    private DateUtil() {
    }

    /** 将字符串解析为日期，失败返回 null */
    public static Date parse(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        for (String p : PATTERNS) {
            try {
                return new SimpleDateFormat(p).parse(text.trim());
            } catch (ParseException ignore) {
                // 尝试下一种格式
            }
        }
        return null;
    }

}
