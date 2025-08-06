package cn.com.pinai.core.helper;

import de.jollyday.Holiday;
import de.jollyday.HolidayManager;
import de.jollyday.ManagerParameters;
import lombok.extern.slf4j.Slf4j;

import java.net.URL;
import java.time.LocalDate;
import java.util.Set;

/**
 * 节假日判断，需配置holidays.xml
 * @author ljzhong
 * @create 2024/9/4
 */
@Slf4j
public class HolidayHelper {
    public static boolean isHoliday(LocalDate date) {
        boolean isHoliday = false;
        ClassLoader classLoader = FileHelper.class.getClassLoader();
        URL xmlFile = classLoader.getResource("holidays.xml");

        if (xmlFile != null) {
            HolidayManager manager = HolidayManager.getInstance(ManagerParameters.create(xmlFile));
            Set<Holiday> holidays = manager.getHolidays(date.getYear(), "CN");
            isHoliday =  holidays.stream().anyMatch(holiday -> holiday.getDate().equals(date));
        } else {
            log.error("无法加载配置文件：holidays.xml");
        }

        return isHoliday;
    }
    public static boolean isReportHoliday(LocalDate date) {
        boolean isHoliday = false;
        ClassLoader classLoader = FileHelper.class.getClassLoader();
        URL xmlFile = classLoader.getResource("report_holidays.xml");

        if (xmlFile != null) {
            HolidayManager manager = HolidayManager.getInstance(ManagerParameters.create(xmlFile));
            Set<Holiday> holidays = manager.getHolidays(date.getYear(), "CN");
            isHoliday =  holidays.stream().anyMatch(holiday -> holiday.getDate().equals(date));
        } else {
            log.error("无法加载配置文件：report_holidays.xml");
        }

        return isHoliday;
    }

}
