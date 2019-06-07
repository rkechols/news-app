package ss.virovitica.factorynewskotlin.activity.pager

import ss.virovitica.factorynewskotlin.model.Article
import ss.virovitica.factorynewskotlin.utility.IInteractor
import ss.virovitica.factorynewskotlin.utility.Listener

interface IPagerInteractor: IInteractor {
    fun fetchArticles(listener: Listener<Array<Article>>)
}