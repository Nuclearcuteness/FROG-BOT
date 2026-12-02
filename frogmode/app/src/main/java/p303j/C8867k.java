package p303j;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.frogmode.skeleton.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p316k1.AbstractC8970b;
import p334m1.C10110b;
import p349o.InterfaceC10328x;
import p349o.MenuC10317m;
import p358p.AbstractC10459j1;
import p358p.AbstractC10462k1;
import p358p.InterfaceC10455i0;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10939e0;
import p394t1.AbstractC10974z;
import p394t1.C10931a0;
import p394t1.C10933b0;
import p394t1.C10937d0;
import p394t1.C10951k0;
import p394t1.C10955m0;
import p394t1.InterfaceC10956n;

/* renamed from: j.k */
/* loaded from: classes3.dex */
public final class C8867k implements InterfaceC10956n, InterfaceC10455i0, InterfaceC10328x {

    /* renamed from: m */
    public final /* synthetic */ int f37075m;

    /* renamed from: n */
    public final /* synthetic */ LayoutInflaterFactory2C8877u f37076n;

    public /* synthetic */ C8867k(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, int i8) {
        this.f37075m = i8;
        this.f37076n = layoutInflaterFactory2C8877u;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d2  */
    @Override // p394t1.InterfaceC10956n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10955m0 mo553a(View view, C10955m0 c10955m0) {
        int i8;
        boolean z8;
        View view2;
        C10955m0 c10955m02;
        WindowInsets m17876b;
        boolean z9;
        Object[] objArr;
        int i9;
        int i10;
        int i11;
        boolean z10;
        Context context;
        View view3;
        View view4;
        C10951k0 c10951k0 = c10955m0.f46590a;
        int i12 = c10951k0.mo17842k().f43291b;
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37076n;
        layoutInflaterFactory2C8877u.getClass();
        int i13 = c10951k0.mo17842k().f43291b;
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C8877u.f37157z;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i8 = 0;
            z8 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C8877u.f37157z.getLayoutParams();
            if (layoutInflaterFactory2C8877u.f37157z.isShown()) {
                if (layoutInflaterFactory2C8877u.f37142h0 == null) {
                    layoutInflaterFactory2C8877u.f37142h0 = new Rect();
                    layoutInflaterFactory2C8877u.f37143i0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C8877u.f37142h0;
                Rect rect2 = layoutInflaterFactory2C8877u.f37143i0;
                boolean z11 = true;
                rect.set(c10951k0.mo17842k().f43290a, c10951k0.mo17842k().f43291b, c10951k0.mo17842k().f43292c, c10951k0.mo17842k().f43293d);
                ViewGroup viewGroup = layoutInflaterFactory2C8877u.f37114F;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z12 = AbstractC10462k1.f44505a;
                    AbstractC10459j1.m16758a(viewGroup, rect, rect2);
                } else {
                    if (!AbstractC10462k1.f44505a) {
                        AbstractC10462k1.f44505a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            AbstractC10462k1.f44506b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                AbstractC10462k1.f44506b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = AbstractC10462k1.f44506b;
                    if (method != null) {
                        try {
                            objArr = new Object[2];
                            objArr[0] = rect;
                            z11 = true;
                        } catch (Exception e3) {
                            e = e3;
                            z11 = true;
                        }
                        try {
                            objArr[1] = rect2;
                            method.invoke(viewGroup, objArr);
                        } catch (Exception e8) {
                            e = e8;
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                            i9 = rect.top;
                            i10 = rect.left;
                            i11 = rect.right;
                            C10955m0 m17770d = AbstractC10914J.m17770d(layoutInflaterFactory2C8877u.f37114F);
                            if (m17770d != null) {
                            }
                            if (m17770d != null) {
                            }
                            if (marginLayoutParams.topMargin != i9) {
                            }
                            marginLayoutParams.topMargin = i9;
                            marginLayoutParams.leftMargin = i10;
                            marginLayoutParams.rightMargin = i11;
                            z10 = true;
                            context = layoutInflaterFactory2C8877u.f37148q;
                            if (i9 > 0) {
                            }
                            view3 = layoutInflaterFactory2C8877u.f37116H;
                            if (view3 != null) {
                            }
                            view4 = layoutInflaterFactory2C8877u.f37116H;
                            if (view4 == null) {
                            }
                            if (z11) {
                                View view5 = layoutInflaterFactory2C8877u.f37116H;
                                view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) == 0 ? AbstractC8970b.m15037v(context, R.color.abc_decor_view_status_guard_light) : AbstractC8970b.m15037v(context, R.color.abc_decor_view_status_guard));
                            }
                            if (!layoutInflaterFactory2C8877u.f37121M) {
                                i13 = 0;
                            }
                            z8 = z11;
                            z9 = z10;
                            i8 = 0;
                            if (z9) {
                            }
                            view2 = layoutInflaterFactory2C8877u.f37116H;
                            if (view2 != null) {
                            }
                            if (i12 == i13) {
                            }
                            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                            m17876b = c10955m02.m17876b();
                            if (m17876b != null) {
                            }
                        }
                    } else {
                        z11 = true;
                    }
                }
                i9 = rect.top;
                i10 = rect.left;
                i11 = rect.right;
                C10955m0 m17770d2 = AbstractC10914J.m17770d(layoutInflaterFactory2C8877u.f37114F);
                int i14 = m17770d2 != null ? 0 : m17770d2.f46590a.mo17842k().f43290a;
                int i15 = m17770d2 != null ? 0 : m17770d2.f46590a.mo17842k().f43292c;
                if (marginLayoutParams.topMargin != i9 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11) {
                    z10 = false;
                } else {
                    marginLayoutParams.topMargin = i9;
                    marginLayoutParams.leftMargin = i10;
                    marginLayoutParams.rightMargin = i11;
                    z10 = true;
                }
                context = layoutInflaterFactory2C8877u.f37148q;
                if (i9 > 0 || layoutInflaterFactory2C8877u.f37116H != null) {
                    view3 = layoutInflaterFactory2C8877u.f37116H;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i16 = marginLayoutParams2.height;
                        int i17 = marginLayoutParams.topMargin;
                        if (i16 != i17 || marginLayoutParams2.leftMargin != i14 || marginLayoutParams2.rightMargin != i15) {
                            marginLayoutParams2.height = i17;
                            marginLayoutParams2.leftMargin = i14;
                            marginLayoutParams2.rightMargin = i15;
                            layoutInflaterFactory2C8877u.f37116H.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view6 = new View(context);
                    layoutInflaterFactory2C8877u.f37116H = view6;
                    view6.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i14;
                    layoutParams.rightMargin = i15;
                    layoutInflaterFactory2C8877u.f37114F.addView(layoutInflaterFactory2C8877u.f37116H, -1, layoutParams);
                }
                view4 = layoutInflaterFactory2C8877u.f37116H;
                if (view4 == null) {
                    z11 = false;
                }
                if (z11 && view4.getVisibility() != 0) {
                    View view52 = layoutInflaterFactory2C8877u.f37116H;
                    view52.setBackgroundColor((view52.getWindowSystemUiVisibility() & 8192) == 0 ? AbstractC8970b.m15037v(context, R.color.abc_decor_view_status_guard_light) : AbstractC8970b.m15037v(context, R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C8877u.f37121M && z11) {
                    i13 = 0;
                }
                z8 = z11;
                z9 = z10;
                i8 = 0;
            } else {
                z9 = true;
                i8 = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z8 = false;
                } else {
                    z8 = false;
                    z9 = false;
                }
            }
            if (z9) {
                layoutInflaterFactory2C8877u.f37157z.setLayoutParams(marginLayoutParams);
            }
        }
        view2 = layoutInflaterFactory2C8877u.f37116H;
        if (view2 != null) {
            if (!z8) {
                i8 = 8;
            }
            view2.setVisibility(i8);
        }
        if (i12 == i13) {
            int i18 = c10951k0.mo17842k().f43290a;
            int i19 = c10951k0.mo17842k().f43292c;
            int i20 = c10951k0.mo17842k().f43293d;
            int i21 = Build.VERSION.SDK_INT;
            AbstractC10939e0 c10937d0 = i21 >= 30 ? new C10937d0(c10955m0) : i21 >= 29 ? new C10933b0(c10955m0) : new C10931a0(c10955m0);
            c10937d0.mo17799g(C10110b.m16171b(i18, i13, i19, i20));
            c10955m02 = c10937d0.mo17797b();
        } else {
            c10955m02 = c10955m0;
        }
        WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
        m17876b = c10955m02.m17876b();
        if (m17876b != null) {
            return c10955m02;
        }
        WindowInsets m17895b = AbstractC10974z.m17895b(view, m17876b);
        return !m17895b.equals(m17876b) ? C10955m0.m17875c(view, m17895b) : c10955m02;
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: e */
    public void mo14704e(MenuC10317m menuC10317m, boolean z8) {
        C8876t c8876t;
        switch (this.f37075m) {
            case 2:
                this.f37076n.m14723g(menuC10317m);
                break;
            default:
                MenuC10317m mo16477k = menuC10317m.mo16477k();
                int i8 = 0;
                boolean z9 = mo16477k != menuC10317m;
                if (z9) {
                    menuC10317m = mo16477k;
                }
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37076n;
                C8876t[] c8876tArr = layoutInflaterFactory2C8877u.f37125Q;
                int length = c8876tArr != null ? c8876tArr.length : 0;
                while (true) {
                    if (i8 >= length) {
                        c8876t = null;
                    } else {
                        c8876t = c8876tArr[i8];
                        if (c8876t == null || c8876t.f37097h != menuC10317m) {
                            i8++;
                        }
                    }
                }
                if (c8876t != null) {
                    if (!z9) {
                        layoutInflaterFactory2C8877u.m14724h(c8876t, z8);
                        break;
                    } else {
                        layoutInflaterFactory2C8877u.m14722f(c8876t.f37090a, c8876t, mo16477k);
                        layoutInflaterFactory2C8877u.m14724h(c8876t, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: v */
    public boolean mo14705v(MenuC10317m menuC10317m) {
        Window.Callback callback;
        switch (this.f37075m) {
            case 2:
                Window.Callback callback2 = this.f37076n.f37149r.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, menuC10317m);
                    break;
                }
                break;
            default:
                if (menuC10317m == menuC10317m.mo16477k()) {
                    LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37076n;
                    if (layoutInflaterFactory2C8877u.f37119K && (callback = layoutInflaterFactory2C8877u.f37149r.getCallback()) != null && !layoutInflaterFactory2C8877u.f37130V) {
                        callback.onMenuOpened(108, menuC10317m);
                        break;
                    }
                }
                break;
        }
        return true;
    }
}
