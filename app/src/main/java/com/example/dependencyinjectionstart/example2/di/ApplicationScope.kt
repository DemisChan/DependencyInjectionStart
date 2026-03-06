package com.example.dependencyinjectionstart.example2.di

import javax.inject.Scope

@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class ApplicationScope
// this can be used in domain module (bindRepository) without being used in example repos.
