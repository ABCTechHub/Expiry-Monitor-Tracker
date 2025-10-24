package com.abctech.expirymonitor.di


import com.abctech.expirymonitor.data.datastore.LocalNotificationPreferences
import com.abctech.expirymonitor.data.localData.AppDatabase
import com.abctech.expirymonitor.repository.ItemRepository
import com.abctech.expirymonitor.viewmodel.ItemViewModel
import com.abctech.expirymonitor.viewmodel.LocalNotificationPrefsViewModel
import com.abctech.expirymonitor.viewmodel.NotificationViewModel
import org.koin.dsl.module
import org.koin.androidx.viewmodel.dsl.viewModel


val appModule = module {
//  Define ViewModel injection

    viewModel { NotificationViewModel() }



    single { LocalNotificationPreferences(get()) }
    viewModel { LocalNotificationPrefsViewModel(get()) }

single{ AppDatabase.getDatabase(get()).itemDao() }
    single { ItemRepository(get()) }
    viewModel { ItemViewModel(get()) }



}