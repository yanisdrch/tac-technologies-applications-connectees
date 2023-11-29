package com.example.harrypotter

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import com.example.harrypotter.data.dao.CharacterDAO
import com.example.harrypotter.data.db.CharacterDataBase
import com.example.harrypotter.data.repository.CharacterRepository

// Classe Application (lancée en premier, cf. Manifest) et qui crée le repo, le DAO et la BDD.
// Ces derniers sont donc des Singletons.
class CharacterApplication : Application() {
    val applicationScope = CoroutineScope(SupervisorJob())
    val database: CharacterDataBase by lazy { CharacterDataBase.getDatabase(this) }
    val characterDao: CharacterDAO by lazy { database.characterDao() }
    val repository: CharacterRepository by lazy { CharacterRepository(characterDao) }
}