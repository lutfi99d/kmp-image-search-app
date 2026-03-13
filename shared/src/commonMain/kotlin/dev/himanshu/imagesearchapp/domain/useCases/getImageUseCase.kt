package dev.himanshu.imagesearchapp.domain.useCases

import dev.himanshu.imagesearchapp.domain.repository.ImageRepository

class GetImageUseCase(private val imageRepository: ImageRepository) {
    suspend operator fun invoke(q: String)=imageRepository.getImages(q)
}