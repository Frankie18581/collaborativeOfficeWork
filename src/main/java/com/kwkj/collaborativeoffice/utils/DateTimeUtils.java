package com.kwkj.collaborativeoffice.utils;

import com.kwkj.collaborativeoffice.enums.HttpCode;
import com.kwkj.collaborativeoffice.exception.GlobalException;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * 日期时间工具类
 * 使用Java 8时间类实现日期格式转换功能
 */
public class DateTimeUtils {
    // 年月日格式
    static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 将各种格式的日期字符串转换为Date对象
     * 支持的格式：yyyy-MM、yyyy.MM、yyyy/MM、yyyy-MM-dd、yyyy.MM.dd、yyyy/MM/dd
     * 如果没有指定日期部分，则默认设置为当月最后一天
     * 
     * @param dateStr 日期字符串
     * @return Date对象
     * @throws GlobalException 如果日期字符串为null、空或格式不支持
     */
    public static Date parseDateStr(String dateStr) {
        if (!StringUtils.hasText(dateStr)) {
            return null;
        }
        
        // 标准化分隔符，统一使用-进行处理
        String normalizedStr = dateStr.trim()
                .replace('.', '-')
                .replace('/', '-');
        
        // 去除字符串两端的-字符
        normalizedStr = normalizedStr.replaceAll("^-+|-+$", "");
        
        try {
            LocalDate localDate;
            // 判断日期格式是年月还是年月日
            if (normalizedStr.matches("\\d{4}-\\d{1,2}")) {
                // 年月格式，使用YearMonth解析后设置为当月最后一天
                DateTimeFormatter yearMonthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
                YearMonth yearMonth = YearMonth.parse(normalizedStr, yearMonthFormatter);
                // 获取当月最后一天
                localDate = yearMonth.atEndOfMonth();
            } else if (normalizedStr.matches("\\d{4}-\\d{1,2}-\\d{1,2}")) {
                // 年月日格式
                localDate = LocalDate.parse(normalizedStr, dateFormatter);
            } else {
                throw new GlobalException(HttpCode.BAD_REQUEST, "不支持的日期格式: " + dateStr);
            }
            
            // 转换为Date对象
            return java.sql.Date.valueOf(localDate);
        } catch (Exception e) {
            throw new GlobalException(HttpCode.BAD_REQUEST, "日期格式转换失败: " + dateStr);
        }
    }

    /**
     * 格式化日期为字符串
     */
    public static String formatDate(Date date, String pattern) {
        if (date == null) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    /**
     * 获取当前日期时间字符串
     */
    public static String getCurrentDateTime() {
        return formatDate(new Date(), "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 获取当前日期字符串
     */
    public static String getCurrentDate() {
        return formatDate(new Date(), "yyyy-MM-dd");
    }
}