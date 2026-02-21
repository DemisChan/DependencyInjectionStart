package com.example.dependencyinjectionstart.example2

import android.app.Application
import com.example.dependencyinjectionstart.example2.di.DaggerApplicationComponent

class ExampleApp : Application() {

    val component by lazy {
//        DaggerApplicationComponent.builder()
//            .currentTime(System.currentTimeMillis())
//            .context(application)
//            .build()

        DaggerApplicationComponent.factory()
            .create(this, System.currentTimeMillis())
    }
}