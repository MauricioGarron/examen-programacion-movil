package com.ucb.app.fakestore.data.mapper

import com.ucb.app.fakestore.data.dto.StoreDto
import com.ucb.app.fakestore.domain.model.RatingModel
import com.ucb.app.fakestore.domain.model.StoreModel

fun StoreDto.toDomain(): StoreModel {
    return StoreModel(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = RatingModel(
            rate = rating.rate,
            count = rating.count
        )
    )
}