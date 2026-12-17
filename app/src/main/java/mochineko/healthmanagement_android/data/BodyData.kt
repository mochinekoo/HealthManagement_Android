package mochineko.healthmanagement_android.data

import androidx.compose.ui.text.font.FontWeight
import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "body")
data class BodyData(
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    @ColumnInfo(name = "weight") val weight: Float,
    @ColumnInfo(name = "created_time") val createdTime: LocalDateTime
)
