package mochineko.healthmanagement_android.util

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room3.ColumnTypeConverter
import java.time.LocalDateTime

object DateTimeConverter {

    @ColumnTypeConverter
    fun fromDateTime(value: LocalDateTime): String {
        return value.toString()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    @ColumnTypeConverter
    fun toDateTime(value: String): LocalDateTime {
        return LocalDateTime.parse(value)
    }
}