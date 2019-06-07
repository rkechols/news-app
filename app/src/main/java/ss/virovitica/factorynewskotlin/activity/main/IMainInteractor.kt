package ss.virovitica.factorynewskotlin.activity.main

import ss.virovitica.factorynewskotlin.model.ArticlesResponse
import ss.virovitica.factorynewskotlin.utility.IInteractor
import ss.virovitica.factorynewskotlin.utility.Listener

interface IMainInteractor: IInteractor {
    fun fetchArticles(listener: Listener<ArticlesResponse>)
    fun unsubscribe()
}