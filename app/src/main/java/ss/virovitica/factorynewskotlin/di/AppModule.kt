package ss.virovitica.factorynewskotlin.di

import dagger.Module
import dagger.Provides
import ss.virovitica.factorynewskotlin.NewsApp
import javax.inject.Singleton

@Module
class AppModule(private val mNewsApp: NewsApp) {
    @Provides @Singleton
    internal fun provideNewsApp(): NewsApp = mNewsApp
    @Provides @Singleton
    internal fun provideMainModule(): MainModule = MainModule()
    @Provides @Singleton
    internal fun providePagerModule(): PagerModule = PagerModule()
    //TODO: database
}