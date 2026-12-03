package com.notesplus.app.data

import com.notesplus.app.data.db.Provider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FavouriteFolderTest {
    @Test
    fun `round-trips through its stored form`() {
        val f = FavouriteFolder(Provider.GOOGLE_DRIVE, "1AbC-xyz_09", "Semester 2 / Physics\nLectures")
        assertEquals(f, FavouriteFolder.decode(f.encode()))
    }

    @Test
    fun `round-trips OneDrive ids and empty names`() {
        val f = FavouriteFolder(Provider.ONEDRIVE, "ABC123!456", "")
        assertEquals(f, FavouriteFolder.decode(f.encode()))
    }

    @Test
    fun `rejects garbage`() {
        assertNull(FavouriteFolder.decode(""))
        assertNull(FavouriteFolder.decode("DROPBOX\nid\nname"))
        assertNull(FavouriteFolder.decode("ONEDRIVE\n\nname"))
    }
}
