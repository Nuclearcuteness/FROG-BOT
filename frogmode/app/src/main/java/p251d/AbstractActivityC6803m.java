package p251d;

import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC6190M;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6202Z;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.FragmentC6192O;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import com.frogmode.skeleton.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p009B0.C0287d;
import p041E6.C0916o;
import p070I0.C1525A0;
import p071I1.C1667E;
import p071I1.C1712w;
import p073I3.C1756b;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p100L4.C2792A;
import p106M1.AbstractC2997b;
import p106M1.C2998c;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p247c4.C6491A;
import p267f.C7058a;
import p276g.InterfaceC7338i;
import p307j1.AbstractActivityC8895g;
import p307j1.C8896h;
import p307j1.C8909u;
import p386s1.InterfaceC10871a;
import p442z0.AbstractC12295c;

/* renamed from: d.m */
/* loaded from: classes.dex */
public abstract class AbstractActivityC6803m extends AbstractActivityC8895g implements InterfaceC6210d0, InterfaceC6217j, InterfaceC1761g, InterfaceC6788L, InterfaceC7338i {

    /* renamed from: F */
    public static final /* synthetic */ int f27263F = 0;

    /* renamed from: A */
    public final CopyOnWriteArrayList f27264A;

    /* renamed from: B */
    public boolean f27265B;

    /* renamed from: C */
    public boolean f27266C;

    /* renamed from: D */
    public final C0916o f27267D;

    /* renamed from: E */
    public final C0916o f27268E;

    /* renamed from: n */
    public final C7058a f27269n;

    /* renamed from: o */
    public final C6491A f27270o;

    /* renamed from: p */
    public final C0287d f27271p;

    /* renamed from: q */
    public C6208c0 f27272q;

    /* renamed from: r */
    public final ViewTreeObserverOnDrawListenerC6799i f27273r;

    /* renamed from: s */
    public final C0916o f27274s;

    /* renamed from: t */
    public final AtomicInteger f27275t;

    /* renamed from: u */
    public final C6801k f27276u;

    /* renamed from: v */
    public final CopyOnWriteArrayList f27277v;

    /* renamed from: w */
    public final CopyOnWriteArrayList f27278w;

    /* renamed from: x */
    public final CopyOnWriteArrayList f27279x;

    /* renamed from: y */
    public final CopyOnWriteArrayList f27280y;

    /* renamed from: z */
    public final CopyOnWriteArrayList f27281z;

    public AbstractActivityC6803m() {
        C7058a c7058a = new C7058a();
        this.f27269n = c7058a;
        this.f27270o = new C6491A(new RunnableC6794d(this, 0));
        C0287d c0287d = new C0287d(this);
        this.f27271p = c0287d;
        this.f27273r = new ViewTreeObserverOnDrawListenerC6799i(this);
        this.f27274s = AbstractC12295c.m19507B(new C6802l(this, 1));
        this.f27275t = new AtomicInteger();
        this.f27276u = new C6801k(this);
        this.f27277v = new CopyOnWriteArrayList();
        this.f27278w = new CopyOnWriteArrayList();
        this.f27279x = new CopyOnWriteArrayList();
        this.f27280y = new CopyOnWriteArrayList();
        this.f27281z = new CopyOnWriteArrayList();
        this.f27264A = new CopyOnWriteArrayList();
        C6232y c6232y = this.f37197m;
        if (c6232y == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        final int i8 = 0;
        c6232y.mo5282a(new InterfaceC6228u(this) { // from class: d.e

            /* renamed from: n */
            public final /* synthetic */ AbstractActivityC6803m f27240n;

            {
                this.f27240n = this;
            }

            @Override // androidx.lifecycle.InterfaceC6228u
            /* renamed from: i */
            public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
                Window window;
                View peekDecorView;
                switch (i8) {
                    case 0:
                        AbstractActivityC6803m abstractActivityC6803m = this.f27240n;
                        if (enumC6222o == EnumC6222o.ON_STOP && (window = abstractActivityC6803m.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                            peekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        AbstractActivityC6803m abstractActivityC6803m2 = this.f27240n;
                        if (enumC6222o == EnumC6222o.ON_DESTROY) {
                            abstractActivityC6803m2.f27269n.f28396b = null;
                            if (!abstractActivityC6803m2.isChangingConfigurations()) {
                                abstractActivityC6803m2.mo3696g().m10594a();
                            }
                            ViewTreeObserverOnDrawListenerC6799i viewTreeObserverOnDrawListenerC6799i = abstractActivityC6803m2.f27273r;
                            AbstractActivityC6803m abstractActivityC6803m3 = viewTreeObserverOnDrawListenerC6799i.f27248p;
                            abstractActivityC6803m3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC6799i);
                            abstractActivityC6803m3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC6799i);
                            break;
                        }
                        break;
                }
            }
        });
        final int i9 = 1;
        this.f37197m.mo5282a(new InterfaceC6228u(this) { // from class: d.e

            /* renamed from: n */
            public final /* synthetic */ AbstractActivityC6803m f27240n;

            {
                this.f27240n = this;
            }

            @Override // androidx.lifecycle.InterfaceC6228u
            /* renamed from: i */
            public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
                Window window;
                View peekDecorView;
                switch (i9) {
                    case 0:
                        AbstractActivityC6803m abstractActivityC6803m = this.f27240n;
                        if (enumC6222o == EnumC6222o.ON_STOP && (window = abstractActivityC6803m.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                            peekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        AbstractActivityC6803m abstractActivityC6803m2 = this.f27240n;
                        if (enumC6222o == EnumC6222o.ON_DESTROY) {
                            abstractActivityC6803m2.f27269n.f28396b = null;
                            if (!abstractActivityC6803m2.isChangingConfigurations()) {
                                abstractActivityC6803m2.mo3696g().m10594a();
                            }
                            ViewTreeObserverOnDrawListenerC6799i viewTreeObserverOnDrawListenerC6799i = abstractActivityC6803m2.f27273r;
                            AbstractActivityC6803m abstractActivityC6803m3 = viewTreeObserverOnDrawListenerC6799i.f27248p;
                            abstractActivityC6803m3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC6799i);
                            abstractActivityC6803m3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC6799i);
                            break;
                        }
                        break;
                }
            }
        });
        this.f37197m.mo5282a(new C1756b(2, this));
        c0287d.m644e();
        AbstractC6195S.m10576e(this);
        if (Build.VERSION.SDK_INT <= 23) {
            this.f37197m.mo5282a(new C6777A(this));
        }
        ((C1760f) c0287d.f936c).m3841c("android:support:activity-result", new C1525A0(4, this));
        C1712w c1712w = new C1712w(this, 1);
        AbstractActivityC6803m abstractActivityC6803m = c7058a.f28396b;
        if (abstractActivityC6803m != null) {
            c1712w.m3758a(abstractActivityC6803m);
        }
        c7058a.f28395a.add(c1712w);
        this.f27267D = AbstractC12295c.m19507B(new C6802l(this, 0));
        this.f27268E = AbstractC12295c.m19507B(new C6802l(this, 2));
    }

    @Override // p251d.InterfaceC6788L
    /* renamed from: a */
    public final C6786J mo3759a() {
        return (C6786J) this.f27268E.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m12131k();
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        this.f27273r.m12123a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p073I3.InterfaceC1761g
    /* renamed from: b */
    public final C1760f mo3691b() {
        return (C1760f) this.f27271p.f936c;
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: d */
    public final InterfaceC6204a0 mo3693d() {
        return (InterfaceC6204a0) this.f27267D.getValue();
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: e */
    public final C2998c mo3694e() {
        C2998c c2998c = new C2998c(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2998c.f10826a;
        if (application != null) {
            C2792A c2792a = C6202Z.f24853e;
            Application application2 = getApplication();
            AbstractC5444k.m9027g(application2, "application");
            linkedHashMap.put(c2792a, application2);
        }
        linkedHashMap.put(AbstractC6195S.f24832a, this);
        linkedHashMap.put(AbstractC6195S.f24833b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(AbstractC6195S.f24834c, extras);
        }
        return c2998c;
    }

    @Override // p276g.InterfaceC7338i
    /* renamed from: f */
    public final C6801k mo3760f() {
        return this.f27276u;
    }

    @Override // androidx.lifecycle.InterfaceC6210d0
    /* renamed from: g */
    public final C6208c0 mo3696g() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f27272q == null) {
            C6798h c6798h = (C6798h) getLastNonConfigurationInstance();
            if (c6798h != null) {
                this.f27272q = c6798h.f27244a;
            }
            if (this.f27272q == null) {
                this.f27272q = new C6208c0();
            }
        }
        C6208c0 c6208c0 = this.f27272q;
        AbstractC5444k.m9025e(c6208c0);
        return c6208c0;
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        return this.f37197m;
    }

    /* renamed from: j */
    public final void m12130j(InterfaceC10871a interfaceC10871a) {
        AbstractC5444k.m9028h(interfaceC10871a, "listener");
        this.f27277v.add(interfaceC10871a);
    }

    /* renamed from: k */
    public final void m12131k() {
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        AbstractC6195S.m10582k(decorView, this);
        View decorView2 = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView2, "window.decorView");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView3, "window.decorView");
        AbstractC5779a.m9572O(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i8, int i9, Intent intent) {
        if (this.f27276u.m12124a(i8, i9, intent)) {
            return;
        }
        super.onActivityResult(i8, i9, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        mo3759a().m12113c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        AbstractC5444k.m9028h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f27277v.iterator();
        while (it.hasNext()) {
            ((InterfaceC10871a) it.next()).accept(configuration);
        }
    }

    @Override // p307j1.AbstractActivityC8895g, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f27271p.m645f(bundle);
        C7058a c7058a = this.f27269n;
        c7058a.getClass();
        c7058a.f28396b = this;
        Iterator it = c7058a.f28395a.iterator();
        while (it.hasNext()) {
            ((C1712w) it.next()).m3758a(this);
        }
        super.onCreate(bundle);
        int i8 = FragmentC6192O.f24821n;
        AbstractC6190M.m10567b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i8, Menu menu) {
        AbstractC5444k.m9028h(menu, "menu");
        if (i8 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i8, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f27270o.f26215o).iterator();
        while (it.hasNext()) {
            ((C1667E) it.next()).f5845a.m3650k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        AbstractC5444k.m9028h(menuItem, "item");
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        if (i8 == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f27270o.f26215o).iterator();
            while (it.hasNext()) {
                if (((C1667E) it.next()).f5845a.m3655p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z8) {
        if (this.f27265B) {
            return;
        }
        Iterator it = this.f27280y.iterator();
        while (it.hasNext()) {
            ((InterfaceC10871a) it.next()).accept(new C8896h(z8));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        AbstractC5444k.m9028h(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f27279x.iterator();
        while (it.hasNext()) {
            ((InterfaceC10871a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i8, Menu menu) {
        AbstractC5444k.m9028h(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f27270o.f26215o).iterator();
        while (it.hasNext()) {
            ((C1667E) it.next()).f5845a.m3656q();
        }
        super.onPanelClosed(i8, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z8) {
        if (this.f27266C) {
            return;
        }
        Iterator it = this.f27281z.iterator();
        while (it.hasNext()) {
            ((InterfaceC10871a) it.next()).accept(new C8909u(z8));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i8, View view, Menu menu) {
        AbstractC5444k.m9028h(menu, "menu");
        if (i8 != 0) {
            return true;
        }
        super.onPreparePanel(i8, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f27270o.f26215o).iterator();
        while (it.hasNext()) {
            ((C1667E) it.next()).f5845a.m3659t();
        }
        return true;
    }

    @Override // android.app.Activity, p307j1.InterfaceC8890b
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        AbstractC5444k.m9028h(strArr, "permissions");
        AbstractC5444k.m9028h(iArr, "grantResults");
        if (this.f27276u.m12124a(i8, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i8, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C6798h c6798h;
        C6208c0 c6208c0 = this.f27272q;
        if (c6208c0 == null && (c6798h = (C6798h) getLastNonConfigurationInstance()) != null) {
            c6208c0 = c6798h.f27244a;
        }
        if (c6208c0 == null) {
            return null;
        }
        C6798h c6798h2 = new C6798h();
        c6798h2.f27244a = c6208c0;
        return c6798h2;
    }

    @Override // p307j1.AbstractActivityC8895g, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        AbstractC5444k.m9028h(bundle, "outState");
        C6232y c6232y = this.f37197m;
        if (c6232y != null) {
            AbstractC5444k.m9026f(c6232y, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            c6232y.m10605m(EnumC6223p.f24878o);
        }
        super.onSaveInstanceState(bundle);
        this.f27271p.m646g(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i8) {
        super.onTrimMemory(i8);
        Iterator it = this.f27278w.iterator();
        while (it.hasNext()) {
            ((InterfaceC10871a) it.next()).accept(Integer.valueOf(i8));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f27264A.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC5779a.m9563D()) {
                Trace.beginSection(AbstractC5779a.m9581Y("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            ((C6812v) this.f27274s.getValue()).m12135a();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i8) {
        m12131k();
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        this.f27273r.m12123a(decorView);
        super.setContentView(i8);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i8) {
        AbstractC5444k.m9028h(intent, "intent");
        super.startActivityForResult(intent, i8);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11) {
        AbstractC5444k.m9028h(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i8, Bundle bundle) {
        AbstractC5444k.m9028h(intent, "intent");
        super.startActivityForResult(intent, i8, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11, Bundle bundle) {
        AbstractC5444k.m9028h(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z8, Configuration configuration) {
        AbstractC5444k.m9028h(configuration, "newConfig");
        this.f27265B = true;
        try {
            super.onMultiWindowModeChanged(z8, configuration);
            this.f27265B = false;
            Iterator it = this.f27280y.iterator();
            while (it.hasNext()) {
                ((InterfaceC10871a) it.next()).accept(new C8896h(z8, configuration));
            }
        } catch (Throwable th) {
            this.f27265B = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z8, Configuration configuration) {
        AbstractC5444k.m9028h(configuration, "newConfig");
        this.f27266C = true;
        try {
            super.onPictureInPictureModeChanged(z8, configuration);
            this.f27266C = false;
            Iterator it = this.f27281z.iterator();
            while (it.hasNext()) {
                ((InterfaceC10871a) it.next()).accept(new C8909u(z8, configuration));
            }
        } catch (Throwable th) {
            this.f27266C = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m12131k();
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        this.f27273r.m12123a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m12131k();
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        this.f27273r.m12123a(decorView);
        super.setContentView(view, layoutParams);
    }
}
