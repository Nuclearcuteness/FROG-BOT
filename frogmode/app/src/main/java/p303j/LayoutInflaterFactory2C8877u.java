package p303j;

import android.R;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;
import org.chromium.net.UrlRequest;
import p070I0.AbstractC1588b;
import p188W.AbstractC5147m;
import p241b7.AbstractC6437i;
import p271f3.AbstractC7166j;
import p294i.AbstractC7721a;
import p316k1.AbstractC8970b;
import p341n.AbstractC10229a;
import p341n.C10231c;
import p349o.C10312h;
import p349o.C10313i;
import p349o.C10319o;
import p349o.InterfaceC10315k;
import p349o.MenuC10317m;
import p358p.AbstractC10453h1;
import p358p.AbstractC10462k1;
import p358p.C10383C;
import p358p.C10385D;
import p358p.C10389F;
import p358p.C10411Q;
import p358p.C10425X0;
import p358p.C10434b0;
import p358p.C10438c1;
import p358p.C10445f;
import p358p.C10452h0;
import p358p.C10457j;
import p358p.C10469o;
import p358p.C10471p;
import p358p.C10473q;
import p358p.C10475r;
import p358p.C10479t;
import p358p.C10483v;
import p358p.C10487x;
import p358p.C10489y;
import p358p.C10491z;
import p358p.InterfaceC10458j0;
import p358p.InterfaceC10461k0;
import p360p1.C10555e;
import p384s.C10817H;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p394t1.C10920P;
import p394t1.C10972x;
import p394t1.InterfaceC10948j;

/* renamed from: j.u */
/* loaded from: classes3.dex */
public final class LayoutInflaterFactory2C8877u extends AbstractC8865i implements InterfaceC10315k, LayoutInflater.Factory2 {

    /* renamed from: m0 */
    public static final C10817H f37106m0 = new C10817H(0);

    /* renamed from: n0 */
    public static final int[] f37107n0 = {R.attr.windowBackground};

    /* renamed from: o0 */
    public static final boolean f37108o0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A */
    public PopupWindow f37109A;

    /* renamed from: B */
    public RunnableC8866j f37110B;

    /* renamed from: C */
    public C10920P f37111C;

    /* renamed from: D */
    public final boolean f37112D;

    /* renamed from: E */
    public boolean f37113E;

    /* renamed from: F */
    public ViewGroup f37114F;

    /* renamed from: G */
    public TextView f37115G;

    /* renamed from: H */
    public View f37116H;

    /* renamed from: I */
    public boolean f37117I;

    /* renamed from: J */
    public boolean f37118J;

    /* renamed from: K */
    public boolean f37119K;

    /* renamed from: L */
    public boolean f37120L;

    /* renamed from: M */
    public boolean f37121M;

    /* renamed from: N */
    public boolean f37122N;

    /* renamed from: O */
    public boolean f37123O;

    /* renamed from: P */
    public boolean f37124P;

    /* renamed from: Q */
    public C8876t[] f37125Q;

    /* renamed from: R */
    public C8876t f37126R;

    /* renamed from: S */
    public boolean f37127S;

    /* renamed from: T */
    public boolean f37128T;

    /* renamed from: U */
    public boolean f37129U;

    /* renamed from: V */
    public boolean f37130V;

    /* renamed from: W */
    public Configuration f37131W;

    /* renamed from: X */
    public final int f37132X;

    /* renamed from: Y */
    public int f37133Y;

    /* renamed from: Z */
    public int f37134Z;

    /* renamed from: a0 */
    public boolean f37135a0;

    /* renamed from: b0 */
    public C8874r f37136b0;

    /* renamed from: c0 */
    public C8874r f37137c0;

    /* renamed from: d0 */
    public boolean f37138d0;

    /* renamed from: e0 */
    public int f37139e0;

    /* renamed from: f0 */
    public final RunnableC8866j f37140f0;

    /* renamed from: g0 */
    public boolean f37141g0;

    /* renamed from: h0 */
    public Rect f37142h0;

    /* renamed from: i0 */
    public Rect f37143i0;

    /* renamed from: j0 */
    public C8881y f37144j0;

    /* renamed from: k0 */
    public OnBackInvokedDispatcher f37145k0;

    /* renamed from: l0 */
    public OnBackInvokedCallback f37146l0;

    /* renamed from: p */
    public final Dialog f37147p;

    /* renamed from: q */
    public final Context f37148q;

    /* renamed from: r */
    public Window f37149r;

    /* renamed from: s */
    public WindowCallbackC8873q f37150s;

    /* renamed from: t */
    public C8856D f37151t;

    /* renamed from: u */
    public CharSequence f37152u;

    /* renamed from: v */
    public InterfaceC10458j0 f37153v;

    /* renamed from: w */
    public C8867k f37154w;

    /* renamed from: x */
    public C8867k f37155x;

    /* renamed from: y */
    public AbstractC10229a f37156y;

    /* renamed from: z */
    public ActionBarContextView f37157z;

    public LayoutInflaterFactory2C8877u(AbstractDialogC8879w abstractDialogC8879w, AbstractDialogC8879w abstractDialogC8879w2) {
        Context context = abstractDialogC8879w.getContext();
        Window window = abstractDialogC8879w.getWindow();
        this.f37111C = null;
        this.f37112D = true;
        this.f37132X = -100;
        this.f37140f0 = new RunnableC8866j(this, 0);
        this.f37148q = context;
        this.f37147p = abstractDialogC8879w;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f37132X == -100) {
            C10817H c10817h = f37106m0;
            Integer num = (Integer) c10817h.get(this.f37147p.getClass().getName());
            if (num != null) {
                this.f37132X = num.intValue();
                c10817h.remove(this.f37147p.getClass().getName());
            }
        }
        if (window != null) {
            m14721e(window);
        }
        C10479t.m16791c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6.m16756f() != false) goto L20;
     */
    @Override // p349o.InterfaceC10315k
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo14676E(MenuC10317m menuC10317m) {
        ActionMenuView actionMenuView;
        C10457j c10457j;
        C10457j c10457j2;
        C10457j c10457j3;
        InterfaceC10458j0 interfaceC10458j0 = this.f37153v;
        if (interfaceC10458j0 != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10458j0;
            actionBarOverlayLayout.m10138k();
            Toolbar toolbar = ((C10438c1) actionBarOverlayLayout.f24206q).f44423a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f24271m) != null && actionMenuView.f24219E) {
                if (ViewConfiguration.get(this.f37148q).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f37153v;
                    actionBarOverlayLayout2.m10138k();
                    ActionMenuView actionMenuView2 = ((C10438c1) actionBarOverlayLayout2.f24206q).f44423a.f24271m;
                    if (actionMenuView2 != null) {
                        C10457j c10457j4 = actionMenuView2.f24220F;
                        if (c10457j4 != null) {
                            if (c10457j4.f44488G == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f37149r.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f37153v;
                actionBarOverlayLayout3.m10138k();
                ActionMenuView actionMenuView3 = ((C10438c1) actionBarOverlayLayout3.f24206q).f44423a.f24271m;
                if ((actionMenuView3 == null || (c10457j3 = actionMenuView3.f24220F) == null || !c10457j3.m16756f()) ? false : true) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f37153v;
                    actionBarOverlayLayout4.m10138k();
                    ActionMenuView actionMenuView4 = ((C10438c1) actionBarOverlayLayout4.f24206q).f44423a.f24271m;
                    if (actionMenuView4 != null && (c10457j2 = actionMenuView4.f24220F) != null) {
                        c10457j2.m16755c();
                    }
                    if (this.f37130V) {
                        return;
                    }
                    callback.onPanelClosed(108, m14731o(0).f37097h);
                    return;
                }
                if (callback == null || this.f37130V) {
                    return;
                }
                if (this.f37138d0 && (1 & this.f37139e0) != 0) {
                    View decorView = this.f37149r.getDecorView();
                    RunnableC8866j runnableC8866j = this.f37140f0;
                    decorView.removeCallbacks(runnableC8866j);
                    runnableC8866j.run();
                }
                C8876t m14731o = m14731o(0);
                MenuC10317m menuC10317m2 = m14731o.f37097h;
                if (menuC10317m2 == null || m14731o.f37104o || !callback.onPreparePanel(0, m14731o.f37096g, menuC10317m2)) {
                    return;
                }
                callback.onMenuOpened(108, m14731o.f37097h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.f37153v;
                actionBarOverlayLayout5.m10138k();
                ActionMenuView actionMenuView5 = ((C10438c1) actionBarOverlayLayout5.f24206q).f44423a.f24271m;
                if (actionMenuView5 == null || (c10457j = actionMenuView5.f24220F) == null) {
                    return;
                }
                c10457j.m16757l();
                return;
            }
        }
        C8876t m14731o2 = m14731o(0);
        m14731o2.f37103n = true;
        m14724h(m14731o2, false);
        m14735t(m14731o2, null);
    }

    @Override // p303j.AbstractC8865i
    /* renamed from: a */
    public final void mo14702a() {
        this.f37128T = true;
        m14720d(false);
        m14728l();
        this.f37131W = new Configuration(this.f37148q.getResources().getConfiguration());
        this.f37129U = true;
    }

    @Override // p303j.AbstractC8865i
    /* renamed from: c */
    public final boolean mo14703c(int i8) {
        if (i8 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i8 = 108;
        } else if (i8 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i8 = 109;
        }
        if (this.f37123O && i8 == 108) {
            return false;
        }
        if (this.f37119K && i8 == 1) {
            this.f37119K = false;
        }
        if (i8 == 1) {
            m14738w();
            this.f37123O = true;
            return true;
        }
        if (i8 == 2) {
            m14738w();
            this.f37117I = true;
            return true;
        }
        if (i8 == 5) {
            m14738w();
            this.f37118J = true;
            return true;
        }
        if (i8 == 10) {
            m14738w();
            this.f37121M = true;
            return true;
        }
        if (i8 == 108) {
            m14738w();
            this.f37119K = true;
            return true;
        }
        if (i8 != 109) {
            return this.f37149r.requestFeature(i8);
        }
        m14738w();
        this.f37120L = true;
        return true;
    }

    /* renamed from: d */
    public final boolean m14720d(boolean z8) {
        Object obj;
        boolean z9 = false;
        if (this.f37130V) {
            return false;
        }
        int i8 = this.f37132X;
        if (i8 == -100) {
            i8 = AbstractC8865i.f37070m;
        }
        Context context = this.f37148q;
        int i9 = -1;
        if (i8 != -100) {
            if (i8 != -1) {
                if (i8 != 0) {
                    if (i8 != 1 && i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f37137c0 == null) {
                            this.f37137c0 = new C8874r(this, context);
                        }
                        i9 = this.f37137c0.mo3515g();
                    }
                } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i9 = m14730n(context).mo3515g();
                }
            }
            i9 = i8;
        }
        int i10 = i9 != 1 ? i9 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i10 | (configuration.uiMode & (-49));
        this.f37135a0 = true;
        int i11 = this.f37134Z;
        Configuration configuration2 = this.f37131W;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i12 = configuration2.uiMode & 48;
        int i13 = configuration.uiMode & 48;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 24) {
            AbstractC8870n.m14709b(configuration2);
        } else {
            C10555e.m17073b(AbstractC8869m.m14707b(configuration2.locale));
        }
        int i15 = i12 != i13 ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : 0;
        if (((~i11) & i15) != 0 && z8 && this.f37128T && !f37108o0) {
            boolean z10 = this.f37129U;
        }
        if (i15 != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i13 | (resources.getConfiguration().uiMode & (-49));
            Map map = null;
            r5 = null;
            r5 = null;
            Object obj2 = null;
            Object obj3 = null;
            resources.updateConfiguration(configuration3, null);
            if (i14 < 26 && i14 < 28) {
                if (i14 >= 24) {
                    if (!AbstractC6437i.f25957u) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            AbstractC6437i.f25956t = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e3) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e3);
                        }
                        AbstractC6437i.f25957u = true;
                    }
                    Field field = AbstractC6437i.f25956t;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e8) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e8);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!AbstractC6437i.f25951o) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    AbstractC6437i.f25950n = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e9) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e9);
                                }
                                AbstractC6437i.f25951o = true;
                            }
                            Field field2 = AbstractC6437i.f25950n;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e10) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e10);
                                }
                            }
                            if (obj2 != null) {
                                AbstractC6437i.m11013C(obj2);
                            }
                        }
                    }
                } else if (i14 >= 23) {
                    if (!AbstractC6437i.f25951o) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            AbstractC6437i.f25950n = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e11) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e11);
                        }
                        AbstractC6437i.f25951o = true;
                    }
                    Field field3 = AbstractC6437i.f25950n;
                    if (field3 != null) {
                        try {
                            obj3 = field3.get(resources);
                        } catch (IllegalAccessException e12) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e12);
                        }
                    }
                    if (obj3 != null) {
                        AbstractC6437i.m11013C(obj3);
                    }
                } else {
                    if (!AbstractC6437i.f25951o) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            AbstractC6437i.f25950n = declaredField4;
                            declaredField4.setAccessible(true);
                        } catch (NoSuchFieldException e13) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e13);
                        }
                        AbstractC6437i.f25951o = true;
                    }
                    Field field4 = AbstractC6437i.f25950n;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e14) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e14);
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i16 = this.f37133Y;
            if (i16 != 0) {
                context.setTheme(i16);
                if (Build.VERSION.SDK_INT >= 23) {
                    context.getTheme().applyStyle(this.f37133Y, true);
                }
            }
            z9 = true;
        }
        if (i8 == 0) {
            m14730n(context).m3523o();
        } else {
            C8874r c8874r = this.f37136b0;
            if (c8874r != null) {
                c8874r.m3512d();
            }
        }
        if (i8 == 3) {
            if (this.f37137c0 == null) {
                this.f37137c0 = new C8874r(this, context);
            }
            this.f37137c0.m3523o();
        } else {
            C8874r c8874r2 = this.f37137c0;
            if (c8874r2 != null) {
                c8874r2.m3512d();
            }
        }
        return z9;
    }

    /* renamed from: e */
    public final void m14721e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f37149r != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC8873q) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        WindowCallbackC8873q windowCallbackC8873q = new WindowCallbackC8873q(this, callback);
        this.f37150s = windowCallbackC8873q;
        window.setCallback(windowCallbackC8873q);
        int[] iArr = f37107n0;
        Context context = this.f37148q;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            C10479t m16790a = C10479t.m16790a();
            synchronized (m16790a) {
                drawable = m16790a.f44559a.m16684g(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f37149r = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f37145k0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f37146l0) != null) {
            AbstractC8872p.m14714c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f37146l0 = null;
        }
        this.f37145k0 = null;
        m14739x();
    }

    /* renamed from: f */
    public final void m14722f(int i8, C8876t c8876t, MenuC10317m menuC10317m) {
        if (menuC10317m == null) {
            if (c8876t == null && i8 >= 0) {
                C8876t[] c8876tArr = this.f37125Q;
                if (i8 < c8876tArr.length) {
                    c8876t = c8876tArr[i8];
                }
            }
            if (c8876t != null) {
                menuC10317m = c8876t.f37097h;
            }
        }
        if ((c8876t == null || c8876t.f37102m) && !this.f37130V) {
            WindowCallbackC8873q windowCallbackC8873q = this.f37150s;
            Window.Callback callback = this.f37149r.getCallback();
            windowCallbackC8873q.getClass();
            try {
                windowCallbackC8873q.f37084p = true;
                callback.onPanelClosed(i8, menuC10317m);
            } finally {
                windowCallbackC8873q.f37084p = false;
            }
        }
    }

    /* renamed from: g */
    public final void m14723g(MenuC10317m menuC10317m) {
        C10457j c10457j;
        if (this.f37124P) {
            return;
        }
        this.f37124P = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f37153v;
        actionBarOverlayLayout.m10138k();
        ActionMenuView actionMenuView = ((C10438c1) actionBarOverlayLayout.f24206q).f44423a.f24271m;
        if (actionMenuView != null && (c10457j = actionMenuView.f24220F) != null) {
            c10457j.m16755c();
            C10445f c10445f = c10457j.f44487F;
            if (c10445f != null && c10445f.m16519b()) {
                c10445f.f44124i.dismiss();
            }
        }
        Window.Callback callback = this.f37149r.getCallback();
        if (callback != null && !this.f37130V) {
            callback.onPanelClosed(108, menuC10317m);
        }
        this.f37124P = false;
    }

    /* renamed from: h */
    public final void m14724h(C8876t c8876t, boolean z8) {
        C8875s c8875s;
        InterfaceC10458j0 interfaceC10458j0;
        C10457j c10457j;
        if (z8 && c8876t.f37090a == 0 && (interfaceC10458j0 = this.f37153v) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10458j0;
            actionBarOverlayLayout.m10138k();
            ActionMenuView actionMenuView = ((C10438c1) actionBarOverlayLayout.f24206q).f44423a.f24271m;
            if (actionMenuView != null && (c10457j = actionMenuView.f24220F) != null && c10457j.m16756f()) {
                m14723g(c8876t.f37097h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f37148q.getSystemService("window");
        if (windowManager != null && c8876t.f37102m && (c8875s = c8876t.f37094e) != null) {
            windowManager.removeView(c8875s);
            if (z8) {
                m14722f(c8876t.f37090a, c8876t, null);
            }
        }
        c8876t.f37100k = false;
        c8876t.f37101l = false;
        c8876t.f37102m = false;
        c8876t.f37095f = null;
        c8876t.f37103n = true;
        if (this.f37126R == c8876t) {
            this.f37126R = null;
        }
        if (c8876t.f37090a == 0) {
            m14739x();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00dc, code lost:
    
        if (r7.m16755c() != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0102, code lost:
    
        if (r7.m16757l() != false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m14725i(KeyEvent keyEvent) {
        View decorView;
        boolean z8;
        boolean z9;
        ActionMenuView actionMenuView;
        C10457j c10457j;
        Dialog dialog = this.f37147p;
        if ((!(dialog instanceof InterfaceC10948j) && !(dialog instanceof AbstractDialogC8879w)) || (decorView = this.f37149r.getDecorView()) == null || !AbstractC8970b.m15028m(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                WindowCallbackC8873q windowCallbackC8873q = this.f37150s;
                Window.Callback callback = this.f37149r.getCallback();
                windowCallbackC8873q.getClass();
                try {
                    windowCallbackC8873q.f37083o = true;
                } finally {
                    windowCallbackC8873q.f37083o = false;
                }
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.f37127S = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        C8876t m14731o = m14731o(0);
                        if (!m14731o.f37102m) {
                            m14737v(m14731o, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f37156y == null) {
                        C8876t m14731o2 = m14731o(0);
                        InterfaceC10458j0 interfaceC10458j0 = this.f37153v;
                        Context context = this.f37148q;
                        if (interfaceC10458j0 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10458j0;
                            actionBarOverlayLayout.m10138k();
                            Toolbar toolbar = ((C10438c1) actionBarOverlayLayout.f24206q).f44423a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f24271m) != null && actionMenuView.f24219E && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f37153v;
                                actionBarOverlayLayout2.m10138k();
                                ActionMenuView actionMenuView2 = ((C10438c1) actionBarOverlayLayout2.f24206q).f44423a.f24271m;
                                if (actionMenuView2 == null || (c10457j = actionMenuView2.f24220F) == null || !c10457j.m16756f()) {
                                    if (!this.f37130V && m14737v(m14731o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f37153v;
                                        actionBarOverlayLayout3.m10138k();
                                        ActionMenuView actionMenuView3 = ((C10438c1) actionBarOverlayLayout3.f24206q).f44423a.f24271m;
                                        if (actionMenuView3 != null) {
                                            C10457j c10457j2 = actionMenuView3.f24220F;
                                            if (c10457j2 != null) {
                                            }
                                        }
                                    }
                                    z8 = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f37153v;
                                    actionBarOverlayLayout4.m10138k();
                                    ActionMenuView actionMenuView4 = ((C10438c1) actionBarOverlayLayout4.f24206q).f44423a.f24271m;
                                    if (actionMenuView4 != null) {
                                        C10457j c10457j3 = actionMenuView4.f24220F;
                                        if (c10457j3 != null) {
                                        }
                                    }
                                    z8 = false;
                                }
                                if (z8) {
                                    AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        boolean z10 = m14731o2.f37102m;
                        if (z10 || m14731o2.f37101l) {
                            m14724h(m14731o2, true);
                            z8 = z10;
                            if (z8) {
                            }
                        } else {
                            if (m14731o2.f37100k) {
                                if (m14731o2.f37104o) {
                                    m14731o2.f37100k = false;
                                    z9 = m14737v(m14731o2, keyEvent);
                                } else {
                                    z9 = true;
                                }
                                if (z9) {
                                    m14735t(m14731o2, keyEvent);
                                    z8 = true;
                                    if (z8) {
                                    }
                                }
                            }
                            z8 = false;
                            if (z8) {
                            }
                        }
                    }
                }
                return false;
            }
            if (!m14734s()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final void m14726j(int i8) {
        C8876t m14731o = m14731o(i8);
        if (m14731o.f37097h != null) {
            Bundle bundle = new Bundle();
            m14731o.f37097h.m16508t(bundle);
            if (bundle.size() > 0) {
                m14731o.f37105p = bundle;
            }
            m14731o.f37097h.m16511w();
            m14731o.f37097h.clear();
        }
        m14731o.f37104o = true;
        m14731o.f37103n = true;
        if ((i8 == 108 || i8 == 0) && this.f37153v != null) {
            C8876t m14731o2 = m14731o(0);
            m14731o2.f37100k = false;
            m14737v(m14731o2, null);
        }
    }

    /* renamed from: k */
    public final void m14727k() {
        ViewGroup viewGroup;
        int i8 = 1;
        int i9 = 0;
        if (this.f37113E) {
            return;
        }
        int[] iArr = AbstractC7721a.f31576j;
        Context context = this.f37148q;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(126, false)) {
            mo14703c(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            mo14703c(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            mo14703c(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            mo14703c(10);
        }
        this.f37122N = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        m14728l();
        this.f37149r.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.f37123O) {
            viewGroup = this.f37121M ? (ViewGroup) from.inflate(com.frogmode.skeleton.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.frogmode.skeleton.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f37122N) {
            viewGroup = (ViewGroup) from.inflate(com.frogmode.skeleton.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f37120L = false;
            this.f37119K = false;
        } else if (this.f37119K) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.frogmode.skeleton.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C10231c(context, typedValue.resourceId) : context).inflate(com.frogmode.skeleton.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC10458j0 interfaceC10458j0 = (InterfaceC10458j0) viewGroup.findViewById(com.frogmode.skeleton.R.id.decor_content_parent);
            this.f37153v = interfaceC10458j0;
            interfaceC10458j0.setWindowCallback(this.f37149r.getCallback());
            if (this.f37120L) {
                ((ActionBarOverlayLayout) this.f37153v).m10137j(109);
            }
            if (this.f37117I) {
                ((ActionBarOverlayLayout) this.f37153v).m10137j(2);
            }
            if (this.f37118J) {
                ((ActionBarOverlayLayout) this.f37153v).m10137j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.f37119K);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.f37120L);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.f37122N);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.f37121M);
            sb.append(", windowNoTitle: ");
            throw new IllegalArgumentException(AbstractC7166j.m12520n(" }", sb, this.f37123O));
        }
        C8867k c8867k = new C8867k(this, i9);
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        AbstractC10906B.m17745i(viewGroup, c8867k);
        if (this.f37153v == null) {
            this.f37115G = (TextView) viewGroup.findViewById(com.frogmode.skeleton.R.id.title);
        }
        boolean z8 = AbstractC10462k1.f44505a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e8) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e8);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.frogmode.skeleton.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f37149r.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f37149r.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C8867k(this, i8));
        this.f37114F = viewGroup;
        CharSequence charSequence = this.f37152u;
        if (!TextUtils.isEmpty(charSequence)) {
            InterfaceC10458j0 interfaceC10458j02 = this.f37153v;
            if (interfaceC10458j02 != null) {
                interfaceC10458j02.setWindowTitle(charSequence);
            } else {
                C8856D c8856d = this.f37151t;
                if (c8856d != null) {
                    C10438c1 c10438c1 = (C10438c1) c8856d.f37009e;
                    if (!c10438c1.f44429g) {
                        c10438c1.f44430h = charSequence;
                        if ((c10438c1.f44424b & 8) != 0) {
                            Toolbar toolbar = c10438c1.f44423a;
                            toolbar.setTitle(charSequence);
                            if (c10438c1.f44429g) {
                                AbstractC10914J.m17775i(toolbar.getRootView(), charSequence);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f37115G;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f37114F.findViewById(R.id.content);
        View decorView = this.f37149r.getDecorView();
        contentFrameLayout2.f24237s.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f37113E = true;
        C8876t m14731o = m14731o(0);
        if (this.f37130V || m14731o.f37097h != null) {
            return;
        }
        m14733q(108);
    }

    /* renamed from: l */
    public final void m14728l() {
        Window window = this.f37149r;
        if (this.f37149r == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: m */
    public final Context m14729m() {
        Context context;
        C8856D m14732p = m14732p();
        if (m14732p != null) {
            if (m14732p.f37006b == null) {
                TypedValue typedValue = new TypedValue();
                m14732p.f37005a.getTheme().resolveAttribute(com.frogmode.skeleton.R.attr.actionBarWidgetTheme, typedValue, true);
                int i8 = typedValue.resourceId;
                if (i8 != 0) {
                    m14732p.f37006b = new ContextThemeWrapper(m14732p.f37005a, i8);
                } else {
                    m14732p.f37006b = m14732p.f37005a;
                }
            }
            context = m14732p.f37006b;
        } else {
            context = null;
        }
        return context == null ? this.f37148q : context;
    }

    /* renamed from: n */
    public final AbstractC1588b m14730n(Context context) {
        if (this.f37136b0 == null) {
            if (C6062z.f24119r == null) {
                Context applicationContext = context.getApplicationContext();
                C6062z.f24119r = new C6062z(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f37136b0 = new C8874r(this, C6062z.f24119r);
        }
        return this.f37136b0;
    }

    /* renamed from: o */
    public final C8876t m14731o(int i8) {
        C8876t[] c8876tArr = this.f37125Q;
        if (c8876tArr == null || c8876tArr.length <= i8) {
            C8876t[] c8876tArr2 = new C8876t[i8 + 1];
            if (c8876tArr != null) {
                System.arraycopy(c8876tArr, 0, c8876tArr2, 0, c8876tArr.length);
            }
            this.f37125Q = c8876tArr2;
            c8876tArr = c8876tArr2;
        }
        C8876t c8876t = c8876tArr[i8];
        if (c8876t != null) {
            return c8876t;
        }
        C8876t c8876t2 = new C8876t();
        c8876t2.f37090a = i8;
        c8876t2.f37103n = false;
        c8876tArr[i8] = c8876t2;
        return c8876t2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x010c, code lost:
    
        if (r12.equals("ImageButton") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c10385d;
        char c6 = 4;
        View view2 = null;
        if (this.f37144j0 == null) {
            int[] iArr = AbstractC7721a.f31576j;
            Context context2 = this.f37148q;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = obtainStyledAttributes.getString(116);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.f37144j0 = new C8881y();
            } else {
                try {
                    this.f37144j0 = (C8881y) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f37144j0 = new C8881y();
                }
            }
        }
        C8881y c8881y = this.f37144j0;
        int i8 = AbstractC10453h1.f44480a;
        c8881y.getClass();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31590x, 0, 0);
        int resourceId = obtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes2.recycle();
        Context c10231c = (resourceId == 0 || ((context instanceof C10231c) && ((C10231c) context).f43624a == resourceId)) ? context : new C10231c(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                c10385d = new C10385D(c10231c, attributeSet);
                break;
            case 1:
                c10385d = new C10475r(c10231c, attributeSet);
                break;
            case 2:
                c10385d = new C10491z(c10231c, attributeSet);
                break;
            case 3:
                c10385d = new C10434b0(c10231c, attributeSet);
                break;
            case 4:
                c10385d = new C10487x(c10231c, attributeSet, com.frogmode.skeleton.R.attr.imageButtonStyle);
                break;
            case 5:
                c10385d = new C10389F(c10231c, attributeSet);
                break;
            case 6:
                c10385d = new C10411Q(c10231c, attributeSet);
                break;
            case 7:
                c10385d = new C10383C(c10231c, attributeSet);
                break;
            case '\b':
                c10385d = new C10452h0(c10231c, attributeSet);
                break;
            case '\t':
                c10385d = new C10489y(c10231c, attributeSet, 0);
                break;
            case '\n':
                c10385d = new C10469o(c10231c, attributeSet);
                break;
            case 11:
                c10385d = new C10473q(c10231c, attributeSet);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                c10385d = new C10483v(c10231c, attributeSet);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                c10385d = new C10471p(c10231c, attributeSet);
                break;
            default:
                c10385d = null;
                break;
        }
        if (c10385d == null && context != c10231c) {
            Object[] objArr = c8881y.f37172a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c10231c;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i9 = 0;
                    while (true) {
                        String[] strArr = C8881y.f37170g;
                        if (i9 < 3) {
                            View m14744a = c8881y.m14744a(c10231c, str, strArr[i9]);
                            if (m14744a != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = m14744a;
                            } else {
                                i9++;
                            }
                        }
                    }
                } else {
                    View m14744a2 = c8881y.m14744a(c10231c, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = m14744a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            c10385d = view2;
        }
        if (c10385d != null) {
            Context context3 = c10385d.getContext();
            if ((context3 instanceof ContextWrapper) && c10385d.hasOnClickListeners()) {
                TypedArray obtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C8881y.f37166c);
                String string2 = obtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c10385d.setOnClickListener(new ViewOnClickListenerC8880x(c10385d, string2));
                }
                obtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes4 = c10231c.obtainStyledAttributes(attributeSet, C8881y.f37167d);
                if (obtainStyledAttributes4.hasValue(0)) {
                    boolean z8 = obtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    new C10972x(3).m17893b(c10385d, Boolean.valueOf(z8));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = c10231c.obtainStyledAttributes(attributeSet, C8881y.f37168e);
                if (obtainStyledAttributes5.hasValue(0)) {
                    AbstractC10914J.m17775i(c10385d, obtainStyledAttributes5.getString(0));
                }
                obtainStyledAttributes5.recycle();
                TypedArray obtainStyledAttributes6 = c10231c.obtainStyledAttributes(attributeSet, C8881y.f37169f);
                if (obtainStyledAttributes6.hasValue(0)) {
                    boolean z9 = obtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                    new C10972x(0).m17893b(c10385d, Boolean.valueOf(z9));
                }
                obtainStyledAttributes6.recycle();
            }
        }
        return c10385d;
    }

    /* renamed from: p */
    public final C8856D m14732p() {
        m14727k();
        if (this.f37119K && this.f37151t == null) {
            Dialog dialog = this.f37147p;
            if (AbstractC5147m.m8426E(dialog)) {
                this.f37151t = new C8856D(dialog);
            }
            C8856D c8856d = this.f37151t;
            if (c8856d != null) {
                c8856d.m14694b0(this.f37141g0);
            }
        }
        return this.f37151t;
    }

    /* renamed from: q */
    public final void m14733q(int i8) {
        this.f37139e0 = (1 << i8) | this.f37139e0;
        if (this.f37138d0) {
            return;
        }
        View decorView = this.f37149r.getDecorView();
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        decorView.postOnAnimation(this.f37140f0);
        this.f37138d0 = true;
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: r */
    public final boolean mo14691r(MenuC10317m menuC10317m, MenuItem menuItem) {
        C8876t c8876t;
        Window.Callback callback = this.f37149r.getCallback();
        if (callback != null && !this.f37130V) {
            MenuC10317m mo16477k = menuC10317m.mo16477k();
            C8876t[] c8876tArr = this.f37125Q;
            int length = c8876tArr != null ? c8876tArr.length : 0;
            int i8 = 0;
            while (true) {
                if (i8 < length) {
                    c8876t = c8876tArr[i8];
                    if (c8876t != null && c8876t.f37097h == mo16477k) {
                        break;
                    }
                    i8++;
                } else {
                    c8876t = null;
                    break;
                }
            }
            if (c8876t != null) {
                return callback.onMenuItemSelected(c8876t.f37090a, menuItem);
            }
        }
        return false;
    }

    /* renamed from: s */
    public final boolean m14734s() {
        InterfaceC10461k0 interfaceC10461k0;
        C10425X0 c10425x0;
        boolean z8 = this.f37127S;
        this.f37127S = false;
        C8876t m14731o = m14731o(0);
        if (!m14731o.f37102m) {
            AbstractC10229a abstractC10229a = this.f37156y;
            if (abstractC10229a != null) {
                abstractC10229a.mo14677a();
                return true;
            }
            C8856D m14732p = m14732p();
            if (m14732p == null || (interfaceC10461k0 = m14732p.f37009e) == null || (c10425x0 = ((C10438c1) interfaceC10461k0).f44423a.f24265a0) == null || c10425x0.f44403n == null) {
                return false;
            }
            C10425X0 c10425x02 = ((C10438c1) interfaceC10461k0).f44423a.f24265a0;
            C10319o c10319o = c10425x02 == null ? null : c10425x02.f44403n;
            if (c10319o != null) {
                c10319o.collapseActionView();
            }
        } else if (!z8) {
            m14724h(m14731o, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0165, code lost:
    
        if (r15.f44040r.getCount() > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0145, code lost:
    
        if (r15 != null) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14735t(C8876t c8876t, KeyEvent keyEvent) {
        int i8;
        ViewGroup.LayoutParams layoutParams;
        if (c8876t.f37102m || this.f37130V) {
            return;
        }
        int i9 = c8876t.f37090a;
        Context context = this.f37148q;
        if (i9 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f37149r.getCallback();
        if (callback != null && !callback.onMenuOpened(i9, c8876t.f37097h)) {
            m14724h(c8876t, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !m14737v(c8876t, keyEvent)) {
            return;
        }
        C8875s c8875s = c8876t.f37094e;
        if (c8875s == null || c8876t.f37103n) {
            if (c8875s == null) {
                Context m14729m = m14729m();
                TypedValue typedValue = new TypedValue();
                Resources.Theme newTheme = m14729m.getResources().newTheme();
                newTheme.setTo(m14729m.getTheme());
                newTheme.resolveAttribute(com.frogmode.skeleton.R.attr.actionBarPopupTheme, typedValue, true);
                int i10 = typedValue.resourceId;
                if (i10 != 0) {
                    newTheme.applyStyle(i10, true);
                }
                newTheme.resolveAttribute(com.frogmode.skeleton.R.attr.panelMenuListTheme, typedValue, true);
                int i11 = typedValue.resourceId;
                if (i11 != 0) {
                    newTheme.applyStyle(i11, true);
                } else {
                    newTheme.applyStyle(com.frogmode.skeleton.R.style.Theme_AppCompat_CompactMenu, true);
                }
                C10231c c10231c = new C10231c(m14729m, 0);
                c10231c.getTheme().setTo(newTheme);
                c8876t.f37099j = c10231c;
                TypedArray obtainStyledAttributes = c10231c.obtainStyledAttributes(AbstractC7721a.f31576j);
                c8876t.f37091b = obtainStyledAttributes.getResourceId(86, 0);
                c8876t.f37093d = obtainStyledAttributes.getResourceId(1, 0);
                obtainStyledAttributes.recycle();
                c8876t.f37094e = new C8875s(this, c8876t.f37099j);
                c8876t.f37092c = 81;
            } else if (c8876t.f37103n && c8875s.getChildCount() > 0) {
                c8876t.f37094e.removeAllViews();
            }
            View view = c8876t.f37096g;
            if (view == null) {
                if (c8876t.f37097h != null) {
                    if (this.f37155x == null) {
                        this.f37155x = new C8867k(this, 3);
                    }
                    C8867k c8867k = this.f37155x;
                    if (c8876t.f37098i == null) {
                        C10313i c10313i = new C10313i(c8876t.f37099j);
                        c8876t.f37098i = c10313i;
                        c10313i.f44039q = c8867k;
                        MenuC10317m menuC10317m = c8876t.f37097h;
                        menuC10317m.m16498b(c10313i, menuC10317m.f44048a);
                    }
                    C10313i c10313i2 = c8876t.f37098i;
                    C8875s c8875s2 = c8876t.f37094e;
                    if (c10313i2.f44038p == null) {
                        c10313i2.f44038p = (ExpandedMenuView) c10313i2.f44036n.inflate(com.frogmode.skeleton.R.layout.abc_expanded_menu_layout, (ViewGroup) c8875s2, false);
                        if (c10313i2.f44040r == null) {
                            c10313i2.f44040r = new C10312h(c10313i2);
                        }
                        c10313i2.f44038p.setAdapter((ListAdapter) c10313i2.f44040r);
                        c10313i2.f44038p.setOnItemClickListener(c10313i2);
                    }
                    ExpandedMenuView expandedMenuView = c10313i2.f44038p;
                    c8876t.f37095f = expandedMenuView;
                }
                c8876t.f37103n = true;
                return;
            }
            c8876t.f37095f = view;
            if (c8876t.f37095f != null) {
                if (c8876t.f37096g == null) {
                    C10313i c10313i3 = c8876t.f37098i;
                    if (c10313i3.f44040r == null) {
                        c10313i3.f44040r = new C10312h(c10313i3);
                    }
                }
                ViewGroup.LayoutParams layoutParams2 = c8876t.f37095f.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                c8876t.f37094e.setBackgroundResource(c8876t.f37091b);
                ViewParent parent = c8876t.f37095f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(c8876t.f37095f);
                }
                c8876t.f37094e.addView(c8876t.f37095f, layoutParams2);
                if (!c8876t.f37095f.hasFocus()) {
                    c8876t.f37095f.requestFocus();
                }
            }
            c8876t.f37103n = true;
            return;
        }
        View view2 = c8876t.f37096g;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null && layoutParams.width == -1) {
            i8 = -1;
            c8876t.f37101l = false;
            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i8, -2, 0, 0, 1002, 8519680, -3);
            layoutParams3.gravity = c8876t.f37092c;
            layoutParams3.windowAnimations = c8876t.f37093d;
            windowManager.addView(c8876t.f37094e, layoutParams3);
            c8876t.f37102m = true;
            if (i9 != 0) {
                m14739x();
                return;
            }
            return;
        }
        i8 = -2;
        c8876t.f37101l = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i8, -2, 0, 0, 1002, 8519680, -3);
        layoutParams32.gravity = c8876t.f37092c;
        layoutParams32.windowAnimations = c8876t.f37093d;
        windowManager.addView(c8876t.f37094e, layoutParams32);
        c8876t.f37102m = true;
        if (i9 != 0) {
        }
    }

    /* renamed from: u */
    public final boolean m14736u(C8876t c8876t, int i8, KeyEvent keyEvent) {
        MenuC10317m menuC10317m;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c8876t.f37100k || m14737v(c8876t, keyEvent)) && (menuC10317m = c8876t.f37097h) != null) {
            return menuC10317m.performShortcut(i8, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cd, code lost:
    
        if (r13.f37097h == null) goto L78;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m14737v(C8876t c8876t, KeyEvent keyEvent) {
        InterfaceC10458j0 interfaceC10458j0;
        InterfaceC10458j0 interfaceC10458j02;
        Resources.Theme theme;
        InterfaceC10458j0 interfaceC10458j03;
        InterfaceC10458j0 interfaceC10458j04;
        if (!this.f37130V) {
            if (c8876t.f37100k) {
                return true;
            }
            C8876t c8876t2 = this.f37126R;
            if (c8876t2 != null && c8876t2 != c8876t) {
                m14724h(c8876t2, false);
            }
            Window.Callback callback = this.f37149r.getCallback();
            int i8 = c8876t.f37090a;
            if (callback != null) {
                c8876t.f37096g = callback.onCreatePanelView(i8);
            }
            boolean z8 = i8 == 0 || i8 == 108;
            if (z8 && (interfaceC10458j04 = this.f37153v) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10458j04;
                actionBarOverlayLayout.m10138k();
                ((C10438c1) actionBarOverlayLayout.f24206q).f44434l = true;
            }
            if (c8876t.f37096g == null) {
                MenuC10317m menuC10317m = c8876t.f37097h;
                if (menuC10317m == null || c8876t.f37104o) {
                    if (menuC10317m == null) {
                        Context context = this.f37148q;
                        if ((i8 == 0 || i8 == 108) && this.f37153v != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme2 = context.getTheme();
                            theme2.resolveAttribute(com.frogmode.skeleton.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                                theme.applyStyle(typedValue.resourceId, true);
                                theme.resolveAttribute(com.frogmode.skeleton.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme2.resolveAttribute(com.frogmode.skeleton.R.attr.actionBarWidgetTheme, typedValue, true);
                                theme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (theme == null) {
                                    theme = context.getResources().newTheme();
                                    theme.setTo(theme2);
                                }
                                theme.applyStyle(typedValue.resourceId, true);
                            }
                            if (theme != null) {
                                C10231c c10231c = new C10231c(context, 0);
                                c10231c.getTheme().setTo(theme);
                                context = c10231c;
                            }
                        }
                        MenuC10317m menuC10317m2 = new MenuC10317m(context);
                        menuC10317m2.f44052e = this;
                        MenuC10317m menuC10317m3 = c8876t.f37097h;
                        if (menuC10317m2 != menuC10317m3) {
                            if (menuC10317m3 != null) {
                                menuC10317m3.m16506r(c8876t.f37098i);
                            }
                            c8876t.f37097h = menuC10317m2;
                            C10313i c10313i = c8876t.f37098i;
                            if (c10313i != null) {
                                menuC10317m2.m16498b(c10313i, menuC10317m2.f44048a);
                            }
                        }
                    }
                    if (z8 && (interfaceC10458j02 = this.f37153v) != null) {
                        if (this.f37154w == null) {
                            this.f37154w = new C8867k(this, 2);
                        }
                        ((ActionBarOverlayLayout) interfaceC10458j02).m10139l(c8876t.f37097h, this.f37154w);
                    }
                    c8876t.f37097h.m16511w();
                    if (callback.onCreatePanelMenu(i8, c8876t.f37097h)) {
                        c8876t.f37104o = false;
                    } else {
                        MenuC10317m menuC10317m4 = c8876t.f37097h;
                        if (menuC10317m4 != null) {
                            if (menuC10317m4 != null) {
                                menuC10317m4.m16506r(c8876t.f37098i);
                            }
                            c8876t.f37097h = null;
                        }
                        if (z8 && (interfaceC10458j0 = this.f37153v) != null) {
                            ((ActionBarOverlayLayout) interfaceC10458j0).m10139l(null, this.f37154w);
                        }
                    }
                }
                c8876t.f37097h.m16511w();
                Bundle bundle = c8876t.f37105p;
                if (bundle != null) {
                    c8876t.f37097h.m16507s(bundle);
                    c8876t.f37105p = null;
                }
                if (!callback.onPreparePanel(0, c8876t.f37096g, c8876t.f37097h)) {
                    if (z8 && (interfaceC10458j03 = this.f37153v) != null) {
                        ((ActionBarOverlayLayout) interfaceC10458j03).m10139l(null, this.f37154w);
                    }
                    c8876t.f37097h.m16510v();
                    return false;
                }
                c8876t.f37097h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                c8876t.f37097h.m16510v();
            }
            c8876t.f37100k = true;
            c8876t.f37101l = false;
            this.f37126R = c8876t;
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public final void m14738w() {
        if (this.f37113E) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: x */
    public final void m14739x() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z8 = false;
            if (this.f37145k0 != null && (m14731o(0).f37102m || this.f37156y != null)) {
                z8 = true;
            }
            if (z8 && this.f37146l0 == null) {
                this.f37146l0 = AbstractC8872p.m14713b(this.f37145k0, this);
            } else {
                if (z8 || (onBackInvokedCallback = this.f37146l0) == null) {
                    return;
                }
                AbstractC8872p.m14714c(this.f37145k0, onBackInvokedCallback);
                this.f37146l0 = null;
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
