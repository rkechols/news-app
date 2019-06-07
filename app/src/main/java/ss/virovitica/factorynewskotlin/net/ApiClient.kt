package ss.virovitica.factorynewskotlin.net

import javax.inject.Singleton

@Singleton
class ApiClient {
    companion object {
        val TIMEOUT_SECONDS: Long = 10
        val BASE_URL = "https://newsapi.org/"
        private val PATH = "v1/articles"

        private val SOURCE = "source"
        private val SORT_BY = "sortBy"
        private val API_KEY = "apiKey"

        private val SOURCE_VAL = "bbc-news"
        private val SORT_BY_VAL = "top"
        private val API_KEY_VAL = "6946d0c07a1c4555a4186bfcade76398"
    }

    //TODO
}