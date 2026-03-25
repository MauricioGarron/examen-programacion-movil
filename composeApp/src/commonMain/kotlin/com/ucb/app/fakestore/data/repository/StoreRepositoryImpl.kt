package com.ucb.app.fakestore.data.repository

import com.ucb.app.fakestore.data.mapper.toDomain
import com.ucb.app.fakestore.data.service.FakeStoreApi
import com.ucb.app.fakestore.domain.model.StoreModel
import com.ucb.app.fakestore.domain.repository.StoreRepository

class StoreRepositoryImpl(
    private val api: FakeStoreApi
) : StoreRepository {

    override suspend fun getProducts(): List<StoreModel> {
        return api.getProducts().map { it.toDomain() }
    }
}