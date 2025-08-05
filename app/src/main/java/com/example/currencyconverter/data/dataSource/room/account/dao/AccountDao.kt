package com.example.currencyconverter.data.dataSource.room.account.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.example.currencyconverter.data.dataSource.room.account.dbo.AccountDbo
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg accounts: AccountDbo)

    @Query("SELECT * FROM accounts")
    suspend fun getAll(): List<AccountDbo>

    @Query("SELECT * FROM accounts")
    fun getAllAsFlow(): Flow<List<AccountDbo>>

    @Query("SELECT * FROM accounts WHERE currency_code = :currencyCode")
    suspend fun getAccountByCurrency(currencyCode: String): AccountDbo?

    @Query("SELECT currency_code FROM accounts WHERE amount > 0")
    suspend fun getAvailableCurrencies(): List<String>

    @Upsert
    suspend fun upsertAccount(account: AccountDbo)

    suspend fun addAccountByCurrency(currencyCode: String, amount: Double) {
        val existingAccount = getAccountByCurrency(currencyCode)
        if (existingAccount == null) {
            upsertAccount(AccountDbo(code = currencyCode, amount = amount))
        } else {
            upsertAccount(existingAccount.copy(amount = existingAccount.amount + amount))
        }
    }

    @Query("""
        UPDATE accounts 
        SET amount = amount - :amount 
        WHERE currency_code = :currencyCode 
        AND amount >= :amount
    """)
    suspend fun subtractFromAccountIfEnough(currencyCode: String, amount: Double): Int

    suspend fun safeSubtract(currencyCode: String, amount: Double): Boolean {
        return subtractFromAccountIfEnough(currencyCode, amount) > 0
    }

}