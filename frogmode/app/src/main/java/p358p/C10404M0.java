package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.frogmode.skeleton.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p132P3.C3509q;
import p134P5.C3540c;
import p241b7.AbstractC6437i;
import p384s.C10817H;
import p384s.C10818I;
import p384s.C10833m;

/* renamed from: p.M0 */
/* loaded from: classes3.dex */
public final class C10404M0 {

    /* renamed from: i */
    public static C10404M0 f44346i;

    /* renamed from: a */
    public WeakHashMap f44348a;

    /* renamed from: b */
    public C10817H f44349b;

    /* renamed from: c */
    public C10818I f44350c;

    /* renamed from: d */
    public final WeakHashMap f44351d = new WeakHashMap(0);

    /* renamed from: e */
    public TypedValue f44352e;

    /* renamed from: f */
    public boolean f44353f;

    /* renamed from: g */
    public C3540c f44354g;

    /* renamed from: h */
    public static final PorterDuff.Mode f44345h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j */
    public static final C10400K0 f44347j = new C10400K0(6);

    /* renamed from: d */
    public static synchronized C10404M0 m16676d() {
        C10404M0 c10404m0;
        synchronized (C10404M0.class) {
            try {
                if (f44346i == null) {
                    C10404M0 c10404m02 = new C10404M0();
                    f44346i = c10404m02;
                    m16678j(c10404m02);
                }
                c10404m0 = f44346i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10404m0;
    }

    /* renamed from: h */
    public static synchronized PorterDuffColorFilter m16677h(int i8, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C10404M0.class) {
            C10400K0 c10400k0 = f44347j;
            c10400k0.getClass();
            int i9 = (31 + i8) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) c10400k0.m17402b(Integer.valueOf(mode.hashCode() + i9));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i8, mode);
            }
        }
        return porterDuffColorFilter;
    }

    /* renamed from: j */
    public static void m16678j(C10404M0 c10404m0) {
        if (Build.VERSION.SDK_INT < 24) {
            c10404m0.m16679a("vector", new C10402L0(3));
            c10404m0.m16679a("animated-vector", new C10402L0(2));
            c10404m0.m16679a("animated-selector", new C10402L0(1));
            c10404m0.m16679a("drawable", new C10402L0(0));
        }
    }

    /* renamed from: a */
    public final void m16679a(String str, C10402L0 c10402l0) {
        if (this.f44349b == null) {
            this.f44349b = new C10817H(0);
        }
        this.f44349b.put(str, c10402l0);
    }

    /* renamed from: b */
    public final synchronized void m16680b(Context context, long j8, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C10833m c10833m = (C10833m) this.f44351d.get(context);
                if (c10833m == null) {
                    c10833m = new C10833m((Object) null);
                    this.f44351d.put(context, c10833m);
                }
                c10833m.m17396g(j8, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final Drawable m16681c(Context context, int i8) {
        if (this.f44352e == null) {
            this.f44352e = new TypedValue();
        }
        TypedValue typedValue = this.f44352e;
        context.getResources().getValue(i8, typedValue, true);
        long j8 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable m16682e = m16682e(context, j8);
        if (m16682e != null) {
            return m16682e;
        }
        LayerDrawable layerDrawable = null;
        if (this.f44354g != null) {
            if (i8 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{m16683f(context, R.drawable.abc_cab_background_internal_bg), m16683f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i8 == R.drawable.abc_ratingbar_material) {
                layerDrawable = C3540c.m6519g(this, context, R.dimen.abc_star_big);
            } else if (i8 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = C3540c.m6519g(this, context, R.dimen.abc_star_medium);
            } else if (i8 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = C3540c.m6519g(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            m16680b(context, j8, layerDrawable);
        }
        return layerDrawable;
    }

    /* renamed from: e */
    public final synchronized Drawable m16682e(Context context, long j8) {
        C10833m c10833m = (C10833m) this.f44351d.get(context);
        if (c10833m == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c10833m.m17393d(j8);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c10833m.m17397h(j8);
        }
        return null;
    }

    /* renamed from: f */
    public final synchronized Drawable m16683f(Context context, int i8) {
        return m16684g(context, i8, false);
    }

    /* renamed from: g */
    public final synchronized Drawable m16684g(Context context, int i8, boolean z8) {
        Drawable m16686k;
        try {
            if (!this.f44353f) {
                this.f44353f = true;
                Drawable m16683f = m16683f(context, R.drawable.abc_vector_test);
                if (m16683f == null || (!(m16683f instanceof C3509q) && !"android.graphics.drawable.VectorDrawable".equals(m16683f.getClass().getName()))) {
                    this.f44353f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            m16686k = m16686k(context, i8);
            if (m16686k == null) {
                m16686k = m16681c(context, i8);
            }
            if (m16686k == null) {
                m16686k = context.getDrawable(i8);
            }
            if (m16686k != null) {
                m16686k = m16688m(context, i8, z8, m16686k);
            }
            if (m16686k != null) {
                AbstractC10464l0.m16776a(m16686k);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m16686k;
    }

    /* renamed from: i */
    public final synchronized ColorStateList m16685i(Context context, int i8) {
        ColorStateList colorStateList;
        C10818I c10818i;
        WeakHashMap weakHashMap = this.f44348a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (c10818i = (C10818I) weakHashMap.get(context)) == null) ? null : (ColorStateList) c10818i.m17378c(i8);
        if (colorStateList == null) {
            C3540c c3540c = this.f44354g;
            if (c3540c != null) {
                colorStateList2 = c3540c.m6525h(context, i8);
            }
            if (colorStateList2 != null) {
                if (this.f44348a == null) {
                    this.f44348a = new WeakHashMap();
                }
                C10818I c10818i2 = (C10818I) this.f44348a.get(context);
                if (c10818i2 == null) {
                    c10818i2 = new C10818I(0);
                    this.f44348a.put(context, c10818i2);
                }
                c10818i2.m17376a(i8, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* renamed from: k */
    public final Drawable m16686k(Context context, int i8) {
        int next;
        C10817H c10817h = this.f44349b;
        if (c10817h == null || c10817h.isEmpty()) {
            return null;
        }
        C10818I c10818i = this.f44350c;
        if (c10818i != null) {
            String str = (String) c10818i.m17378c(i8);
            if ("appcompat_skip_skip".equals(str)) {
                return null;
            }
            if (str != null && this.f44349b.get(str) == null) {
                return null;
            }
        } else {
            this.f44350c = new C10818I(0);
        }
        if (this.f44352e == null) {
            this.f44352e = new TypedValue();
        }
        TypedValue typedValue = this.f44352e;
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        long j8 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable m16682e = m16682e(context, j8);
        if (m16682e != null) {
            return m16682e;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i8);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f44350c.m17376a(i8, name);
                C10402L0 c10402l0 = (C10402L0) this.f44349b.get(name);
                if (c10402l0 != null) {
                    m16682e = c10402l0.m16675a(context, xml, asAttributeSet, context.getTheme());
                }
                if (m16682e != null) {
                    m16682e.setChangingConfigurations(typedValue.changingConfigurations);
                    m16680b(context, j8, m16682e);
                }
            } catch (Exception e3) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e3);
            }
        }
        if (m16682e == null) {
            this.f44350c.m17376a(i8, "appcompat_skip_skip");
        }
        return m16682e;
    }

    /* renamed from: l */
    public final synchronized void m16687l(C3540c c3540c) {
        this.f44354g = c3540c;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f1  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable m16688m(Context context, int i8, boolean z8, Drawable drawable) {
        int i9;
        int i10;
        boolean z9;
        PorterDuffColorFilter m16677h;
        ColorStateList m16685i = m16685i(context, i8);
        PorterDuff.Mode mode = null;
        if (m16685i != null) {
            Drawable m11028R = AbstractC6437i.m11028R(drawable.mutate());
            m11028R.setTintList(m16685i);
            if (this.f44354g != null && i8 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                m11028R.setTintMode(mode);
            }
            return m11028R;
        }
        if (this.f44354g != null) {
            if (i8 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int m16694c = AbstractC10413R0.m16694c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C10479t.f44557b;
                C3540c.m6521k(findDrawableByLayerId, m16694c, mode2);
                C3540c.m6521k(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC10413R0.m16694c(context, R.attr.colorControlNormal), mode2);
                C3540c.m6521k(layerDrawable.findDrawableByLayerId(android.R.id.progress), AbstractC10413R0.m16694c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i8 == R.drawable.abc_ratingbar_material || i8 == R.drawable.abc_ratingbar_indicator_material || i8 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int m16693b = AbstractC10413R0.m16693b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C10479t.f44557b;
                C3540c.m6521k(findDrawableByLayerId2, m16693b, mode3);
                C3540c.m6521k(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC10413R0.m16694c(context, R.attr.colorControlActivated), mode3);
                C3540c.m6521k(layerDrawable2.findDrawableByLayerId(android.R.id.progress), AbstractC10413R0.m16694c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C3540c c3540c = this.f44354g;
        boolean z10 = false;
        if (c3540c != null) {
            PorterDuff.Mode mode4 = C10479t.f44557b;
            if (C3540c.m6516c((int[]) c3540c.f12843m, i8)) {
                i9 = R.attr.colorControlNormal;
            } else if (C3540c.m6516c((int[]) c3540c.f12845o, i8)) {
                i9 = R.attr.colorControlActivated;
            } else {
                if (C3540c.m6516c((int[]) c3540c.f12846p, i8)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else if (i8 == R.drawable.abc_list_divider_mtrl_alpha) {
                    i10 = Math.round(40.8f);
                    i9 = android.R.attr.colorForeground;
                    z9 = true;
                    if (z9) {
                        Drawable mutate = drawable.mutate();
                        int m16694c2 = AbstractC10413R0.m16694c(context, i9);
                        synchronized (C10479t.class) {
                            m16677h = m16677h(m16694c2, mode4);
                        }
                        mutate.setColorFilter(m16677h);
                        if (i10 != -1) {
                            mutate.setAlpha(i10);
                        }
                        z10 = true;
                    }
                } else if (i8 != R.drawable.abc_dialog_material_background) {
                    i9 = 0;
                    i10 = -1;
                    z9 = false;
                    if (z9) {
                    }
                }
                i9 = android.R.attr.colorBackground;
            }
            i10 = -1;
            z9 = true;
            if (z9) {
            }
        }
        if (z10 || !z8) {
            return drawable;
        }
        return null;
    }
}
