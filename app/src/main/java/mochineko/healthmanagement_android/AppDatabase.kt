package mochineko.healthmanagement_android

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import mochineko.healthmanagement_android.data.BodyData
import mochineko.healthmanagement_android.data.BodyDataDao
import mochineko.healthmanagement_android.util.DateTimeConverter

@Database(entities = [BodyData::class], version = 1)
@ColumnTypeConverters(DateTimeConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bodyDao(): BodyDataDao
}