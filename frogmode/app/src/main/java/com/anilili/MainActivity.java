package com.anilili;

import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Rational;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.EnumC6223p;
import com.anilili.MainActivity;
import com.anilili.playback.PlaybackService;
import com.frogmode.skeleton.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p008B.AbstractC0203L;
import p009B0.C0307x;
import p019C1.C0431a;
import p028D1.RunnableC0550v;
import p039E4.C0807J;
import p039E4.C0812O;
import p039E4.C0853p;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p066H4.C1447I;
import p066H4.C1453f;
import p070I0.C1525A0;
import p071I1.AbstractC1675M;
import p071I1.AbstractComponentCallbacksC1710u;
import p071I1.C1676N;
import p071I1.C1684W;
import p071I1.C1712w;
import p071I1.C1713x;
import p071I1.C1715z;
import p073I3.C1760f;
import p095L.C2770w;
import p100L4.C2880c2;
import p109M4.AbstractC3033b0;
import p109M4.C3057n0;
import p109M4.ChoreographerFrameCallbackC3031a0;
import p109M4.RunnableC3045h0;
import p109M4.ViewTreeObserverOnPreDrawListenerC3053l0;
import p117N4.EnumC3170a;
import p125O4.AbstractC3425o1;
import p140Q3.AbstractC3656a;
import p150R4.C3883f0;
import p172U1.InterfaceC4684e0;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p202X4.C5656b;
import p202X4.C5657c;
import p202X4.C5658d;
import p202X4.C5660f;
import p202X4.InterfaceC5659e;
import p202X4.InterfaceC5662h;
import p213Y6.AbstractC5779a;
import p239b5.C6349A0;
import p251d.AbstractActivityC6803m;
import p251d.AbstractC6805o;
import p251d.C6789M;
import p260e.AbstractC6919g;
import p261e0.C6928a;
import p266e7.AbstractC7056w;
import p267f.C7058a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p307j1.InterfaceC8890b;
import p307j1.InterfaceC8891c;
import p322k7.C9528m0;
import p386s1.InterfaceC10871a;
import p420w4.AbstractC11801e;
import p420w4.C11803f;
import p420w4.C11817m;
import p420w4.C11819n;
import p420w4.C11820o;
import p445z3.C12387i;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.EnumC12436d;

/* loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC6803m implements InterfaceC8890b, InterfaceC8891c {

    /* renamed from: Q */
    public static final /* synthetic */ int f26527Q = 0;

    /* renamed from: I */
    public boolean f26530I;

    /* renamed from: J */
    public boolean f26531J;

    /* renamed from: L */
    public final C5136g0 f26533L;

    /* renamed from: M */
    public final C5136g0 f26534M;

    /* renamed from: N */
    public final C5136g0 f26535N;

    /* renamed from: O */
    public final C5136g0 f26536O;

    /* renamed from: P */
    public boolean f26537P;

    /* renamed from: G */
    public final C0307x f26528G = new C0307x(6, new C1713x(this));

    /* renamed from: H */
    public final C6232y f26529H = new C6232y(this);

    /* renamed from: K */
    public boolean f26532K = true;

    public MainActivity() {
        ((C1760f) this.f27271p.f936c).m3841c("android:support:lifecycle", new C1525A0(1, this));
        final int i8 = 0;
        m12130j(new InterfaceC10871a(this) { // from class: I1.v

            /* renamed from: b */
            public final /* synthetic */ MainActivity f6089b;

            {
                this.f6089b = this;
            }

            @Override // p386s1.InterfaceC10871a
            public final void accept(Object obj) {
                switch (i8) {
                    case 0:
                        this.f6089b.f26528G.m715G();
                        break;
                    default:
                        this.f6089b.f26528G.m715G();
                        break;
                }
            }
        });
        final int i9 = 1;
        this.f27279x.add(new InterfaceC10871a(this) { // from class: I1.v

            /* renamed from: b */
            public final /* synthetic */ MainActivity f6089b;

            {
                this.f6089b = this;
            }

            @Override // p386s1.InterfaceC10871a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        this.f6089b.f26528G.m715G();
                        break;
                    default:
                        this.f6089b.f26528G.m715G();
                        break;
                }
            }
        });
        C1712w c1712w = new C1712w(this, 0);
        C7058a c7058a = this.f27269n;
        c7058a.getClass();
        AbstractActivityC6803m abstractActivityC6803m = c7058a.f28396b;
        if (abstractActivityC6803m != null) {
            c1712w.m3758a(abstractActivityC6803m);
        }
        c7058a.f28395a.add(c1712w);
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f26533L = AbstractC5157r.m8564S(bool, c5112u);
        this.f26534M = AbstractC5157r.m8564S(null, c5112u);
        this.f26535N = AbstractC5157r.m8564S(null, c5112u);
        this.f26536O = AbstractC5157r.m8564S(null, c5112u);
    }

    /* renamed from: p */
    public static boolean m11526p(AbstractC1675M abstractC1675M) {
        EnumC6223p enumC6223p = EnumC6223p.f24878o;
        boolean z8 = false;
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : abstractC1675M.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null) {
                C1713x c1713x = abstractComponentCallbacksC1710u.f6048G;
                if ((c1713x == null ? null : c1713x.f6096r) != null) {
                    z8 |= m11526p(abstractComponentCallbacksC1710u.m3749i());
                }
                C1684W c1684w = abstractComponentCallbacksC1710u.f6068a0;
                EnumC6223p enumC6223p2 = EnumC6223p.f24879p;
                if (c1684w != null && ((C6232y) c1684w.mo3697h()).f24891d.compareTo(enumC6223p2) >= 0) {
                    abstractComponentCallbacksC1710u.f6068a0.m3698i();
                    z8 = true;
                }
                if (abstractComponentCallbacksC1710u.f6067Z.f24891d.compareTo(enumC6223p2) >= 0) {
                    abstractComponentCallbacksC1710u.f6067Z.m10605m(enumC6223p);
                    z8 = true;
                }
            }
        }
        return z8;
    }

    @Override // p307j1.AbstractActivityC8895g, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC5444k.m9028h(keyEvent, "event");
        if (keyEvent.getKeyCode() != 24 && keyEvent.getKeyCode() != 25 && keyEvent.getKeyCode() != 164) {
            C6349A0 c6349a0 = C6349A0.f25652a;
            if (C6349A0.m10959a()) {
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        if (r0.equals("--dump-dumpable") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f26530I);
        printWriter.print(" mResumed=");
        printWriter.print(this.f26531J);
        printWriter.print(" mStopped=");
        printWriter.print(this.f26532K);
        if (getApplication() != null) {
            C2770w.m5034q(this).m5052j(str3, printWriter);
        }
        ((C1713x) this.f26528G.f990n).f6095q.m3662w(str, fileDescriptor, printWriter, strArr);
    }

    /* renamed from: l */
    public final void m11527l() {
        Object m7903z;
        PictureInPictureParams.Builder aspectRatio;
        PictureInPictureParams build;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 26 || !AbstractC5779a.m9574R(this)) {
            return;
        }
        boolean z8 = false;
        boolean z9 = this.f26537P && ((Boolean) ((C9528m0) C2880c2.f10288n.f40064m).getValue()).booleanValue();
        try {
            Rect rect = new Rect();
            if (getWindow().getDecorView().getGlobalVisibleRect(rect) && !rect.isEmpty()) {
                z8 = true;
            }
            AbstractC11801e.m19013b();
            aspectRatio = AbstractC11801e.m19012a().setAspectRatio(new Rational(16, 9));
            if (z8) {
                aspectRatio.setSourceRectHint(rect);
            }
            if (i8 >= 31) {
                aspectRatio.setAutoEnterEnabled(z9);
                aspectRatio.setSeamlessResizeEnabled(true);
            }
            build = aspectRatio.build();
            setPictureInPictureParams(build);
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("PictureInPicture params failed", m1988a);
        }
    }

    /* renamed from: m */
    public final String m11528m() {
        return (String) this.f26536O.getValue();
    }

    /* renamed from: n */
    public final String m11529n() {
        return (String) this.f26534M.getValue();
    }

    /* renamed from: o */
    public final void m11530o(Intent intent) {
        String dataString;
        if (intent == null || (dataString = intent.getDataString()) == null) {
            return;
        }
        C12438e c12438e = C12438e.f52436a;
        if (C12438e.m19671f(dataString)) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            c3057n0.m5415e("Auth redirect received");
            String m19669d = C12438e.m19669d(dataString);
            if (m19669d != null) {
                C12438e.m19672g(m19669d);
                C12447k c12447k = C12447k.f52458a;
                C12447k.m19684i();
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1848d();
                C0812O.m1863t();
                c0812o.m1868q(true);
                this.f26534M.setValue("more");
                c3057n0.m5415e("Auth redirect accepted");
            }
        }
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity
    public final void onActivityResult(int i8, int i9, Intent intent) {
        this.f26528G.m715G();
        super.onActivityResult(i8, i9, intent);
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC5444k.m9028h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        C3057n0 c3057n0 = C3057n0.f11008a;
        int i8 = configuration.orientation;
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        int i11 = configuration.uiMode;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "MainActivity.onConfigurationChanged orientation=", " screenDp=", "x");
        m517r.append(i10);
        m517r.append(" uiMode=");
        m517r.append(i11);
        c3057n0.m5415e(m517r.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p251d.AbstractActivityC6803m, p307j1.AbstractActivityC8895g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        C1453f m3139a;
        C3057n0 c3057n0 = C3057n0.f11008a;
        Object[] objArr = 0;
        c3057n0.m5415e("MainActivity.onCreate start savedState=" + (bundle != null));
        getWindow().setBackgroundDrawableResource(R.drawable.frogmode_launch_window);
        AbstractC6805o.m12134a(this, new C6789M(), new C6789M());
        m11531q(bundle);
        this.f26536O.setValue(getIntent().getStringExtra("frog.manga.publisherTitle"));
        AbstractC3425o1.m6110c(this);
        WeakHashMap weakHashMap = AbstractC3033b0.f10946a;
        synchronized (weakHashMap) {
            if (!weakHashMap.containsKey(this)) {
                ChoreographerFrameCallbackC3031a0 choreographerFrameCallbackC3031a0 = new ChoreographerFrameCallbackC3031a0(this);
                weakHashMap.put(this, choreographerFrameCallbackC3031a0);
                this.f37197m.mo5282a(choreographerFrameCallbackC3031a0);
            }
        }
        AbstractC7635F.m13243x(AbstractC6195S.m10579h(this), AbstractC7655P.f31476b, null, new C11803f(this, null), 2);
        String action = getIntent().getAction();
        if (action == null) {
            action = "none";
        }
        String dataString = getIntent().getDataString();
        if (dataString == null) {
            dataString = "none";
        }
        Set<String> categories = getIntent().getCategories();
        if (categories == null || (str = AbstractC1147p.m2306R0(categories, null, null, null, 0, null, null, 63)) == null) {
            str = "none";
        }
        String stringExtra = getIntent().getStringExtra("com.miruronative.extra.ROUTE");
        if (stringExtra == null) {
            stringExtra = "none";
        }
        StringBuilder m519t = AbstractC0203L.m519t("MainActivity intent action=", action, " data=", dataString, " categories=");
        m519t.append(str);
        m519t.append(" routeExtra=");
        m519t.append(stringExtra);
        c3057n0.m5415e(m519t.toString());
        Set<String> categories2 = getIntent().getCategories();
        if (categories2 == null) {
            categories2 = C1120B.f3914m;
        }
        if (categories2.contains("android.intent.category.LEANBACK_LAUNCHER")) {
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5156b0();
        }
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "getDecorView(...)");
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        decorView.post(new RunnableC0550v(5, decorView));
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: M4.g0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j8) {
                C3057n0.m5402f(C3057n0.f11008a, "render", "first.choreographer_frame", AbstractC1125G.m2226e0(new C0911j("label", "MainActivity"), new C0911j("elapsedMs", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime))), 8);
            }
        });
        decorView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC3053l0(atomicBoolean, decorView, elapsedRealtime));
        decorView.postDelayed(new RunnableC3045h0(atomicBoolean, objArr == true ? 1 : 0, decorView), 5000L);
        boolean booleanExtra = getIntent().getBooleanExtra("com.anilili.extra.PROFILE_SWITCHED", false);
        this.f26534M.setValue(getIntent().getStringExtra("com.miruronative.extra.ROUTE"));
        if (bundle == null) {
            m11537w(getIntent());
        }
        if (bundle == null) {
            C6349A0 c6349a0 = C6349A0.f25652a;
            C6349A0.m10961c();
        }
        if (bundle == null && !booleanExtra && m11529n() == null) {
            C1447I c1447i = C1447I.f5064a;
            if (((List) ((C9528m0) C1447I.m3142d().f40064m).getValue()).size() > 1 || ((m3139a = C1447I.m3139a()) != null && m3139a.m3152b())) {
                C6349A0 c6349a02 = C6349A0.f25652a;
                C6349A0.m10963e(true);
            }
        }
        String m11529n = m11529n();
        if (m11529n == null) {
            m11529n = "none";
        }
        c3057n0.m5415e("MainActivity pendingRoute=".concat(m11529n));
        getIntent();
        m11530o(getIntent());
        boolean z8 = (!booleanExtra && m11529n() == null && ((InterfaceC5662h) this.f26535N.getValue()) == null && m11528m() == null) ? false : true;
        c3057n0.m5415e("MainActivity.setContent start");
        AbstractC6919g.m12215a(this, new C6928a(new C3883f0(this, z8, 7), true, -1671246257));
        c3057n0.m5415e("MainActivity.setContent complete");
        getWindow().getDecorView().post(new RunnableC0550v(11, this));
        AbstractC7635F.m13243x(AbstractC6195S.m10579h(this), null, null, new C11817m(this, null), 3);
        AbstractC7635F.m13243x(AbstractC6195S.m10579h(this), null, null, new C11819n(this, null), 3);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        C1715z c1715z = (C1715z) ((C1713x) this.f26528G.f990n).f6095q.f5876f.onCreateView(view, str, context, attributeSet);
        return c1715z == null ? super.onCreateView(view, str, context, attributeSet) : c1715z;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        m11532r();
        C3057n0.f11008a.m5415e("MainActivity.onDestroy finishing=" + isFinishing() + " changingConfigurations=" + isChangingConfigurations());
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        if (i8 == 6) {
            return ((C1713x) this.f26528G.f990n).f6095q.m3649j();
        }
        return false;
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC5444k.m9028h(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        this.f26536O.setValue(intent.getStringExtra("frog.manga.publisherTitle"));
        this.f26534M.setValue(intent.getStringExtra("com.miruronative.extra.ROUTE"));
        m11537w(intent);
        Set<String> categories = intent.getCategories();
        if (categories == null) {
            categories = C1120B.f3914m;
        }
        if (categories.contains("android.intent.category.LEANBACK_LAUNCHER")) {
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5156b0();
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        String m11529n = m11529n();
        if (m11529n == null) {
            m11529n = "none";
        }
        String action = intent.getAction();
        if (action == null) {
            action = "none";
        }
        String dataString = intent.getDataString();
        String str = dataString != null ? dataString : "none";
        StringBuilder m519t = AbstractC0203L.m519t("MainActivity.onNewIntent pendingRoute=", m11529n, " action=", action, " data=");
        m519t.append(str);
        c3057n0.m5415e(m519t.toString());
        m11530o(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        m11533s();
        C3057n0.f11008a.m5415e("MainActivity.onPause");
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z8, Configuration configuration) {
        AbstractC5444k.m9028h(configuration, "newConfig");
        super.onPictureInPictureModeChanged(z8, configuration);
        this.f26533L.setValue(Boolean.valueOf(z8));
        C3057n0.f11008a.m5415e("PictureInPicture changed active=" + z8);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f26529H.m10603k(EnumC6222o.ON_RESUME);
        C1676N c1676n = ((C1713x) this.f26528G.f990n).f6095q;
        c1676n.f5862H = false;
        c1676n.f5863I = false;
        c1676n.f5869O.f5913g = false;
        c1676n.m3660u(7);
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity, p307j1.InterfaceC8890b
    public final void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        this.f26528G.m715G();
        super.onRequestPermissionsResult(i8, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        m11534t();
        C3057n0.f11008a.m5415e("MainActivity.onResume");
        AbstractC7635F.m13243x(AbstractC6195S.m10579h(this), AbstractC7655P.f31476b, null, new C11820o(this, null), 2);
    }

    @Override // android.app.Activity
    public final void onStart() {
        m11535u();
        C3057n0 c3057n0 = C3057n0.f11008a;
        c3057n0.m5415e("MainActivity.onStart");
        C0431a c0431a = PlaybackService.f26556M;
        PlaybackService.f26568Y = false;
        InterfaceC4684e0 interfaceC4684e0 = PlaybackService.f26566W;
        if (interfaceC4684e0 != null && PlaybackService.f26562S && PlaybackService.f26569Z.compareAndSet(true, false)) {
            c3057n0.m5415e("PlaybackService resuming foreground live broadcast");
            interfaceC4684e0.mo5712h();
        }
        C0812O.f2913a.m1868q(false);
        C0853p c0853p = C0853p.f3034a;
        C0853p.m1913m();
        EnumC12436d.f52427n.getClass();
        EnumC12436d m19628b = C12387i.m19628b();
        if (m19628b != null && ((Boolean) ((C9528m0) C2880c2.f10339x.f40064m).getValue()).booleanValue()) {
            List m2326l1 = AbstractC1147p.m2326l1(C0812O.f2930r, 40);
            if (m2326l1.isEmpty()) {
                return;
            }
            AbstractC7635F.m13243x(C0812O.f2917e, null, null, new C0807J(m19628b, m2326l1, null), 3);
        }
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f26528G.m715G();
    }

    @Override // android.app.Activity
    public final void onStop() {
        m11536v();
        C3057n0 c3057n0 = C3057n0.f11008a;
        c3057n0.m5415e("MainActivity.onStop");
        C0431a c0431a = PlaybackService.f26556M;
        c3057n0.m5415e("PlaybackService.pauseActivePlayback");
        InterfaceC4684e0 interfaceC4684e0 = PlaybackService.f26566W;
        if (interfaceC4684e0 == null) {
            return;
        }
        if (interfaceC4684e0.mo5703c0().f18376a == 1) {
            c3057n0.m5415e("PlaybackService.pauseActivePlayback skipped remote route");
            return;
        }
        if (interfaceC4684e0.mo5653D()) {
            PlaybackService.f26569Z.set(true);
        }
        interfaceC4684e0.mo5716j();
        PlaybackService.f26568Y = true;
    }

    @Override // p251d.AbstractActivityC6803m, android.app.Activity
    public final void onUserLeaveHint() {
        Object m7903z;
        PictureInPictureParams.Builder aspectRatio;
        PictureInPictureParams build;
        boolean enterPictureInPictureMode;
        super.onUserLeaveHint();
        int i8 = Build.VERSION.SDK_INT;
        if (26 > i8 || i8 >= 31 || !this.f26537P || ((Boolean) this.f26533L.getValue()).booleanValue()) {
            return;
        }
        if (!((Boolean) ((C9528m0) C2880c2.f10288n.f40064m).getValue()).booleanValue()) {
            C3057n0.f11008a.m5415e("PictureInPicture declined by setting");
            return;
        }
        if (i8 < 26 || !AbstractC5779a.m9574R(this)) {
            return;
        }
        try {
            AbstractC11801e.m19013b();
            aspectRatio = AbstractC11801e.m19012a().setAspectRatio(new Rational(16, 9));
            build = aspectRatio.build();
            enterPictureInPictureMode = enterPictureInPictureMode(build);
            m7903z = Boolean.valueOf(enterPictureInPictureMode);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            boolean booleanValue = ((Boolean) m7903z).booleanValue();
            C3057n0.f11008a.m5415e("PictureInPicture manual enter accepted=" + booleanValue);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("PictureInPicture enter failed", m1988a);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        C3057n0.f11008a.m5415e("MainActivity.onWindowFocusChanged hasFocus=" + z8 + " decorShown=" + getWindow().getDecorView().isShown() + " size=" + getWindow().getDecorView().getWidth() + "x" + getWindow().getDecorView().getHeight());
    }

    /* renamed from: q */
    public final void m11531q(Bundle bundle) {
        super.onCreate(bundle);
        this.f26529H.m10603k(EnumC6222o.ON_CREATE);
        C1676N c1676n = ((C1713x) this.f26528G.f990n).f6095q;
        c1676n.f5862H = false;
        c1676n.f5863I = false;
        c1676n.f5869O.f5913g = false;
        c1676n.m3660u(1);
    }

    /* renamed from: r */
    public final void m11532r() {
        super.onDestroy();
        ((C1713x) this.f26528G.f990n).f6095q.m3651l();
        this.f26529H.m10603k(EnumC6222o.ON_DESTROY);
    }

    /* renamed from: s */
    public final void m11533s() {
        super.onPause();
        this.f26531J = false;
        ((C1713x) this.f26528G.f990n).f6095q.m3660u(5);
        this.f26529H.m10603k(EnumC6222o.ON_PAUSE);
    }

    /* renamed from: t */
    public final void m11534t() {
        C0307x c0307x = this.f26528G;
        c0307x.m715G();
        super.onResume();
        this.f26531J = true;
        ((C1713x) c0307x.f990n).f6095q.m3615A(true);
    }

    /* renamed from: u */
    public final void m11535u() {
        C0307x c0307x = this.f26528G;
        c0307x.m715G();
        super.onStart();
        this.f26532K = false;
        boolean z8 = this.f26530I;
        C1713x c1713x = (C1713x) c0307x.f990n;
        if (!z8) {
            this.f26530I = true;
            C1676N c1676n = c1713x.f6095q;
            c1676n.f5862H = false;
            c1676n.f5863I = false;
            c1676n.f5869O.f5913g = false;
            c1676n.m3660u(4);
        }
        c1713x.f6095q.m3615A(true);
        this.f26529H.m10603k(EnumC6222o.ON_START);
        C1676N c1676n2 = c1713x.f6095q;
        c1676n2.f5862H = false;
        c1676n2.f5863I = false;
        c1676n2.f5869O.f5913g = false;
        c1676n2.m3660u(5);
    }

    /* renamed from: v */
    public final void m11536v() {
        C0307x c0307x;
        super.onStop();
        this.f26532K = true;
        do {
            c0307x = this.f26528G;
        } while (m11526p(((C1713x) c0307x.f990n).f6095q));
        C1676N c1676n = ((C1713x) c0307x.f990n).f6095q;
        c1676n.f5863I = true;
        c1676n.f5869O.f5913g = true;
        c1676n.m3660u(4);
        this.f26529H.m10603k(EnumC6222o.ON_STOP);
    }

    /* renamed from: w */
    public final void m11537w(Intent intent) {
        String dataString;
        String m5556e;
        if (intent == null || (dataString = intent.getDataString()) == null) {
            return;
        }
        Uri data = intent.getData();
        if (AbstractC7056w.m12384B0(data != null ? data.getScheme() : null, "anilili", true) && (intent.getFlags() & 1048576) == 0) {
            InterfaceC5659e m9453a = C5656b.m9453a(dataString);
            if (!(m9453a instanceof C5657c)) {
                if (!(m9453a instanceof C5658d)) {
                    throw new C0907f();
                }
                m5556e = AbstractC3656a.m6791P(EnumC3170a.f11403W0, new Object[0], ((C5658d) m9453a).m9456a(), null, null, 12).m5556e(null);
                Toast.makeText(this, m5556e, 1).show();
                return;
            }
            C5657c c5657c = (C5657c) m9453a;
            InterfaceC5662h m9455a = c5657c.m9455a();
            String mo9451a = (m9455a instanceof C5660f ? (C5660f) m9455a : null) != null ? "anilili://search" : c5657c.m9455a().mo9451a();
            C3057n0.f11008a.m5415e("Link received " + mo9451a);
            this.f26535N.setValue(c5657c.m9455a());
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        C1715z c1715z = (C1715z) ((C1713x) this.f26528G.f990n).f6095q.f5876f.onCreateView(null, str, context, attributeSet);
        return c1715z == null ? super.onCreateView(str, context, attributeSet) : c1715z;
    }
}
