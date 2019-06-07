package ss.virovitica.factorynewskotlin.activity.pager

import ss.virovitica.factorynewskotlin.model.Article
import ss.virovitica.factorynewskotlin.model.getArticles
import ss.virovitica.factorynewskotlin.utility.Listener
import javax.inject.Inject

class PagerInteractor @Inject constructor() : IPagerInteractor {
    override fun fetchArticles(listener: Listener<Array<Article>>) {
        val articles = getArticles()
        if(articles.isEmpty()) listener.onError()
        else listener.onSuccess(articles)
    }
}