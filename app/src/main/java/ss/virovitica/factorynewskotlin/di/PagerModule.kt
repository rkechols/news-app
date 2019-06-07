package ss.virovitica.factorynewskotlin.di

import dagger.Module
import dagger.Provides
import ss.virovitica.factorynewskotlin.activity.pager.*

@Module
class PagerModule {
    @Provides @PerActivity
    fun provideView(activity: PagerActivity): IPagerView = activity
    @Provides @PerActivity
    fun providePresenter(presenter: PagerPresenter): IPagerPresenter = presenter
    @Provides @PerActivity
    fun provideInteractor(presenter: PagerInteractor): IPagerInteractor = presenter
}