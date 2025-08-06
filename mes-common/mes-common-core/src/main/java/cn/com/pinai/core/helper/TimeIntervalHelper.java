package cn.com.pinai.core.helper;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class TimeIntervalHelper<T extends BaseTimeIntervalEntity> {

    public List<T> getTimeIntervalList(LocalDateTime specifyDate, Integer timeInterval, Integer num, Class<T> clazz) {
        LocalDateTime eightClock = DateHelper.getSpecifyDateEightClock(specifyDate);
        List<T> entities = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            try {
                T t = clazz.newInstance();
                t.setStartTime(DateHelper.getIntervalTime(eightClock, i * timeInterval));
                t.setEndTime(DateHelper.getIntervalTime(eightClock, (i + 1) * timeInterval));
                entities.add(t);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }
        return entities;
    }


    /**
     * 获取本周一到当前时间每天八点的时间
     *
     * @param specifyDate
     * @param clazz
     * @return
     */
    public List<T> getWeekTimeIntervalList(Date specifyDate, Class<T> clazz) {
        int numOfWeek = DateHelper.getNumOfWeek(specifyDate);
        LocalDateTime weekMondayEightClock = DateHelper.getWeekMondayEightClock(specifyDate);
        List<T> entities = new ArrayList<>();
        for (int i = 0; i < numOfWeek; i++) {
            try {
                T t = clazz.newInstance();
                t.setStartTime(DateHelper.getSpecifyDateEightClock(weekMondayEightClock, i));
                if (numOfWeek == (i + 1)) {
                    t.setEndTime(DateHelper.asLocalDateTime(specifyDate));
                } else {
                    t.setEndTime(DateHelper.getSpecifyDateEightClock(weekMondayEightClock, (i + 1)));
                }
                entities.add(t);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }
        return entities;
    }

    /**
     * 获取本月第一天到当前时间每天八点的时间
     *
     * @param specifyDate
     * @param clazz
     * @return
     */
    public List<T> getMonthTimeIntervalList(Date specifyDate, Class<T> clazz) {
        int numOfMonth = DateHelper.getNumOfMonth(specifyDate);
        LocalDateTime weekMondayEightClock = DateHelper.getMonthFirstEightClock(specifyDate);
        List<T> entities = new ArrayList<>();
        for (int i = 0; i < numOfMonth; i++) {
            try {
                T t = clazz.newInstance();
                t.setStartTime(DateHelper.getSpecifyDateEightClock(weekMondayEightClock, i));
                if (numOfMonth == (i + 1)) {
                    t.setEndTime(DateHelper.asLocalDateTime(specifyDate));
                } else {
                    t.setEndTime(DateHelper.getSpecifyDateEightClock(weekMondayEightClock, (i + 1)));
                }
                entities.add(t);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }
        return entities;
    }

    /**
     * 获取本年第一天到当前时间每天八点的时间，间隔为一个月
     *
     * @param specifyDate
     * @param clazz
     * @return
     */
    public List<T> getYearTimeIntervalList(Date specifyDate, Class<T> clazz) {
        int monthNumOfYear = DateHelper.getMonthNumOfYear(specifyDate);
        LocalDateTime yearFirstEightClock = DateHelper.getYearFirstEightClock(specifyDate);
        List<T> entities = new ArrayList<>();
        for (int i = 0; i < monthNumOfYear; i++) {
            try {
                T t = clazz.newInstance();
                t.setStartTime(DateHelper.getFirstDayOfSpecifyMonth(DateHelper.asDate(yearFirstEightClock), i));
                if (monthNumOfYear == (i + 1)) {
                    t.setEndTime(DateHelper.asLocalDateTime(specifyDate));
                } else {
                    t.setEndTime(DateHelper.getFirstDayOfSpecifyMonth(DateHelper.asDate(yearFirstEightClock), (i + 1)));
                }
                entities.add(t);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }
        return entities;
    }

    /**
     * 获取日历第一天到最后一天每天八点的时间
     *
     * @param startTime 日历开始时间
     * @param endTime 日历结束时间
     * @param clazz
     * @return
     */
    public List<T> getCalendarTimeIntervalList(Date startTime, Date endTime, Class<T> clazz) {
        int num = DateHelper.getNumOfMonth(endTime) - DateHelper.getNumOfMonth(startTime);
        if(num < 2 || num > 31){
            return null;
        }

        List<T> entities = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            try {
                T t = clazz.newInstance();
                t.setStartTime(DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(startTime), i));
                t.setEndTime(DateHelper.getSpecifyDateEightClock(DateHelper.asLocalDateTime(startTime), (i + 1)));
                entities.add(t);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }
        return entities;
    }
}
