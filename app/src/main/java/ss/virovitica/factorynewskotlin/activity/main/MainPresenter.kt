package ss.virovitica.factorynewskotlin.activity.main

import ss.virovitica.factorynewskotlin.model.Article
import ss.virovitica.factorynewskotlin.model.ArticlesResponse
import ss.virovitica.factorynewskotlin.utility.Listener
import ss.virovitica.factorynewskotlin.utility.Refresher
import javax.inject.Inject

class MainPresenter @Inject constructor(private val view: IMainView, private val interactor: IMainInteractor,
                                        private val refresher: Refresher): IMainPresenter, Listener<Array<Article>> {
    init {refresher.mainPresenter = this}

    override fun startRefresh() = refresher.start()
    override fun fetchArticles() = interactor.fetchArticles(this as Listener<ArticlesResponse>)
    override fun unsubscribe() {
        interactor.unsubscribe()
        refresher.mainPresenter = null
    }
    override fun showLoadingDialog() = view.showLoadingDialog()
    override fun hideLoadingDialog() = view.hideLoadingDialog()

    //***Listener***//
    override fun onSuccess(result: Array<Article>) = view.setArticles(result)
    override fun onError() = view.showErrorDialog()
}