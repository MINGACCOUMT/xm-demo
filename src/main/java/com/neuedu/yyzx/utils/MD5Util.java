package com.neuedu.yyzx.utils;

import org.springframework.util.DigestUtils;

/**
 * MD5 加密工具。
 * <p>
 * 用于用户密码加密存储与登录校验。返回 32 位小写十六进制串。
 * （作业演示用，生产环境建议加盐 + 慢哈希如 BCrypt）
 *
 * @author neuedu
 */
public final class MD5Util {

    /** 加盐前缀，提升简单字典破解难度 */
    private static final String SALT = "yyzx_";

    private MD5Util() {
    }

    /** 明文 → MD5（带固定盐），返回小写 hex */
    public static String md5(String plain) {
        if (plain == null) {
            plain = "";
        }
        return DigestUtils.md5DigestAsHex((SALT + plain).getBytes());
    }

    /** 校验：明文加密后是否等于已存储的密文 */
    public static boolean matches(String plain, String cipher) {
        if (cipher == null) {
            return false;
        }
        return cipher.equals(md5(plain));
    }

}
