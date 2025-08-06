package cn.com.pinai.core.helper;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class DateHelper {

    /**
     * 获取八点（今天/昨天）的时间'
     * 当前时间在 00:00 --- 08:00 时，返回昨天 08 点的时间
     * 当前时间在 00:00 --- 24:00 时，返回今天 08 点的时间
     */
    public static Date getTodayEightClock() {
        DateTime date = DateUtil.date();
        int currentHour = date.getField(DateField.HOUR_OF_DAY);
        if (currentHour < 8) {
            date = DateUtil.yesterday();
        }
        date.setField(DateField.HOUR_OF_DAY, 8);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return date.toJdkDate();
    }

    /**
     * 获取指定日期八点的时间'
     */
    public static LocalDateTime getSpecifyDateEightClock(LocalDateTime specifyDate) {
        DateTime date = asDateTime(specifyDate);
        date.setField(DateField.HOUR_OF_DAY, 8);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return asLocalDateTime(date.toJdkDate());
    }

    /**
     * 获取指定日期晚上八点的时间'
     */
    public static LocalDateTime getSpecifyDateNightEightClock(LocalDateTime specifyDate) {
        DateTime date = asDateTime(specifyDate);
        date.setField(DateField.HOUR_OF_DAY, 20);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return asLocalDateTime(date.toJdkDate());
    }

    /**
     * 获取指定日期周围几天的早八点到晚八点的时间区间
     *
     * @param specifyDate 指定日期
     * @return
     */
    public static List<Date> getMorningShiftInterval(Date specifyDate) {
        List<Date> timeInterval = new ArrayList<>();
        DateTime startDate = asDateTime(specifyDate);
        startDate.setField(DateField.HOUR_OF_DAY,   8);
        startDate.setField(DateField.MINUTE, 0);
        startDate.setField(DateField.SECOND, 0);
        startDate.setField(DateField.MILLISECOND, 0);
        timeInterval.add(startDate);

        DateTime endDate = asDateTime(specifyDate);
        endDate.setField(DateField.HOUR_OF_DAY, 20);
        endDate.setField(DateField.MINUTE, 0);
        endDate.setField(DateField.SECOND, 0);
        endDate.setField(DateField.MILLISECOND, 0);
        timeInterval.add(endDate);
        return timeInterval;
    }

    /**
     * 获取指定日期周围几天的晚八点到第二天早八点的时间区间
     *
     * @param specifyDate 指定日期
     * @return
     */
    public static List<Date> getEveningShiftInterval(Date specifyDate) {
        List<Date> timeInterval = new ArrayList<>();
        DateTime startDate = asDateTime(specifyDate);
        startDate.setField(DateField.HOUR_OF_DAY,  20);
        startDate.setField(DateField.MINUTE, 0);
        startDate.setField(DateField.SECOND, 0);
        startDate.setField(DateField.MILLISECOND, 0);
        timeInterval.add(startDate);

        DateTime endDate = asDateTime(specifyDate);
        endDate.setField(DateField.HOUR_OF_DAY, 32);
        endDate.setField(DateField.MINUTE, 0);
        endDate.setField(DateField.SECOND, 0);
        endDate.setField(DateField.MILLISECOND, 0);
        timeInterval.add(endDate);
        return timeInterval;
    }

    /**
     * 获取指定日期周围几天的时间
     *
     * @param specifyDate 指定日期
     * @param num         几天（负数为前几天，正数为后几天，0为当天）
     * @return
     */
    public static Date getSpecifyDate(Date specifyDate, Integer num) {
        DateTime date = asDateTime(specifyDate);
        date.setField(DateField.HOUR_OF_DAY, (24 * num) + 0);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return date.toJdkDate();
    }

    /**
     * 获取指定日期周围几天的八点的时间
     *
     * @param specifyDate 指定日期
     * @param num         几天（负数为前几天，正数为后几天，0为当天）
     * @return
     */
    public static LocalDateTime getSpecifyDateEightClock(LocalDateTime specifyDate, Integer num) {
        DateTime date = asDateTime(specifyDate);
        date.setField(DateField.HOUR_OF_DAY, (24 * num) + 8);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return asLocalDateTime(date.toJdkDate());
    }

    /**
     * 获取八点 昨天的时间
     */
    public static Date getYesterdayEightClock() {
        DateTime date = DateUtil.yesterday();
        date.setField(DateField.HOUR_OF_DAY, 8);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return date.toJdkDate();
    }

    /**
     * 获取本周一 八点的时间
     */
    public static LocalDateTime getWeekMondayEightClock(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        // 获得当前日期是一个星期的第几天
        int dayWeek = cal.get(Calendar.DAY_OF_WEEK);
        if (1 == dayWeek) {
            cal.add(Calendar.DAY_OF_MONTH, -1);
        }
        // 设置一个星期的第一天，按中国的习惯一个星期的第一天是星期一
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        // 获得当前日期是一个星期的第几天
        int day = cal.get(Calendar.DAY_OF_WEEK);
        // 根据日历的规则，给当前日期减去星期几与一个星期第一天的差值
        cal.add(Calendar.DATE, cal.getFirstDayOfWeek() - day);
        return getSpecifyDateEightClock(asLocalDateTime(cal.getTime()));
    }

    /**
     * 获取当前日期是一个周的第几天
     */
    public static int getNumOfWeek(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        // 获得当前日期是一个星期的第几天
        int dayWeek = cal.get(Calendar.DAY_OF_WEEK);
        if (dayWeek == 1) {
            dayWeek = 7;
        } else {
            dayWeek = dayWeek - 1;
        }
        return dayWeek;
    }

    /**
     * 获取当前日期是今年的第几个月
     */
    public static int getMonthNumOfYear(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int month = cal.get(Calendar.MONTH) + 1;
        return month;
    }

    /**
     * 获取本月第一天的八点的时间
     */
    public static LocalDateTime getMonthFirstEightClock(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return getSpecifyDateEightClock(asLocalDateTime(cal.getTime()));
    }

    /**
     * 获取当前日期是当月的第几天
     */
    public static int getNumOfMonth(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        // 获得当前日期是一个星期的第几天
        int day = cal.get(Calendar.DAY_OF_MONTH);
        return day;
    }

    /**
     * 获取本年第一天的八点的时间
     */
    public static LocalDateTime getYearFirstEightClock(Date date) {
        Calendar currCal = Calendar.getInstance();
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(Calendar.YEAR, currCal.get(Calendar.YEAR));
        return getSpecifyDateEightClock(asLocalDateTime(calendar.getTime()));
    }

    /**
     * 获取当前日期是当月的第几天
     */
    public static int getNumOfYear(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        // 获得当前日期是一个星期的第几天
        int day = cal.get(Calendar.DAY_OF_YEAR);
        return day;
    }


    /**
     * 获取指定时间时间间隔后的时间
     *
     * @param date         指定时间
     * @param timeTnterval 时间间隔（h）
     * @return
     */
    public static LocalDateTime getIntervalTime(LocalDateTime date, Integer timeTnterval) {
        Calendar c = Calendar.getInstance();
        c.setTime(asDate(date));
        c.add(Calendar.MINUTE, timeTnterval * 60);
        return asLocalDateTime(c.getTime());
    }

    /**
     * LocalDate转Date
     */
    public static Date asDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * LocalDateTime转Date
     */
    public static Date asDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Date转LocalDate
     */
    public static LocalDate asLocalDate(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * Date转LocalDate
     */
    public static LocalDateTime asLocalDateTime(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * DateTime转Date
     */
    public static DateTime asDateTime(Date date) {
        return new DateTime(date.getTime());
    }

    /**
     * DateTime转Date
     */
    public static DateTime asDateTime(LocalDateTime date) {
        return new DateTime(asDate(date).getTime());
    }

    /**
     * 获取今天是本周第几天
     */
    public static int getDayOfWeek() {
        Calendar calendar = Calendar.getInstance();
        //时间，可以为具体的某一时间
        Date today = new Date();
        calendar.setTime(today);
        int weekDay = calendar.get(Calendar.DAY_OF_WEEK);
        if (weekDay == 1) {
            weekDay = 7;
        } else {
            weekDay = weekDay - 1;
        }
        return weekDay;
    }

    /**
     * 获取今天是本月第几天
     */
    public static int getDayOfMonth() {
        Calendar calendar = Calendar.getInstance();
        //时间，可以为具体的某一时间
        Date today = new Date();
        calendar.setTime(today);
        int monthDay = calendar.get(Calendar.DAY_OF_MONTH);
        return monthDay;
    }

    /**
     * 获取今天是本年第几天
     */
    public static int getDayOfYear() {
        Calendar calendar = Calendar.getInstance();
        //时间，可以为具体的某一时间
        Date today = new Date();
        calendar.setTime(today);
        int yearDay = calendar.get(Calendar.DAY_OF_YEAR);
        return yearDay;
    }

    /**
     * 获取昨天的时间间隔（昨天 8:00到 今天 8:00）
     *
     * @return
     */
    public static List<Date> getYesterdayTimeInterval() {
        LocalDateTime startTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()), -1);
        LocalDateTime endTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()));

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取本周的时间间隔（周一 8:00到 今天 8:00）
     *
     * @return
     */
    public static List<Date> getWeekTimeInterval() {
        LocalDateTime startTime = DateHelper.getWeekMondayEightClock(new Date());
        LocalDateTime endTime = DateHelper.asLocalDateTime(new Date());

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取本月的时间间隔（本月第一天 8:00到 今天 8:00）
     *
     * @return
     */
    public static List<Date> getMonthTimeInterval() {
        LocalDateTime startTime = DateHelper.getMonthFirstEightClock(new Date());
        LocalDateTime endTime = DateHelper.asLocalDateTime(new Date());

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取本年的时间间隔（本年第一天 8:00到 今天 8:00）
     *
     * @return
     */
    public static List<Date> getYearTimeInterval() {
        LocalDateTime startTime = DateHelper.getYearFirstEightClock(new Date());
        LocalDateTime endTime = DateHelper.asLocalDateTime(new Date());

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取当前日期前后月份的第一天
     *
     * @param date
     * @param belowNum 整数为后面几个月，负数为前面几个月
     * @return
     */
    public static LocalDateTime getFirstDayOfSpecifyMonth(Date date, int belowNum) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.MONTH, belowNum);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return getSpecifyDateEightClock(asLocalDateTime(cal.getTime()));
    }

//    public static void main(String[] args) {
//        LocalDateTime yearFirstEightClock = getYearFirstEightClock(new Date());
//        System.out.println(yearFirstEightClock);
//        System.out.println(getLastDayMonth(asDate(yearFirstEightClock),0));
//    }

    /**
     * 当前时间加1天
     */
    public static Date addOneDay(Date date) {
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        // 把日期往后增加一天,整数  往后推,负数往前移动
        calendar.add(Calendar.DATE, 1);
        // 这个时间就是日期往后推一天的结果
        return calendar.getTime();
    }

    /**
     * 复判超时（12h）
     *
     * @param firstTime 初判时间
     * @return
     */
    public static boolean repeatJudgmentTimeout(Date firstTime) {
        long d1 = firstTime.getTime();
        long d2 = System.currentTimeMillis();
        double hours = (double) (d2 - d1) / 3600 / 1000;
        if (hours > 12) {
            return false;
        }
        return true;
    }

    /**
     * 获取指定日期晚上八点的时间'
     */
    public static LocalDateTime getSpecifyNightDateEightClock(LocalDateTime specifyDate) {
        DateTime date = asDateTime(specifyDate);
        date.setField(DateField.HOUR_OF_DAY, 20);
        date.setField(DateField.MINUTE, 0);
        date.setField(DateField.SECOND, 0);
        date.setField(DateField.MILLISECOND, 0);
        return asLocalDateTime(date.toJdkDate());
    }

    /**
     * 获取昨天的时间间隔（今天 8:00到 明天天 8:00）
     *
     * @return
     */
    public static List<LocalDateTime> getTodayTimeInterval() {
        LocalDateTime startTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()));
        LocalDateTime endTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()), 1);

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<LocalDateTime> dateList = new ArrayList<>();
        dateList.add(0, startTime);
        dateList.add(1, endTime);

        return dateList;
    }

    /**
     * 获取昨天的时间间隔（今天 8:00到 明天天 8:00）
     *
     * @return
     */
    public static List<Date> getTodayDateInterval() {
        LocalDateTime startTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()));
        LocalDateTime endTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()), 1);

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取白班的时间间隔（今早 08:00到 今晚 20:00）
     *
     * @return
     */
    public static List<Date> getDayShiftDateInterval() {
        LocalDateTime startTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(new Date()));
        LocalDateTime endTime = DateHelper.getSpecifyDateNightEightClock(DateHelper.asLocalDateTime(new Date()));

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取夜班的时间间隔（今晚 20:00到 明早 08:00）
     *
     * @return
     */
    public static List<Date> getNightShiftDateInterval() {
        Date nowDate = new Date();
        LocalDateTime todayEightTime = DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(nowDate));
        LocalDateTime startTime = DateHelper.getSpecifyDateNightEightClock(DateHelper.asLocalDateTime(nowDate));
        LocalDateTime endTime = DateHelper.getSpecifyDateEightClock(todayEightTime, 1);

        if (LocalDateTime.now().getHour() >= 0 && LocalDateTime.now().getHour() < 8) {
            // 获取当前日期的Calendar实例
            Calendar calendar = Calendar.getInstance();
            // 将小时设置为20点
            calendar.set(Calendar.HOUR_OF_DAY, 20);
            // 将分钟和秒设置为0，以获取晚上20点的开始时间
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            // 将时间调整至昨天
            calendar.add(Calendar.DATE, -1);
            // 获取昨天晚上20点的Date对象
            Date yesterdayDate = calendar.getTime();
            startTime = DateHelper.asLocalDateTime(yesterdayDate);
            // 获取当前日期的Calendar实例
            Calendar calendarEight = Calendar.getInstance();
            // 将小时设置为8点
            calendar.set(Calendar.HOUR_OF_DAY, 8);
            // 将分钟和秒设置为0，以获取今天早上8点的开始时间
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            calendar.add(Calendar.DATE, 1);
            // 获取今天早上8点的Date对象
            nowDate = calendar.getTime();
            endTime = DateHelper.asLocalDateTime(nowDate);
        }

        if (!startTime.isBefore(endTime)) {
            return null;
        }

        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startTime));
        dateList.add(1, asDate(endTime));

        return dateList;
    }

    /**
     * 获取当天的零点时间（00:00:00）和（23:59:59）时间
     * @return
     */
    public static List<Date> getTodayExtremeTime(){
        // 获取当前日期
        LocalDate today = LocalDate.now();
        // 获取当天零点时间
        LocalDateTime startOfDay = today.atStartOfDay();
        // 获取当天的23:59:59时间
        LocalDateTime endOfDay = LocalDateTime.of(today, LocalTime.MAX);
        List<Date> dateList = new ArrayList<>();
        dateList.add(0, asDate(startOfDay));
        dateList.add(1, asDate(endOfDay));
        return dateList;
    }

    /**
     * 获取指定日期的时间间隔（今早 00:00:00到 今晚 23:59:59）
     *
     * @return
     */
    public static List<Date> getSpecifyDateInterval(Date date) {
        // 获取当前日期
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 设置时间为当天的开始时间
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date startOfDay = calendar.getTime();

        // 设置时间为当天的结束时间
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        Date endOfDay = calendar.getTime();

        List<Date> dateList = new ArrayList<>();
        dateList.add(startOfDay);
        dateList.add(endOfDay);
        return dateList;
    }

    /**
     * 根据某个时间往前推8-12分钟
     *
     * @param time
     * @return
     */
    public static Date getRandomTime(Date time) {
        // 假设这是你的基准时间
        LocalDateTime baseTime = asLocalDateTime(time);

        // 计算8分钟和12分钟的时间差
        long minMinutes = 8;
        long maxMinutes = 12;

        // 生成随机的分钟数（在8到12分钟之间）
        long randomMinutes = ThreadLocalRandom.current().nextLong(minMinutes, maxMinutes + 1);

        // 生成随机时间
        LocalDateTime randomTime = baseTime.minus(randomMinutes, ChronoUnit.MINUTES);
        return asDate(randomTime);
    }
}
