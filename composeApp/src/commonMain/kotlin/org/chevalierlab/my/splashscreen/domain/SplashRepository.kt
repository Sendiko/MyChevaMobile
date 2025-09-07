package org.chevalierlab.my.splashscreen.domain

import kotlinx.coroutines.flow.Flow

interface SplashRepository {
    fun getToken(): Flow<String>
}