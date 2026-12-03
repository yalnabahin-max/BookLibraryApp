package com.example.tasky.data.local.converters;

import androidx.room.TypeConverter;
import com.example.tasky.data.local.model.Category;
import java.util.Date;

public class Converters {

    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static Category fromString(String value) {
        return value == null ? Category.OTHER : Category.valueOf(value);
    }

    @TypeConverter
    public static String categoryToString(Category category) {
        return category == null ? Category.OTHER.name() : category.name();
    }
}