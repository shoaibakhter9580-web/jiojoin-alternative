package com.jiojoin.android
import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); val root=LinearLayout(this).apply { orientation=1; gravity=Gravity.CENTER; setPadding(28,32,28,32); setBackgroundColor(Color.rgb(246,247,251)) }; root.addView(TextView(this).apply { text="JioJoin"; textSize=30f; setTextColor(Color.rgb(24,35,58)); gravity=Gravity.CENTER }); root.addView(TextView(this).apply { text="Android preview · JioFiber/AirFiber SIP setup"; textSize=16f; gravity=Gravity.CENTER; setPadding(0,16,0,24) }); val status=TextView(this).apply { text="Connect to your Jio router, then tap below."; textSize=16f; gravity=Gravity.CENTER; setPadding(0,24,0,24) }; root.addView(status); root.addView(Button(this).apply { text="Find router"; setOnClickListener { status.text="Router discovery and SIP calling are not implemented yet." } }); root.addView(TextView(this).apply { text="This starter APK does not place or receive calls."; setPadding(0,28,0,0); gravity=Gravity.CENTER }); setContentView(root) }
}
