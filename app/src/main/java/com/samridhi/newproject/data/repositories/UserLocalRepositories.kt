package com.samridhi.newproject.data.repositories

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserLocalRepositories @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {

    companion object {
        val USER_ID = stringPreferencesKey("userId")
    }
    suspend fun saveDataToProto(
        data : String,
        key: Preferences.Key<String>
    ){
       dataStore.edit {
           it[key] = data
       }
    }

    fun getDataFromProto(key: Preferences.Key<String>) =
        dataStore.data.map {
            it[key] ?: ""
        }
}