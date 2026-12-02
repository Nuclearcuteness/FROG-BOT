package p394t1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p304j$.util.Objects;
import p307j1.AbstractC8902n;
import p333m0.AbstractC10108l;
import p334m1.C10110b;

/* renamed from: t1.f0 */
/* loaded from: classes.dex */
public abstract class AbstractC10941f0 extends C10951k0 {

    /* renamed from: h */
    public static boolean f46558h = false;

    /* renamed from: i */
    public static Method f46559i;

    /* renamed from: j */
    public static Class f46560j;

    /* renamed from: k */
    public static Field f46561k;

    /* renamed from: l */
    public static Field f46562l;

    /* renamed from: c */
    public final WindowInsets f46563c;

    /* renamed from: d */
    public C10110b[] f46564d;

    /* renamed from: e */
    public C10110b f46565e;

    /* renamed from: f */
    public C10955m0 f46566f;

    /* renamed from: g */
    public C10110b f46567g;

    public AbstractC10941f0(C10955m0 c10955m0, WindowInsets windowInsets) {
        super(c10955m0);
        this.f46565e = null;
        this.f46563c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: t */
    private C10110b m17835t(int i8, boolean z8) {
        C10110b c10110b = C10110b.f43289e;
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i8 & i9) != 0) {
                c10110b = C10110b.m16170a(c10110b, m17848u(i9, z8));
            }
        }
        return c10110b;
    }

    /* renamed from: v */
    private C10110b m17836v() {
        C10955m0 c10955m0 = this.f46566f;
        return c10955m0 != null ? c10955m0.f46590a.mo17853i() : C10110b.f43289e;
    }

    /* renamed from: w */
    private C10110b m17837w(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f46558h) {
            m17838y();
        }
        Method method = f46559i;
        if (method != null && f46560j != null && f46561k != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f46561k.get(f46562l.get(invoke));
                if (rect != null) {
                    return C10110b.m16171b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e3) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: y */
    private static void m17838y() {
        try {
            f46559i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f46560j = cls;
            f46561k = cls.getDeclaredField("mVisibleInsets");
            f46562l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f46561k.setAccessible(true);
            f46562l.setAccessible(true);
        } catch (ReflectiveOperationException e3) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
        }
        f46558h = true;
    }

    @Override // p394t1.C10951k0
    /* renamed from: d */
    public void mo17839d(View view) {
        C10110b m17837w = m17837w(view);
        if (m17837w == null) {
            m17837w = C10110b.f43289e;
        }
        m17850z(m17837w);
    }

    @Override // p394t1.C10951k0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f46567g, ((AbstractC10941f0) obj).f46567g);
        }
        return false;
    }

    @Override // p394t1.C10951k0
    /* renamed from: f */
    public C10110b mo17840f(int i8) {
        return m17835t(i8, false);
    }

    @Override // p394t1.C10951k0
    /* renamed from: g */
    public C10110b mo17841g(int i8) {
        return m17835t(i8, true);
    }

    @Override // p394t1.C10951k0
    /* renamed from: k */
    public final C10110b mo17842k() {
        if (this.f46565e == null) {
            WindowInsets windowInsets = this.f46563c;
            this.f46565e = C10110b.m16171b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f46565e;
    }

    @Override // p394t1.C10951k0
    /* renamed from: m */
    public C10955m0 mo17843m(int i8, int i9, int i10, int i11) {
        C10955m0 m17875c = C10955m0.m17875c(null, this.f46563c);
        int i12 = Build.VERSION.SDK_INT;
        AbstractC10939e0 c10937d0 = i12 >= 30 ? new C10937d0(m17875c) : i12 >= 29 ? new C10933b0(m17875c) : new C10931a0(m17875c);
        c10937d0.mo17799g(C10955m0.m17874a(mo17842k(), i8, i9, i10, i11));
        c10937d0.mo17798e(C10955m0.m17874a(mo17853i(), i8, i9, i10, i11));
        return c10937d0.mo17797b();
    }

    @Override // p394t1.C10951k0
    /* renamed from: o */
    public boolean mo17844o() {
        return this.f46563c.isRound();
    }

    @Override // p394t1.C10951k0
    @SuppressLint({"WrongConstant"})
    /* renamed from: p */
    public boolean mo17845p(int i8) {
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i8 & i9) != 0 && !m17849x(i9)) {
                return false;
            }
        }
        return true;
    }

    @Override // p394t1.C10951k0
    /* renamed from: q */
    public void mo17846q(C10110b[] c10110bArr) {
        this.f46564d = c10110bArr;
    }

    @Override // p394t1.C10951k0
    /* renamed from: r */
    public void mo17847r(C10955m0 c10955m0) {
        this.f46566f = c10955m0;
    }

    /* renamed from: u */
    public C10110b m17848u(int i8, boolean z8) {
        C10110b mo17853i;
        int i9;
        if (i8 == 1) {
            return z8 ? C10110b.m16171b(0, Math.max(m17836v().f43291b, mo17842k().f43291b), 0, 0) : C10110b.m16171b(0, mo17842k().f43291b, 0, 0);
        }
        if (i8 == 2) {
            if (z8) {
                C10110b m17836v = m17836v();
                C10110b mo17853i2 = mo17853i();
                return C10110b.m16171b(Math.max(m17836v.f43290a, mo17853i2.f43290a), 0, Math.max(m17836v.f43292c, mo17853i2.f43292c), Math.max(m17836v.f43293d, mo17853i2.f43293d));
            }
            C10110b mo17842k = mo17842k();
            C10955m0 c10955m0 = this.f46566f;
            mo17853i = c10955m0 != null ? c10955m0.f46590a.mo17853i() : null;
            int i10 = mo17842k.f43293d;
            if (mo17853i != null) {
                i10 = Math.min(i10, mo17853i.f43293d);
            }
            return C10110b.m16171b(mo17842k.f43290a, 0, mo17842k.f43292c, i10);
        }
        C10110b c10110b = C10110b.f43289e;
        if (i8 == 8) {
            C10110b[] c10110bArr = this.f46564d;
            mo17853i = c10110bArr != null ? c10110bArr[AbstractC10108l.m16130i0(8)] : null;
            if (mo17853i != null) {
                return mo17853i;
            }
            C10110b mo17842k2 = mo17842k();
            C10110b m17836v2 = m17836v();
            int i11 = mo17842k2.f43293d;
            if (i11 > m17836v2.f43293d) {
                return C10110b.m16171b(0, 0, 0, i11);
            }
            C10110b c10110b2 = this.f46567g;
            if (c10110b2 != null && !c10110b2.equals(c10110b) && (i9 = this.f46567g.f43293d) > m17836v2.f43293d) {
                return C10110b.m16171b(0, 0, 0, i9);
            }
        } else {
            if (i8 == 16) {
                return mo17863j();
            }
            if (i8 == 32) {
                return mo17862h();
            }
            if (i8 == 64) {
                return mo17864l();
            }
            if (i8 == 128) {
                C10955m0 c10955m02 = this.f46566f;
                C10946i mo17861e = c10955m02 != null ? c10955m02.f46590a.mo17861e() : mo17861e();
                if (mo17861e != null) {
                    int i12 = Build.VERSION.SDK_INT;
                    return C10110b.m16171b(i12 >= 28 ? AbstractC8902n.m14839f(mo17861e.f46577a) : 0, i12 >= 28 ? AbstractC8902n.m14841h(mo17861e.f46577a) : 0, i12 >= 28 ? AbstractC8902n.m14840g(mo17861e.f46577a) : 0, i12 >= 28 ? AbstractC8902n.m14838e(mo17861e.f46577a) : 0);
                }
            }
        }
        return c10110b;
    }

    /* renamed from: x */
    public boolean m17849x(int i8) {
        if (i8 != 1 && i8 != 2) {
            if (i8 == 4) {
                return false;
            }
            if (i8 != 8 && i8 != 128) {
                return true;
            }
        }
        return !m17848u(i8, false).equals(C10110b.f43289e);
    }

    /* renamed from: z */
    public void m17850z(C10110b c10110b) {
        this.f46567g = c10110b;
    }
}
