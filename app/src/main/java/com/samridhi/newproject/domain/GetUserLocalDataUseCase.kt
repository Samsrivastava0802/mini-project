package com.samridhi.newproject.domain

import androidx.datastore.preferences.core.Preferences
import com.samridhi.newproject.data.repositories.UserLocalRepositories
import javax.inject.Inject

class GetUserLocalDataUseCase @Inject constructor(
   private val userLocalRepositories: UserLocalRepositories
) {
    operator fun invoke(key: Preferences.Key<String>) =
        userLocalRepositories.getDataFromProto(key)
}