package com.seema.newsapp.data.mapper

import com.seema.newsapp.data.remote.dto.ArticleDto
import com.seema.newsapp.domain.model.Article

fun ArticleDto.toDomain(): Article{
    return Article(title=title.orEmpty(),
        description=description.orEmpty(),
        imageUrl = urlToImage.orEmpty())
}