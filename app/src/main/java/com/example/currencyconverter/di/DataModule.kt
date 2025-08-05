package com.example.currencyconverter.di

import android.content.Context
import androidx.room.Room
import com.example.currencyconverter.data.dataSource.remote.service.RatesService
import com.example.currencyconverter.data.dataSource.remote.serviceImpl.RemoteRatesServiceImpl
import com.example.currencyconverter.data.dataSource.repository.AccountRepositoryImpl
import com.example.currencyconverter.data.dataSource.repository.RateRepositoryImpl
import com.example.currencyconverter.data.dataSource.repository.TransactionRepositoryImpl
import com.example.currencyconverter.data.dataSource.room.ConverterDatabase
import com.example.currencyconverter.data.dataSource.room.Migrations.MIGRATION_1_2
import com.example.currencyconverter.data.dataSource.room.account.dao.AccountDao
import com.example.currencyconverter.data.dataSource.room.transaction.dao.TransactionDao
import com.example.currencyconverter.domain.repository.AccountRepository
import com.example.currencyconverter.domain.repository.RateRepository
import com.example.currencyconverter.domain.repository.TransactionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.io.FileOutputStream

@Module
@InstallIn(SingletonComponent::class)
class DataModule {

    @Provides
    fun provideRateRepository(
        accountDao: AccountDao,
        ratesService: RatesService
    ): RateRepository {
        return RateRepositoryImpl(accountDao, ratesService)
    }

    @Provides
    fun provideRateService(): RatesService {
        return RemoteRatesServiceImpl()
    }

    @Provides
    fun provideAccountRepository(
        accountDao: AccountDao,
        rateRepository: RateRepository
    ): AccountRepository {
        return AccountRepositoryImpl(accountDao, rateRepository)
    }

    @Provides
    fun provideTransactionRepository(
        transactionDao: TransactionDao
    ) : TransactionRepository {
        return TransactionRepositoryImpl(transactionDao)
    }

    @Provides
    fun provideAccountDao(database: ConverterDatabase): AccountDao {
        return database.accountDao()
    }

    @Provides
    fun provideTransactionDao(database: ConverterDatabase): TransactionDao {
        return database.transactionDao()
    }

    @Provides
    fun provideConverterDatabase(@ApplicationContext context: Context): ConverterDatabase {
        val databaseName = "converter.db"
        val databaseFile = context.getDatabasePath(databaseName)

        if (!databaseFile.exists()) {
            context.assets.open("databases/$databaseName").use { input ->
                databaseFile.parentFile?.mkdirs()
                FileOutputStream(databaseFile).use { output ->
                    input.copyTo(output)
                }
            }
        }

        return Room.databaseBuilder(
            context,
            ConverterDatabase::class.java,
            databaseName
        ).addMigrations(MIGRATION_1_2).build()
    }

}