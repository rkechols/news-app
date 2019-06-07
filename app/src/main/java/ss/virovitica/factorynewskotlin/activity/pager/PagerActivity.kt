package ss.virovitica.factorynewskotlin.activity.pager

import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v4.view.ViewPager
import android.view.MenuItem
import dagger.android.AndroidInjection
import kotlinx.android.synthetic.main.activity_pager.*
import ss.virovitica.factorynewskotlin.R
import ss.virovitica.factorynewskotlin.activity.main.MainActivity
import ss.virovitica.factorynewskotlin.adapter.ArticlePagerAdapter
import ss.virovitica.factorynewskotlin.model.Article
import ss.virovitica.factorynewskotlin.utility.ErrorDialogFragment
import ss.virovitica.factorynewskotlin.utility.ErrorDialogFragment.Companion.ERROR_DIALOG
import javax.inject.Inject

class PagerActivity : AppCompatActivity(), IPagerView {
    companion object {
        private const val EXTRA_ARTICLE_FOCUS_INDEX = "ss.virovitica.factorynewskotlin.activity.pager.PagerActivity.EXTRA_ARTICLE_FOCUS_INDEX"
        private const val KEY_CURRENT_ARTICLE_INDEX = "ss.virovitica.factorynewskotlin.activity.pager.PagerActivity.KEY_CURRENT_ARTICLE_INDEX"
        fun newIntent(context: Context, articleIndex: Int): Intent {
            val intent = Intent(context, PagerActivity::class.java)
            intent.putExtra(EXTRA_ARTICLE_FOCUS_INDEX, articleIndex)
            return intent
        }
    }

    override val context: Context
        get() = this
    private lateinit var mPresenter: IPagerPresenter
    private lateinit var mAdapter: ArticlePagerAdapter
    private var mStartPageIndex = -1
    private var mIsNew: Boolean = false
    private var mIsVisible: Boolean = false
    private var mProgressDialog: ProgressDialog? = null
    private var mDialogIsShown: Boolean = false

    @Inject
    fun inject(presenter: IPagerPresenter) {
        mPresenter = presenter
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        AndroidInjection.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pager)
        //set up the toolbar
        setSupportActionBar(mainToolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        //set up the pager
        articlePager.addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
            override fun onPageScrollStateChanged(i: Int) {}
            override fun onPageScrolled(i: Int, v: Float, i1: Int) {}
            override fun onPageSelected(i: Int) = mPresenter.setTitle(i)
        })
        //set up the adapter
        mAdapter = ArticlePagerAdapter(supportFragmentManager)
        articlePager.adapter = mAdapter
        //read the info from the intent of what article we want to show first
        val intent = intent
        if (intent != null) {
            mStartPageIndex = intent.getIntExtra(EXTRA_ARTICLE_FOCUS_INDEX, 0)
            intent.removeExtra(EXTRA_ARTICLE_FOCUS_INDEX)
        }
        mIsNew = true
        mPresenter.fetchArticles()
    }

    override fun onResume() {
        super.onResume()
        mIsVisible = true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            startActivity(MainActivity.newIntent(this))
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onPause() {
        mIsVisible = false
        super.onPause()
    }

    override fun onDestroy() {
        mPresenter.finish()
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        val currentArticleIndex = articlePager.currentItem
        outState.putInt(KEY_CURRENT_ARTICLE_INDEX, currentArticleIndex)
        super.onSaveInstanceState(outState)
    }

    override fun setArticles(articles: Array<Article>) {
        mAdapter.articles = articles
        mAdapter.notifyDataSetChanged()
        if (mIsNew) { //if the article was newly created from a click in the MainActivity, select the article clicked
            articlePager.currentItem = mStartPageIndex
            mIsNew = false
        }
    }

    override fun setTitle(title: String?) {
        supportActionBar?.title = title
    }

    override fun showErrorDialog() {
        val errorDialog = ErrorDialogFragment()
        errorDialog.show(supportFragmentManager, ERROR_DIALOG)
    }

    override fun showLoadingDialog() {
        if (mIsVisible) {
            mProgressDialog = ProgressDialog(this)
            mProgressDialog?.setMessage(getString(R.string.loading_message))
            mProgressDialog?.isIndeterminate = false
            mProgressDialog?.setCancelable(false)
            mProgressDialog?.show()
            mDialogIsShown = true
        }
    }

    override fun hideLoadingDialog() {
        if (mDialogIsShown) {
            mProgressDialog?.hide()
            mProgressDialog = null
        }
    }
}
