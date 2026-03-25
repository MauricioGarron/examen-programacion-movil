package com.ucb.app.fakestore.domain.repository

import com.ucb.app.fakestore.domain.model.StoreModel

interface StoreRepository {
    suspend fun getProducts(): List<StoreModel>
}