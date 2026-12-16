package android.webkit;
public class WebView {
    public WebView(Object context) {}
    public WebSettings getSettings() { return new WebSettings(); }
    public void setWebViewClient(WebViewClient client) {}
    public void loadUrl(String url) {}
    public boolean canGoBack() { return false; }
    public void goBack() {}
}
