package ss.virovitica.factorynewskotlin.activity.main

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import ss.virovitica.factorynewskotlin.R

class MainActivity : AppCompatActivity(), IMainView {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
