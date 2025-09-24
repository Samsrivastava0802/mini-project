package com.samridhi.newproject.domain

import androidx.datastore.preferences.core.Preferences
import com.samridhi.newproject.data.repositories.UserLocalRepositories
import javax.inject.Inject

class SaveLocalUserDataUseCase @Inject constructor(
    private val userLocalRepositories: UserLocalRepositories
) {
    suspend operator fun invoke(data: String, key: Preferences.Key<String>) =
        userLocalRepositories.saveDataToProto(data, key)
}