package com.myhwang.bible_mbti_app

import android.os.Bundle
import androidx.core.view.WindowCompat
import io.flutter.embedding.android.FlutterActivity

class MainActivity : FlutterActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Android 15(SDK 35)+ 에서 기본 적용되는 edge-to-edge 를
        // 하위 버전에서도 동일하게 적용한다. 인셋은 Flutter 쪽(SafeArea/Scaffold)이 처리한다.
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)
    }
}
