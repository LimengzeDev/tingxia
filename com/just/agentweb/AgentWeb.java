package com.just.agentweb;

import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.webkit.WebView;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;

public final class AgentWeb {
   private static final int ACTIVITY_TAG = 0;
   private static final int FRAGMENT_TAG = 1;
   private static final String TAG = "AgentWeb";
   private Activity mActivity;
   private AgentWeb mAgentWeb;
   private AgentWebJsInterfaceCompat mAgentWebJsInterfaceCompat;
   private IAgentWebSettings mAgentWebSettings;
   private boolean mEnableIndicator;
   private EventInterceptor mEventInterceptor;
   private IEventHandler mIEventHandler;
   private IUrlLoader mIUrlLoader;
   private IVideo mIVideo;
   private IndicatorController mIndicatorController;
   private boolean mIsInterceptUnkownUrl;
   private ArrayMap<String, Object> mJavaObjects;
   private JsAccessEntrace mJsAccessEntrace;
   private JsInterfaceHolder mJsInterfaceHolder;
   private MiddlewareWebClientBase mMiddleWrareWebClientBaseHeader;
   private MiddlewareWebChromeBase mMiddlewareWebChromeBaseHeader;
   private PermissionInterceptor mPermissionInterceptor;
   private AgentWeb.SecurityType mSecurityType;
   private int mTagTarget;
   private android.webkit.WebChromeClient mTargetChromeClient;
   private int mUrlHandleWays;
   private ViewGroup mViewGroup;
   private WebChromeClient mWebChromeClient;
   private boolean mWebClientHelper;
   private WebCreator mWebCreator;
   private WebLifeCycle mWebLifeCycle;
   private WebListenerManager mWebListenerManager;
   private WebSecurityCheckLogic mWebSecurityCheckLogic;
   private WebSecurityController<WebSecurityCheckLogic> mWebSecurityController;
   private WebViewClient mWebViewClient;

   private AgentWeb(AgentWeb.AgentBuilder var1) {
      WebParentLayout var3 = null;
      this.mAgentWeb = null;
      this.mJavaObjects = new ArrayMap();
      this.mTagTarget = 0;
      this.mWebSecurityController = null;
      this.mWebSecurityCheckLogic = null;
      this.mSecurityType = AgentWeb.SecurityType.DEFAULT_CHECK;
      this.mAgentWebJsInterfaceCompat = null;
      this.mJsAccessEntrace = null;
      this.mIUrlLoader = null;
      this.mIVideo = null;
      this.mWebClientHelper = true;
      this.mIsInterceptUnkownUrl = true;
      this.mUrlHandleWays = -1;
      this.mJsInterfaceHolder = null;
      this.mTagTarget = var1.mTag;
      this.mActivity = var1.mActivity;
      this.mViewGroup = var1.mViewGroup;
      this.mIEventHandler = var1.mIEventHandler;
      this.mEnableIndicator = var1.mEnableIndicator;
      WebCreator var2;
      if (var1.mWebCreator == null) {
         var2 = this.configWebCreator(
            var1.mBaseIndicatorView, var1.mIndex, var1.mLayoutParams, var1.mIndicatorColor, var1.mHeight, var1.mWebView, var1.mWebLayout
         );
      } else {
         var2 = var1.mWebCreator;
      }

      this.mWebCreator = var2;
      this.mIndicatorController = var1.mIndicatorController;
      this.mWebChromeClient = var1.mWebChromeClient;
      this.mWebViewClient = var1.mWebViewClient;
      this.mAgentWeb = this;
      this.mAgentWebSettings = var1.mAgentWebSettings;
      if (var1.mJavaObject != null && !var1.mJavaObject.isEmpty()) {
         this.mJavaObjects.putAll(var1.mJavaObject);
         String var4 = TAG;
         StringBuilder var5 = new StringBuilder();
         var5.append("mJavaObject size:");
         var5.append(this.mJavaObjects.size());
         LogUtils.i(var4, var5.toString());
      }

      AgentWeb.PermissionInterceptorWrapper var6;
      if (var1.mPermissionInterceptor == null) {
         var6 = var3;
      } else {
         var6 = new AgentWeb.PermissionInterceptorWrapper(var1.mPermissionInterceptor);
      }

      this.mPermissionInterceptor = var6;
      this.mSecurityType = var1.mSecurityType;
      this.mIUrlLoader = new UrlLoaderImpl(this.mWebCreator.create().getWebView(), var1.mHttpHeaders);
      if (this.mWebCreator.getWebParentLayout() instanceof WebParentLayout) {
         var3 = (WebParentLayout)this.mWebCreator.getWebParentLayout();
         AbsAgentWebUIController var7;
         if (var1.mAgentWebUIController == null) {
            var7 = AgentWebUIControllerImplBase.build();
         } else {
            var7 = var1.mAgentWebUIController;
         }

         var3.bindController(var7);
         var3.setErrorLayoutRes(var1.mErrorLayout, var1.mReloadId);
         var3.setErrorView(var1.mErrorView);
      }

      this.mWebLifeCycle = new DefaultWebLifeCycleImpl(this.mWebCreator.getWebView());
      this.mWebSecurityController = new WebSecurityControllerImpl(this.mWebCreator.getWebView(), this.mAgentWeb.mJavaObjects, this.mSecurityType);
      this.mWebClientHelper = var1.mWebClientHelper;
      this.mIsInterceptUnkownUrl = var1.mIsInterceptUnkownUrl;
      if (var1.mOpenOtherPage != null) {
         this.mUrlHandleWays = var1.mOpenOtherPage.code;
      }

      this.mMiddleWrareWebClientBaseHeader = var1.mMiddlewareWebClientBaseHeader;
      this.mMiddlewareWebChromeBaseHeader = var1.mChromeMiddleWareHeader;
      this.init();
   }

   private WebCreator configWebCreator(BaseIndicatorView var1, int var2, LayoutParams var3, int var4, int var5, WebView var6, IWebLayout var7) {
      if (var1 != null && this.mEnableIndicator) {
         return new DefaultWebCreator(this.mActivity, this.mViewGroup, var3, var2, var1, var6, var7);
      } else {
         DefaultWebCreator var8;
         if (this.mEnableIndicator) {
            var8 = new DefaultWebCreator(this.mActivity, this.mViewGroup, var3, var2, var4, var5, var6, var7);
         } else {
            var8 = new DefaultWebCreator(this.mActivity, this.mViewGroup, var3, var2, var6, var7);
         }

         return var8;
      }
   }

   private void doCompat() {
      ArrayMap var1 = this.mJavaObjects;
      AgentWebJsInterfaceCompat var2 = new AgentWebJsInterfaceCompat(this, this.mActivity);
      this.mAgentWebJsInterfaceCompat = var2;
      var1.put("agentWeb", var2);
   }

   private void doSafeCheck() {
      WebSecurityCheckLogic var2 = this.mWebSecurityCheckLogic;
      Object var1 = var2;
      if (var2 == null) {
         var1 = WebSecurityLogicImpl.getInstance(this.mWebCreator.getWebViewType());
         this.mWebSecurityCheckLogic = (WebSecurityCheckLogic)var1;
      }

      this.mWebSecurityController.check((WebSecurityCheckLogic)var1);
   }

   private android.webkit.WebChromeClient getChromeClient() {
      IndicatorController var3 = this.mIndicatorController;
      StringBuilder var2 = var3;
      if (var3 == null) {
         var2 = IndicatorHandler.getInstance().inJectIndicator(this.mWebCreator.offer());
      }

      Activity var9 = this.mActivity;
      this.mIndicatorController = var2;
      IVideo var4 = this.getIVideo();
      this.mIVideo = var4;
      DefaultChromeClient var13 = new DefaultChromeClient(var9, var2, null, var4, this.mPermissionInterceptor, this.mWebCreator.getWebView());
      String var10 = TAG;
      var2 = new StringBuilder();
      var2.append("WebChromeClient:");
      var2.append(this.mWebChromeClient);
      LogUtils.i(var10, var2.toString());
      MiddlewareWebChromeBase var11 = this.mMiddlewareWebChromeBaseHeader;
      WebChromeClient var5 = this.mWebChromeClient;
      Object var8 = var11;
      if (var5 != null) {
         var5.enq(var11);
         var8 = this.mWebChromeClient;
      }

      if (var8 == null) {
         this.mTargetChromeClient = var13;
         return var13;
      } else {
         int var1 = 1;

         for (var12 = var8; ((MiddlewareWebChromeBase)var12).next() != null; var1++) {
            var12 = ((MiddlewareWebChromeBase)var12).next();
         }

         String var14 = TAG;
         StringBuilder var6 = new StringBuilder();
         var6.append("MiddlewareWebClientBase middleware count:");
         var6.append(var1);
         LogUtils.i(var14, var6.toString());
         ((MiddlewareWebChromeBase)var12).setDelegate(var13);
         this.mTargetChromeClient = (android.webkit.WebChromeClient)var8;
         return (android.webkit.WebChromeClient)var8;
      }
   }

   private IVideo getIVideo() {
      IVideo var2 = this.mIVideo;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new VideoImpl(this.mActivity, this.mWebCreator.getWebView());
      }

      return (IVideo)var1;
   }

   private EventInterceptor getInterceptor() {
      EventInterceptor var1 = this.mEventInterceptor;
      if (var1 != null) {
         return var1;
      } else {
         IVideo var2 = this.mIVideo;
         if (var2 instanceof VideoImpl) {
            var1 = (EventInterceptor)var2;
            this.mEventInterceptor = var1;
            return var1;
         } else {
            return null;
         }
      }
   }

   private android.webkit.WebViewClient getWebViewClient() {
      String var2 = TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append("getDelegate:");
      var3.append(this.mMiddleWrareWebClientBaseHeader);
      LogUtils.i(var2, var3.toString());
      DefaultWebClient var4 = DefaultWebClient.createBuilder()
         .setActivity(this.mActivity)
         .setWebClientHelper(this.mWebClientHelper)
         .setPermissionInterceptor(this.mPermissionInterceptor)
         .setWebView(this.mWebCreator.getWebView())
         .setInterceptUnkownUrl(this.mIsInterceptUnkownUrl)
         .setUrlHandleWays(this.mUrlHandleWays)
         .build();
      MiddlewareWebClientBase var8 = this.mMiddleWrareWebClientBaseHeader;
      WebViewClient var5 = this.mWebViewClient;
      Object var7 = var8;
      if (var5 != null) {
         var5.enq(var8);
         var7 = this.mWebViewClient;
      }

      if (var7 == null) {
         return var4;
      } else {
         int var1 = 1;

         for (var9 = var7; ((MiddlewareWebClientBase)var9).next() != null; var1++) {
            var9 = ((MiddlewareWebClientBase)var9).next();
         }

         String var10 = TAG;
         StringBuilder var6 = new StringBuilder();
         var6.append("MiddlewareWebClientBase middleware count:");
         var6.append(var1);
         LogUtils.i(var10, var6.toString());
         ((MiddlewareWebClientBase)var9).setDelegate(var4);
         return (android.webkit.WebViewClient)var7;
      }
   }

   private AgentWeb go(String var1) {
      this.getUrlLoader().loadUrl(var1);
      if (!TextUtils.isEmpty(var1)) {
         IndicatorController var2 = this.getIndicatorController();
         if (var2 != null && var2.offerIndicator() != null) {
            this.getIndicatorController().offerIndicator().show();
         }
      }

      return this;
   }

   private void init() {
      this.doCompat();
      this.doSafeCheck();
   }

   private AgentWeb ready() {
      AgentWebConfig.initCookiesManager(this.mActivity.getApplicationContext());
      IAgentWebSettings var3 = this.mAgentWebSettings;
      Object var2 = var3;
      if (var3 == null) {
         var2 = AbsAgentWebSettings.getInstance();
         this.mAgentWebSettings = (IAgentWebSettings)var2;
      }

      boolean var1 = var2 instanceof AbsAgentWebSettings;
      if (var1) {
         ((AbsAgentWebSettings)var2).bindAgentWeb(this);
      }

      if (this.mWebListenerManager == null && var1) {
         this.mWebListenerManager = (WebListenerManager)var2;
      }

      ((IAgentWebSettings)var2).toSetting(this.mWebCreator.getWebView());
      if (this.mJsInterfaceHolder == null) {
         this.mJsInterfaceHolder = JsInterfaceHolderImpl.getJsInterfaceHolder(this.mWebCreator, this.mSecurityType);
      }

      String var7 = TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("mJavaObjects:");
      var4.append(this.mJavaObjects.size());
      LogUtils.i(var7, var4.toString());
      ArrayMap var5 = this.mJavaObjects;
      if (var5 != null && !var5.isEmpty()) {
         this.mJsInterfaceHolder.addJavaObjects(this.mJavaObjects);
      }

      WebListenerManager var6 = this.mWebListenerManager;
      if (var6 != null) {
         var6.setDownloader(this.mWebCreator.getWebView(), null);
         this.mWebListenerManager.setWebChromeClient(this.mWebCreator.getWebView(), this.getChromeClient());
         this.mWebListenerManager.setWebViewClient(this.mWebCreator.getWebView(), this.getWebViewClient());
      }

      return this;
   }

   public static AgentWeb.AgentBuilder with(Activity var0) {
      Objects.requireNonNull(var0, "activity can not be null .");
      return new AgentWeb.AgentBuilder(var0);
   }

   public static AgentWeb.AgentBuilder with(Fragment var0) {
      FragmentActivity var1 = var0.getActivity();
      Objects.requireNonNull(var1, "activity can not be null .");
      return new AgentWeb.AgentBuilder(var1, var0);
   }

   public boolean back() {
      if (this.mIEventHandler == null) {
         this.mIEventHandler = EventHandlerImpl.getInstantce(this.mWebCreator.getWebView(), this.getInterceptor());
      }

      return this.mIEventHandler.back();
   }

   public AgentWeb clearWebCache() {
      if (this.getWebCreator().getWebView() != null) {
         AgentWebUtils.clearWebViewAllCache(this.mActivity, this.getWebCreator().getWebView());
      } else {
         AgentWebUtils.clearWebViewAllCache(this.mActivity);
      }

      return this;
   }

   public void destroy() {
      this.mWebLifeCycle.onDestroy();
   }

   Activity getActivity() {
      return this.mActivity;
   }

   public IAgentWebSettings getAgentWebSettings() {
      return this.mAgentWebSettings;
   }

   public IEventHandler getIEventHandler() {
      IEventHandler var2 = this.mIEventHandler;
      Object var1 = var2;
      if (var2 == null) {
         var1 = EventHandlerImpl.getInstantce(this.mWebCreator.getWebView(), this.getInterceptor());
         this.mIEventHandler = (IEventHandler)var1;
      }

      return (IEventHandler)var1;
   }

   public IndicatorController getIndicatorController() {
      return this.mIndicatorController;
   }

   public JsAccessEntrace getJsAccessEntrace() {
      JsAccessEntrace var2 = this.mJsAccessEntrace;
      Object var1 = var2;
      if (var2 == null) {
         var1 = JsAccessEntraceImpl.getInstance(this.mWebCreator.getWebView());
         this.mJsAccessEntrace = (JsAccessEntrace)var1;
      }

      return (JsAccessEntrace)var1;
   }

   public JsInterfaceHolder getJsInterfaceHolder() {
      return this.mJsInterfaceHolder;
   }

   public PermissionInterceptor getPermissionInterceptor() {
      return this.mPermissionInterceptor;
   }

   public IUrlLoader getUrlLoader() {
      return this.mIUrlLoader;
   }

   public WebCreator getWebCreator() {
      return this.mWebCreator;
   }

   public WebLifeCycle getWebLifeCycle() {
      return this.mWebLifeCycle;
   }

   public boolean handleKeyEvent(int var1, KeyEvent var2) {
      if (this.mIEventHandler == null) {
         this.mIEventHandler = EventHandlerImpl.getInstantce(this.mWebCreator.getWebView(), this.getInterceptor());
      }

      return this.mIEventHandler.onKeyDown(var1, var2);
   }

   public static final class AgentBuilder {
      private Activity mActivity;
      private IAgentWebSettings mAgentWebSettings;
      private AbsAgentWebUIController mAgentWebUIController;
      private BaseIndicatorView mBaseIndicatorView;
      private MiddlewareWebChromeBase mChromeMiddleWareHeader;
      private MiddlewareWebChromeBase mChromeMiddleWareTail;
      private boolean mEnableIndicator;
      private int mErrorLayout;
      private View mErrorView;
      private Fragment mFragment;
      private int mHeight;
      private HttpHeaders mHttpHeaders;
      private IEventHandler mIEventHandler;
      private int mIndex = -1;
      private int mIndicatorColor;
      private IndicatorController mIndicatorController = null;
      private boolean mIsInterceptUnkownUrl;
      private boolean mIsNeedDefaultProgress;
      private ArrayMap<String, Object> mJavaObject;
      private LayoutParams mLayoutParams;
      private MiddlewareWebClientBase mMiddlewareWebClientBaseHeader;
      private MiddlewareWebClientBase mMiddlewareWebClientBaseTail;
      private DefaultWebClient.OpenOtherPageWays mOpenOtherPage;
      private PermissionInterceptor mPermissionInterceptor;
      private int mReloadId;
      private AgentWeb.SecurityType mSecurityType;
      private int mTag;
      private ViewGroup mViewGroup;
      private WebChromeClient mWebChromeClient;
      private boolean mWebClientHelper;
      private WebCreator mWebCreator;
      private IWebLayout mWebLayout;
      private WebView mWebView;
      private WebViewClient mWebViewClient;

      public AgentBuilder(Activity var1) {
         this.mEnableIndicator = true;
         this.mLayoutParams = null;
         this.mIndicatorColor = -1;
         this.mHttpHeaders = null;
         this.mHeight = -1;
         this.mSecurityType = AgentWeb.SecurityType.DEFAULT_CHECK;
         this.mWebClientHelper = true;
         this.mWebLayout = null;
         this.mPermissionInterceptor = null;
         this.mOpenOtherPage = null;
         this.mIsInterceptUnkownUrl = true;
         this.mChromeMiddleWareHeader = null;
         this.mChromeMiddleWareTail = null;
         this.mTag = -1;
         this.mActivity = var1;
         this.mTag = 0;
      }

      public AgentBuilder(Activity var1, Fragment var2) {
         this.mEnableIndicator = true;
         this.mLayoutParams = null;
         this.mIndicatorColor = -1;
         this.mHttpHeaders = null;
         this.mHeight = -1;
         this.mSecurityType = AgentWeb.SecurityType.DEFAULT_CHECK;
         this.mWebClientHelper = true;
         this.mWebLayout = null;
         this.mPermissionInterceptor = null;
         this.mOpenOtherPage = null;
         this.mIsInterceptUnkownUrl = true;
         this.mChromeMiddleWareHeader = null;
         this.mChromeMiddleWareTail = null;
         this.mTag = -1;
         this.mActivity = var1;
         this.mFragment = var2;
         this.mTag = 1;
      }

      private void addHeader(String var1, String var2, String var3) {
         if (this.mHttpHeaders == null) {
            this.mHttpHeaders = HttpHeaders.create();
         }

         this.mHttpHeaders.additionalHttpHeader(var1, var2, var3);
      }

      private void addHeader(String var1, Map<String, String> var2) {
         if (this.mHttpHeaders == null) {
            this.mHttpHeaders = HttpHeaders.create();
         }

         this.mHttpHeaders.additionalHttpHeaders(var1, var2);
      }

      private void addJavaObject(String var1, Object var2) {
         if (this.mJavaObject == null) {
            this.mJavaObject = new ArrayMap();
         }

         this.mJavaObject.put(var1, var2);
      }

      private AgentWeb.PreAgentWeb buildAgentWeb() {
         if (this.mTag == 1) {
            Objects.requireNonNull(this.mViewGroup, "ViewGroup is null,Please check your parameters .");
         }

         return new AgentWeb.PreAgentWeb(HookManager.hookAgentWeb(new AgentWeb(this), this));
      }

      public AgentWeb.IndicatorBuilder setAgentWebParent(ViewGroup var1, int var2, LayoutParams var3) {
         this.mViewGroup = var1;
         this.mLayoutParams = var3;
         this.mIndex = var2;
         return new AgentWeb.IndicatorBuilder(this);
      }

      public AgentWeb.IndicatorBuilder setAgentWebParent(ViewGroup var1, LayoutParams var2) {
         this.mViewGroup = var1;
         this.mLayoutParams = var2;
         return new AgentWeb.IndicatorBuilder(this);
      }
   }

   public static class CommonBuilder {
      private AgentWeb.AgentBuilder mAgentBuilder;

      public CommonBuilder(AgentWeb.AgentBuilder var1) {
         this.mAgentBuilder = var1;
      }

      public AgentWeb.CommonBuilder addJavascriptInterface(String var1, Object var2) {
         this.mAgentBuilder.addJavaObject(var1, var2);
         return this;
      }

      public AgentWeb.CommonBuilder additionalHttpHeader(String var1, String var2, String var3) {
         this.mAgentBuilder.addHeader(var1, var2, var3);
         return this;
      }

      public AgentWeb.CommonBuilder additionalHttpHeader(String var1, Map<String, String> var2) {
         this.mAgentBuilder.addHeader(var1, var2);
         return this;
      }

      public AgentWeb.CommonBuilder closeWebViewClientHelper() {
         this.mAgentBuilder.mWebClientHelper = false;
         return this;
      }

      public AgentWeb.PreAgentWeb createAgentWeb() {
         return this.mAgentBuilder.buildAgentWeb();
      }

      public AgentWeb.CommonBuilder interceptUnkownUrl() {
         this.mAgentBuilder.mIsInterceptUnkownUrl = true;
         return this;
      }

      public AgentWeb.CommonBuilder isInterceptUnkownUrl(boolean var1) {
         this.mAgentBuilder.mIsInterceptUnkownUrl = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setAgentWebUIController(AgentWebUIControllerImplBase var1) {
         this.mAgentBuilder.mAgentWebUIController = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setAgentWebWebSettings(IAgentWebSettings var1) {
         this.mAgentBuilder.mAgentWebSettings = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setEventHanadler(IEventHandler var1) {
         this.mAgentBuilder.mIEventHandler = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setMainFrameErrorView(int var1, int var2) {
         this.mAgentBuilder.mErrorLayout = var1;
         this.mAgentBuilder.mReloadId = var2;
         return this;
      }

      public AgentWeb.CommonBuilder setMainFrameErrorView(View var1) {
         this.mAgentBuilder.mErrorView = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays var1) {
         this.mAgentBuilder.mOpenOtherPage = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setPermissionInterceptor(PermissionInterceptor var1) {
         this.mAgentBuilder.mPermissionInterceptor = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setSecurityType(AgentWeb.SecurityType var1) {
         this.mAgentBuilder.mSecurityType = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setWebChromeClient(WebChromeClient var1) {
         this.mAgentBuilder.mWebChromeClient = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setWebLayout(IWebLayout var1) {
         this.mAgentBuilder.mWebLayout = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setWebView(WebView var1) {
         this.mAgentBuilder.mWebView = var1;
         return this;
      }

      public AgentWeb.CommonBuilder setWebViewClient(WebViewClient var1) {
         this.mAgentBuilder.mWebViewClient = var1;
         return this;
      }

      public AgentWeb.CommonBuilder useMiddlewareWebChrome(MiddlewareWebChromeBase var1) {
         if (var1 == null) {
            return this;
         } else {
            if (this.mAgentBuilder.mChromeMiddleWareHeader == null) {
               AgentWeb.AgentBuilder var2 = this.mAgentBuilder;
               var2.mChromeMiddleWareHeader = var2.mChromeMiddleWareTail = var1;
            } else {
               this.mAgentBuilder.mChromeMiddleWareTail.enq(var1);
               this.mAgentBuilder.mChromeMiddleWareTail = var1;
            }

            return this;
         }
      }

      public AgentWeb.CommonBuilder useMiddlewareWebClient(MiddlewareWebClientBase var1) {
         if (var1 == null) {
            return this;
         } else {
            if (this.mAgentBuilder.mMiddlewareWebClientBaseHeader == null) {
               AgentWeb.AgentBuilder var2 = this.mAgentBuilder;
               var2.mMiddlewareWebClientBaseHeader = var2.mMiddlewareWebClientBaseTail = var1;
            } else {
               this.mAgentBuilder.mMiddlewareWebClientBaseTail.enq(var1);
               this.mAgentBuilder.mMiddlewareWebClientBaseTail = var1;
            }

            return this;
         }
      }
   }

   public static class IndicatorBuilder {
      private AgentWeb.AgentBuilder mAgentBuilder = null;

      public IndicatorBuilder(AgentWeb.AgentBuilder var1) {
         this.mAgentBuilder = var1;
      }

      public AgentWeb.CommonBuilder closeIndicator() {
         this.mAgentBuilder.mEnableIndicator = false;
         this.mAgentBuilder.mIndicatorColor = -1;
         this.mAgentBuilder.mHeight = -1;
         return new AgentWeb.CommonBuilder(this.mAgentBuilder);
      }

      public AgentWeb.CommonBuilder setCustomIndicator(BaseIndicatorView var1) {
         boolean var2 = true;
         AgentWeb.AgentBuilder var3;
         if (var1 != null) {
            this.mAgentBuilder.mEnableIndicator = true;
            this.mAgentBuilder.mBaseIndicatorView = var1;
            var3 = this.mAgentBuilder;
            var2 = false;
         } else {
            this.mAgentBuilder.mEnableIndicator = true;
            var3 = this.mAgentBuilder;
         }

         var3.mIsNeedDefaultProgress = var2;
         return new AgentWeb.CommonBuilder(this.mAgentBuilder);
      }

      public AgentWeb.CommonBuilder useDefaultIndicator() {
         this.mAgentBuilder.mEnableIndicator = true;
         return new AgentWeb.CommonBuilder(this.mAgentBuilder);
      }

      public AgentWeb.CommonBuilder useDefaultIndicator(int var1) {
         this.mAgentBuilder.mEnableIndicator = true;
         this.mAgentBuilder.mIndicatorColor = var1;
         return new AgentWeb.CommonBuilder(this.mAgentBuilder);
      }

      public AgentWeb.CommonBuilder useDefaultIndicator(int var1, int var2) {
         this.mAgentBuilder.mIndicatorColor = var1;
         this.mAgentBuilder.mHeight = var2;
         return new AgentWeb.CommonBuilder(this.mAgentBuilder);
      }
   }

   private static final class PermissionInterceptorWrapper implements PermissionInterceptor {
      private WeakReference<PermissionInterceptor> mWeakReference;

      private PermissionInterceptorWrapper(PermissionInterceptor var1) {
         this.mWeakReference = new WeakReference<>(var1);
      }

      @Override
      public boolean intercept(String var1, String[] var2, String var3) {
         return this.mWeakReference.get() == null ? false : this.mWeakReference.get().intercept(var1, var2, var3);
      }
   }

   public static class PreAgentWeb {
      private boolean isReady = false;
      private AgentWeb mAgentWeb;

      PreAgentWeb(AgentWeb var1) {
         this.mAgentWeb = var1;
      }

      public AgentWeb get() {
         this.ready();
         return this.mAgentWeb;
      }

      public AgentWeb go(String var1) {
         if (!this.isReady) {
            this.ready();
         }

         return this.mAgentWeb.go(var1);
      }

      public AgentWeb.PreAgentWeb ready() {
         if (!this.isReady) {
            this.mAgentWeb.ready();
            this.isReady = true;
         }

         return this;
      }
   }

   public static enum SecurityType {
      DEFAULT_CHECK,
      STRICT_CHECK;
      private static final AgentWeb.SecurityType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AgentWeb.SecurityType var1 = new AgentWeb.SecurityType();
         DEFAULT_CHECK = var1;
         AgentWeb.SecurityType var0 = new AgentWeb.SecurityType();
         STRICT_CHECK = var0;
         $VALUES = new AgentWeb.SecurityType[]{var1, var0};
      }
   }
}
