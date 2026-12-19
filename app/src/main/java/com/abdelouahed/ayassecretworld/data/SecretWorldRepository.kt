package com.abdelouahed.ayassecretworld.data

import com.abdelouahed.ayassecretworld.model.Memory
import com.abdelouahed.ayassecretworld.model.SecretNote

object SecretWorldRepository {

    val memories = listOf(
        Memory(
            title = "Our First Meeting",
            description = "The beginning of a beautiful story.",
            date = "21 May 2026"
        ),
        Memory(
            title = "Six Months Together",
            description = "Six months of memories and moments.",
            date = "21 November 2026"
        )
    )

    val notes = listOf(
        SecretNote(
            message = "You have a special place in this little world.",
            date = "For Aya"
        )
    )
}
