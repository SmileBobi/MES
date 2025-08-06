package cn.com.pinai.center.utils;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 时间操作工具类
 *
 * @author zhxk
 */
@Slf4j
public class DateUtil {
    /**
     * 获取昨天8点
     *
     * @return
     */
    public static LocalDateTime getYesterday() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.of(8, 0, 0)).plusDays(-1);
    }

    /**
     * 获取本周周一8点
     *
     * @return
     */
    public static LocalDateTime getFirstDayOfWeek() {
        return LocalDateTime.of(LocalDate.now().with(DayOfWeek.MONDAY), LocalTime.of(8, 0, 0));
    }

    /**
     * 获取本月第一天8点
     */
    public static LocalDateTime getFirstDayOfMonth() {
        return LocalDateTime.of(LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()), LocalTime.of(8, 0, 0));
    }

    /**
     * 获取本年第一天8点
     */
    public static LocalDateTime getFirstDayOfYear() {
        return LocalDateTime.of(LocalDate.now().with(TemporalAdjusters.firstDayOfYear()), LocalTime.of(8, 0, 0));
    }

    /**
     * 日期字符串得到日期数字
     */
    public static Integer getIntegerByDateString(String dateString) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = simpleDateFormat.parse(dateString);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar.get(Calendar.DATE);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 日期字符串得到日期数字
     */
    public static Integer getMonthByDateString(String dateString) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = simpleDateFormat.parse(dateString);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar.get(Calendar.MONTH) + 1;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 日期字符串得到日期数字
     */
    public static Integer getIntegerByMonthString(String dateString) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
        try {
            Date date = simpleDateFormat.parse(dateString);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar.get(Calendar.MONTH);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 按月拆分本年的所有月份
     * 1月  2022-01-01 08:00:00 ~ 2022-02-01 08:00:00
     * 2月  2022-02-01 08:00:00 ~ 2022-03-01 08:00:00
     * ... ...
     *
     * @return
     */
    public static List<DownTimeReq> splitByMonth() {
        List<DownTimeReq> list = Lists.newArrayList();
        int month = LocalDate.now().getMonthValue();
        for (int i = 1; i < month; i++) {
            DownTimeReq req = new DownTimeReq();
            if (i == month) {
                req.setStartTime(getFirstDayOfMonth());
                req.setEndTime(LocalDateTime.of(LocalDate.now(), LocalTime.of(8, 0, 0)));
            } else {
                //减去x月
                LocalDate localDate = LocalDate.now().minusMonths(i);
                req.setStartTime(LocalDateTime.of(localDate.with(TemporalAdjusters.firstDayOfMonth()), LocalTime.of(8, 0, 0)));
                req.setEndTime(LocalDateTime.of(localDate.with(TemporalAdjusters.lastDayOfMonth()), LocalTime.of(8, 0, 0)).plusDays(1));
            }
            list.add(req);
        }
        return list;
    }

    /**
     * 按月统计
     * 1月  2022-01-01 00:00:00 ~ 2022-01-31 23:59:59
     * 2月  2022-02-01 00:00:00 ~ 2022-02-28 23:59:59
     *
     * @return
     */
    public static List<DownTimeReq> splitByMonthStatistics() {
        List<DownTimeReq> list = Lists.newArrayList();
        int month = LocalDate.now().getMonthValue();
        for (int i = 1; i < month; i++) {
            DownTimeReq req = new DownTimeReq();
            if (i == month) {
                req.setStartTime(LocalDateTime.of(LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()), LocalTime.of(0, 0, 0)));
                req.setEndTime(LocalDateTime.now());
            } else {
                //减去x月
                LocalDate localDate = LocalDate.now().minusMonths(i);
                req.setStartTime(LocalDateTime.of(localDate.with(TemporalAdjusters.firstDayOfMonth()), LocalTime.of(0, 0, 0)));
                req.setEndTime(LocalDateTime.of(localDate.with(TemporalAdjusters.lastDayOfMonth()), LocalTime.of(23, 59, 59)));
            }
            list.add(req);
        }
        return list;
    }

    /**
     * 获取前一天0点
     *
     * @return
     */
    public static LocalDateTime getBeforeYesterdayZeroHour() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.of(0, 0, 0)).plusDays(-2);
    }

    /**
     * 获取昨天0点
     *
     * @return
     */
    public static LocalDateTime getYesterdayZeroHour() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.of(0, 0, 0)).plusDays(-1);
    }

    /**
     * 获取今天0点
     *
     * @return
     */
    public static LocalDateTime getTodayZeroHour() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.of(0, 0, 0));
    }

    /**
     * 指定日期加几年
     *
     * @param date
     * @param year
     * @return
     */
    public static Date addYear(Date date, int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        // 日期+几年
        calendar.add(Calendar.YEAR, year);
        Date returnDate = calendar.getTime();
        return returnDate;
    }

    /**
     * 指定日期加几月
     *
     * @param date
     * @param month
     * @return
     */
    public static Date addMonth(Date date, int month) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        // 日期+几月
        calendar.add(Calendar.MONTH, month);
        Date returnDate = calendar.getTime();
        return returnDate;
    }

    /**
     * 指定日期加几天
     *
     * @param date
     * @param day
     * @return
     */
    public static Date addDay(Date date, int day) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        // 日期+几天
        calendar.add(Calendar.DAY_OF_YEAR, day);
        Date returnDate = calendar.getTime();
        return returnDate;
    }

    /**
     * 指定日期加几分钟
     *
     * @param date
     * @param minute
     * @return
     */
    public static Date addMinute(Date date, int minute) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        // 日期+几秒
        calendar.add(Calendar.MINUTE, minute);
        Date returnDate = calendar.getTime();
        return returnDate;
    }

    /**
     *  根据传入的字符串日期，判断是白班，还是夜班
     * @param timeStr
     * @return
     */
    public static String determineShift(String timeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime time = LocalTime.parse(timeStr, formatter);

        // 判断是否在8点到20点之间
        if (time.isAfter(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(20, 0))) {
            return "白";
        } else {
            // 如果不在，那么是夜班
            return "夜";
        }
    }

    /**
     * Date自定义时间格式
     *
     * @param date
     * @param pattern  时间格式
     * @return
     */
    public static String convertFormat(Date date,String pattern) {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm");
        return formatter.format(date);
    }

    /**
     * LocalTime自定义时间格式
     *
     * @param time
     * @param pattern  时间格式
     * @return
     */
    public static String convertFormat(LocalTime time,String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return time.format(formatter);
    }

    /**
     * 获取当前时间加上2到3分钟之间的随机数
     * @return
     */
    public static Date getCurrentTimePlusRandomMinutes() {
        // 获取当前时间
        Date currentTime = new Date();
        // 生成2到3分钟之间的随机分钟数
        int randomMinutes = 13 +  ThreadLocalRandom.current().nextInt(5); // 生成13到18秒之间的随机数
        // 使用Calendar将随机分钟数加到当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentTime);
        calendar.add(Calendar.SECOND, randomMinutes);
        // 返回新的时间
        return calendar.getTime();
    }

    /**
     * 获取当前时间加上5到30分钟之间的随机数
     * @return
     */
    public static Date getCurrentTimeRandomMinutes() {
        // 获取当前时间
        Date currentTime = new Date();
        // 生成5到30分钟之间的随机分钟数
        Random rand = new Random();
        // 生成一个300到1800之间的随机数（包括300和1800）
        int randomNum = rand.nextInt(1800 - 300 + 1) + 300;
        // 使用Calendar将随机分秒数加到当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentTime);
        calendar.add(Calendar.SECOND, randomNum);
        // 返回新的时间
        return calendar.getTime();
    }

    /**
     * 获取当前时间之前1到2分钟之间的随机数
     * @return
     */
    public static Date getCurrentTimeRandomMinutesBefore() {
        // 获取当前时间
        Date currentTime = new Date();
        // 生成1到2分钟之间的随机分钟数
        Random rand = new Random();
        // 生成一个300到1800之间的随机数（包括300和1800）
        int randomNum = rand.nextInt(120 - 60 + 1) + 60;
        // 使用Calendar将随机分秒数加到当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentTime);
        calendar.add(Calendar.SECOND, -randomNum);
        // 返回新的时间
        return calendar.getTime();
    }

    /**
     * 计算List<Date>中时间间隔的总秒数
     *
     * @param startTimeInterval 存储开始和结束时间的列表
     * @return 总秒数
     */
    public static long calculateTotalSeconds(List<LocalDateTime> startTimeInterval) {
        if (startTimeInterval == null || startTimeInterval.size() % 2!= 0) {
            throw new IllegalArgumentException("时间间隔列表必须包含偶数个元素，并且成对出现");
        }

        long totalSeconds = 0;

        for (int i = 0; i < startTimeInterval.size(); i += 2) {
            LocalDateTime startDate = startTimeInterval.get(i);
            LocalDateTime endDate = startTimeInterval.get(i + 1);

            Duration duration = Duration.between(startDate, endDate);
            totalSeconds += duration.getSeconds();
        }

        return totalSeconds;
    }

    /**
     * 给定的LocalDateTime对象增加一个介于minSeconds和maxSeconds之间的随机秒数。
     *
     * @param dateTime      原始的LocalDateTime对象。
     * @param minSeconds    随机秒数的最小值。
     * @param maxSeconds    随机秒数的最大值。
     * @return 增加了随机秒数后的LocalDateTime对象。
     */
    public static LocalDateTime addRandomSeconds(LocalDateTime dateTime, int minSeconds, int maxSeconds) {
        int randomSeconds = ThreadLocalRandom.current().nextInt(minSeconds, maxSeconds + 1);
        return dateTime.plusSeconds(randomSeconds);
    }

    /**
     * 检查给定的日期列表中是否存在重叠的时间段
     * 该方法通过比较每一对日期（被视为时间段）来确定是否存在重叠
     *
     * @param dates 一个包含日期的列表，其中每两个连续的日期表示一个时间段
     * @return 如果列表为空、只有一个日期、日期数量不是偶数，则返回false,没有任何重叠的时间段返回true
     */
    public static boolean hasNoIntersection(List<LocalDateTime> dates) {
        // 检查输入列表是否为 null、只有一个日期或日期数量不是偶数，这些情况下默认没有重叠
        if (dates == null || dates.size() % 2!= 0 || dates.size() <= 1) {
            throw new IllegalArgumentException("时间间隔列表必须包含偶数个元素，并且成对出现");
        }

        // 遍历日期列表中的每一对日期，每两个日期表示一个时间段
        for (int i = 0; i < dates.size(); i += 2) {
            LocalDateTime start1 = dates.get(i);
            LocalDateTime end1 = dates.get(i + 1);

            // 将当前时间段与其他所有时间段进行比较
            for (int j = i + 2; j < dates.size(); j += 2) {
                LocalDateTime start2 = dates.get(j);
                LocalDateTime end2 = dates.get(j + 1);

                // 如果找到两个时间段有重叠，则返回 false
                if (!(end1.isBefore(start2) || start1.isAfter(end2))) {
                    log.info("end1:{},start2:{},end1.before(start2):{}", end1, start2, end1.isBefore(start2));
                    log.info("start1:{},end2;{},start1.after(end2):{}", start1, end2, start1.isAfter(end2));
                    return false;
                }
            }
        }

        // 如果没有找到任何重叠的时间段，则返回 true
        return true;
    }
    /**
     * 获取随机奇数
     * @return
     */
    public static int getRandomOddNumber() {
        Random random = new Random();
        int randomNumber;
        do {
            randomNumber = random.nextInt(16179771 - 12655713 + 1) + 12655713;
        } while (randomNumber % 2 == 0);
        return randomNumber;
    }

}
