package com.example.dependencyinjectionstart.example2.di

import android.content.Context
import com.example.dependencyinjectionstart.example1.DaggerNewComponent
import com.example.dependencyinjectionstart.example2.presentation.MainActivity
import dagger.BindsInstance
import dagger.Component
import dagger.Provides
import java.sql.Time
import javax.inject.Singleton

@ApplicationScope
@Component(modules = [DataModule::class, DomainModule::class])
interface ApplicationComponent {

    fun inject(activity: MainActivity)

//    @Component.Builder
//    interface Builder {
//
//        @BindsInstance
//        fun currentTime(time: Long): Builder
//
//        @BindsInstance
//        fun context(context: Context): Builder
//
//        fun build(): ApplicationComponent
//    }

    @Component.Factory
    interface Factory {

        fun create(
            @BindsInstance context: Context,
            @BindsInstance time: Long
        ): ApplicationComponent

    }
}