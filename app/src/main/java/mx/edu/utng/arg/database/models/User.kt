/*package mx.edu.utng.arg.database.models

import android.os.Parcelable
import androidx.versionedparcelable.VersionedParcelize

@VersionedParcelize
data class User(
    // Asigna valores por defecto (ej. String vacío) a todas las propiedades. <-- ESTO CAUSA EL ERROR
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val token: String? = null // Este ya es opcional (valor por defecto es null) <-- ESTO TAMBIÉN CAUSA EL ERROR
) : Parcelable*/