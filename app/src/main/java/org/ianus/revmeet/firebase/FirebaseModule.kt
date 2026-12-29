package org.ianus.revmeet.firebase

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.ianus.revmeet.firebase.auth.AuthRepository
import org.ianus.revmeet.firebase.database.FirestoreRepository
import org.ianus.revmeet.firebase.services.AuthService
import org.ianus.revmeet.firebase.services.FirestoreService


@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    fun provideFirebaseAuth(): FirebaseAuth = Firebase.auth

    @Provides
    fun provideAuthRepository(auth: FirebaseAuth):
            AuthService = AuthRepository(firebaseAuth = auth)

    @Provides
    fun provideFirebaseFirestore(): FirebaseFirestore = Firebase.firestore

    @Provides
    fun provideFirestoreService(
        auth: AuthService,
        firestore: FirebaseFirestore
    ): FirestoreService = FirestoreRepository(auth, firestore)
}
