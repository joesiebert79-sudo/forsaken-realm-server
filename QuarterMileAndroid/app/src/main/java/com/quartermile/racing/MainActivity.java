package com.quartermile.racing;

import android.app.*;import android.os.*;import android.content.*;import android.net.Uri;import android.webkit.*;import java.io.*;import java.net.*;

public final class MainActivity extends Activity {
  static final int BUILD=209; static final String MANIFEST="https://quarter-mile-updates-live.onrender.com/quarter-mile/release.json";
  WebView web;
  @Override public void onCreate(Bundle b){super.onCreate(b); web=new WebView(this); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.setWebViewClient(new WebViewClient()); web.addJavascriptInterface(new Host(this),"QuarterMileHost"); setContentView(web); web.loadUrl("file:///android_asset/index.html"); new Thread(()->checkUpdate()).start();}
  void checkUpdate(){try{HttpURLConnection c=(HttpURLConnection)new URL(MANIFEST).openConnection();c.setConnectTimeout(7000);c.setReadTimeout(7000);c.setRequestProperty("Cache-Control","no-cache"); if(c.getResponseCode()!=200)return; String s=new String(c.getInputStream().readAllBytes()); int p=s.indexOf("\"version\""); int v=Integer.parseInt(s.substring(s.indexOf(':',p)+1,s.indexOf(',',p)).trim()); if(v>BUILD) runOnUiThread(()->new AlertDialog.Builder(this).setTitle("Update available").setMessage("Quarter Mile B"+v+" is ready. Download it from the release page to install.").setPositiveButton("Open",(d,w)->startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(MANIFEST)))).setNegativeButton("Later",null).show());}catch(Exception ignored){}}
  public final class Host { final Context c; Host(Context x){c=x;} @JavascriptInterface public int getUpdateVersion(){return BUILD;} @JavascriptInterface public void setRaceOrientation(boolean x){} }
}
