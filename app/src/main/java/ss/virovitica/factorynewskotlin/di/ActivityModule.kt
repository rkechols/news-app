package ss.virovitica.factorynewskotlin.di

import dagger.Module
import dagger.android.ContributesAndroidInjector
import ss.virovitica.factorynewskotlin.activity.main.MainActivity
import ss.virovitica.factorynewskotlin.activity.pager.PagerActivity

@Module
abstract class ActivityModule {
    @PerActivity
    @ContributesAndroidInjector(modules = [MainModule::class])
    internal abstract fun contributeMainActivity(): MainActivity

    @PerActivity
    @ContributesAndroidInjector(modules = [PagerModule::class])
    internal abstract fun contributePagerActivity(): PagerActivity
}