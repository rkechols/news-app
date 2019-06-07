package ss.virovitica.factorynewskotlin.di

import dagger.Module
import dagger.Provides
import ss.virovitica.factorynewskotlin.activity.main.*

@Module
class MainModule {
    @Provides @PerActivity
    fun provideView(activity: MainActivity): IMainView = activity
    @Provides @PerActivity
    fun providePresenter(presenter: MainPresenter): IMainPresenter = presenter
    @Provides @PerActivity
    fun provideInteractor(presenter: MainInteractor): IMainInteractor = presenter
    //TODO: adapter
}