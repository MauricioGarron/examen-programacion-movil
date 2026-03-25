package com.ucb.app.fakestore.domain.usecase

import com.ucb.app.fakestore.domain.model.StoreModel
import com.ucb.app.fakestore.domain.repository.StoreRepository

class GetStoreProductsUseCase(
    private val repository: StoreRepository
) {
    suspend operator fun invoke(): List<StoreModel> {
        return repository.getProducts()
    }
}