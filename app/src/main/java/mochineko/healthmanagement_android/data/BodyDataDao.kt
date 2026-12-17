package mochineko.healthmanagement_android.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface BodyDataDao {

    @Query("SELECT * FROM body")
    suspend fun getAll(): List<BodyData>

    @Query("SELECT * FROM body WHERE uid IN (:bodyIds)")
    suspend fun loadAllByIds(bodyIds: IntArray): List<BodyData>

    @Insert
    suspend fun insertAll(vararg bodyDataDao: BodyData)

    @Delete
    suspend fun delete(user: BodyData)
}