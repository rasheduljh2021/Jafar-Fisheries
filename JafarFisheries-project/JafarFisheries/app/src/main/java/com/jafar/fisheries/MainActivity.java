package com.jafar.fisheries;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.widget.FrameLayout;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    WebView w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setDomStorageEnabled(true);
    w.addJavascriptInterface(new Object() {
      @JavascriptInterface public void share(String t) {
        Intent i = new Intent(Intent.ACTION_SEND); i.setType("text/plain");
        i.putExtra(Intent.EXTRA_SUBJECT, "JafarFisheries-backup.txt"); i.putExtra(Intent.EXTRA_TEXT, t);
        startActivity(Intent.createChooser(i, "Backup"));
      }
      @JavascriptInterface public void open(String u) {
        if (u.startsWith("https://")) startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u)));
      }
    }, "Android");
    w.setWebChromeClient(new WebChromeClient());
    FrameLayout f = new FrameLayout(this);
    f.setFitsSystemWindows(true);
    f.addView(w);
    setContentView(f);
    w.loadUrl("file:///android_asset/index.html");
  }
}
