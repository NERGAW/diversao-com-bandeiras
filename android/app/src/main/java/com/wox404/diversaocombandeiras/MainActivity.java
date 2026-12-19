package com.wox404.diversaocombandeiras;

import android.graphics.Color;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Música toca assim que o jogo abre, sem precisar tocar na tela
        getBridge().getWebView().getSettings().setMediaPlaybackRequiresUserGesture(false);
        getBridge().getWebView().setBackgroundColor(Color.parseColor("#2a0c78"));
    }
}
