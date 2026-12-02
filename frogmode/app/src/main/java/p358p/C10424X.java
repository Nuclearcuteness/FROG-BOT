package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p064H2.C1426f;
import p244c1.AbstractC6456k;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p300i5.C8213r2;
import p307j1.AbstractC8894f;
import p335m2.C10127h;
import p349o.AbstractC10303E;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10968t;
import p417w1.InterfaceC11720k;

/* renamed from: p.X */
/* loaded from: classes3.dex */
public final class C10424X {

    /* renamed from: a */
    public final TextView f44389a;

    /* renamed from: b */
    public C8213r2 f44390b;

    /* renamed from: c */
    public C8213r2 f44391c;

    /* renamed from: d */
    public C8213r2 f44392d;

    /* renamed from: e */
    public C8213r2 f44393e;

    /* renamed from: f */
    public C8213r2 f44394f;

    /* renamed from: g */
    public C8213r2 f44395g;

    /* renamed from: h */
    public C8213r2 f44396h;

    /* renamed from: i */
    public final C10449g0 f44397i;

    /* renamed from: j */
    public int f44398j = 0;

    /* renamed from: k */
    public int f44399k = -1;

    /* renamed from: l */
    public Typeface f44400l;

    /* renamed from: m */
    public boolean f44401m;

    public C10424X(TextView textView) {
        this.f44389a = textView;
        this.f44397i = new C10449g0(textView);
    }

    /* renamed from: c */
    public static C8213r2 m16710c(Context context, C10479t c10479t, int i8) {
        ColorStateList m16685i;
        synchronized (c10479t) {
            m16685i = c10479t.f44559a.m16685i(context, i8);
        }
        if (m16685i == null) {
            return null;
        }
        C8213r2 c8213r2 = new C8213r2(1);
        c8213r2.f35178c = true;
        c8213r2.f35179d = m16685i;
        return c8213r2;
    }

    /* renamed from: a */
    public final void m16711a(Drawable drawable, C8213r2 c8213r2) {
        if (drawable == null || c8213r2 == null) {
            return;
        }
        C10479t.m16792d(drawable, c8213r2, this.f44389a.getDrawableState());
    }

    /* renamed from: b */
    public final void m16712b() {
        C8213r2 c8213r2 = this.f44390b;
        TextView textView = this.f44389a;
        if (c8213r2 != null || this.f44391c != null || this.f44392d != null || this.f44393e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m16711a(compoundDrawables[0], this.f44390b);
            m16711a(compoundDrawables[1], this.f44391c);
            m16711a(compoundDrawables[2], this.f44392d);
            m16711a(compoundDrawables[3], this.f44393e);
        }
        if (this.f44394f == null && this.f44395g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m16711a(compoundDrawablesRelative[0], this.f44394f);
        m16711a(compoundDrawablesRelative[2], this.f44395g);
    }

    /* renamed from: d */
    public final ColorStateList m16713d() {
        C8213r2 c8213r2 = this.f44396h;
        if (c8213r2 != null) {
            return (ColorStateList) c8213r2.f35179d;
        }
        return null;
    }

    /* renamed from: e */
    public final PorterDuff.Mode m16714e() {
        C8213r2 c8213r2 = this.f44396h;
        if (c8213r2 != null) {
            return (PorterDuff.Mode) c8213r2.f35180e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0103  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16715f(AttributeSet attributeSet, int i8) {
        String str;
        boolean z8;
        boolean z9;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        String str2;
        C10479t c10479t;
        int i9;
        C10449g0 c10449g0;
        TypedArray obtainStyledAttributes;
        TypedArray obtainStyledAttributes2;
        Drawable m16793b;
        Drawable m16793b2;
        Drawable m16793b3;
        Drawable m16793b4;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i10;
        float f8;
        int i11;
        ColorStateList colorStateList4;
        int resourceId;
        int[] iArr;
        int resourceId2;
        int length;
        int i12;
        TextView textView = this.f44389a;
        Context context = textView.getContext();
        C10479t m16790a = C10479t.m16790a();
        int[] iArr2 = AbstractC7721a.f31574h;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr2, i8);
        AbstractC10914J.m17773g(textView, textView.getContext(), iArr2, attributeSet, (TypedArray) m16219C.f43375o, i8);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f44390b = m16710c(context, m16790a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f44391c = m16710c(context, m16790a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f44392d = m16710c(context, m16790a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f44393e = m16710c(context, m16790a, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f44394f = m16710c(context, m16790a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f44395g = m16710c(context, m16790a, typedArray.getResourceId(6, 0));
        }
        m16219C.m16223D();
        boolean z10 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr3 = AbstractC7721a.f31588v;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(resourceId3, iArr3);
            C10127h c10127h = new C10127h(context, obtainStyledAttributes3);
            if (z10 || !obtainStyledAttributes3.hasValue(14)) {
                z8 = false;
                z9 = false;
            } else {
                z9 = obtainStyledAttributes3.getBoolean(14, false);
                z8 = true;
            }
            m16722m(context, c10127h);
            int i13 = Build.VERSION.SDK_INT;
            if (i13 < 23) {
                colorStateList = obtainStyledAttributes3.hasValue(3) ? c10127h.m16243v(3) : null;
                colorStateList2 = obtainStyledAttributes3.hasValue(4) ? c10127h.m16243v(4) : null;
                if (obtainStyledAttributes3.hasValue(5)) {
                    colorStateList3 = c10127h.m16243v(5);
                    i12 = 15;
                    str2 = !obtainStyledAttributes3.hasValue(i12) ? obtainStyledAttributes3.getString(i12) : null;
                    str = (i13 >= 26 || !obtainStyledAttributes3.hasValue(13)) ? null : obtainStyledAttributes3.getString(13);
                    c10127h.m16223D();
                } else {
                    i12 = 15;
                }
            } else {
                i12 = 15;
                colorStateList = null;
                colorStateList2 = null;
            }
            colorStateList3 = null;
            if (!obtainStyledAttributes3.hasValue(i12)) {
            }
            if (i13 >= 26) {
            }
            c10127h.m16223D();
        } else {
            str = null;
            z8 = false;
            z9 = false;
            colorStateList = null;
            colorStateList2 = null;
            colorStateList3 = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3, i8, 0);
        C10127h c10127h2 = new C10127h(context, obtainStyledAttributes4);
        if (!z10 && obtainStyledAttributes4.hasValue(14)) {
            z9 = obtainStyledAttributes4.getBoolean(14, false);
            z8 = true;
        }
        boolean z11 = z9;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 < 23) {
            if (obtainStyledAttributes4.hasValue(3)) {
                colorStateList = c10127h2.m16243v(3);
            }
            if (obtainStyledAttributes4.hasValue(4)) {
                colorStateList2 = c10127h2.m16243v(4);
            }
            if (obtainStyledAttributes4.hasValue(5)) {
                colorStateList3 = c10127h2.m16243v(5);
            }
        }
        ColorStateList colorStateList5 = colorStateList;
        ColorStateList colorStateList6 = colorStateList2;
        ColorStateList colorStateList7 = colorStateList3;
        if (obtainStyledAttributes4.hasValue(15)) {
            str2 = obtainStyledAttributes4.getString(15);
        }
        String str3 = str2;
        if (i14 >= 26 && obtainStyledAttributes4.hasValue(13)) {
            str = obtainStyledAttributes4.getString(13);
        }
        if (i14 < 28 || !obtainStyledAttributes4.hasValue(0)) {
            c10479t = m16790a;
        } else {
            c10479t = m16790a;
            if (obtainStyledAttributes4.getDimensionPixelSize(0, -1) == 0) {
                textView.setTextSize(0, 0.0f);
            }
        }
        m16722m(context, c10127h2);
        c10127h2.m16223D();
        if (colorStateList5 != null) {
            textView.setTextColor(colorStateList5);
        }
        if (colorStateList6 != null) {
            textView.setHintTextColor(colorStateList6);
        }
        if (colorStateList7 != null) {
            textView.setLinkTextColor(colorStateList7);
        }
        if (!z10 && z8) {
            textView.setAllCaps(z11);
        }
        Typeface typeface = this.f44400l;
        if (typeface != null) {
            if (this.f44399k == -1) {
                textView.setTypeface(typeface, this.f44398j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            AbstractC10420V.m16704d(textView, str);
        }
        if (str3 != null) {
            if (i14 >= 24) {
                AbstractC10418U.m16700b(textView, AbstractC10418U.m16699a(str3));
            } else {
                i9 = 0;
                textView.setTextLocale(AbstractC10416T.m16698a(str3.split(",")[0]));
                int[] iArr4 = AbstractC7721a.f31575i;
                c10449g0 = this.f44397i;
                Context context2 = c10449g0.f44466j;
                obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr4, i8, i9);
                TextView textView2 = c10449g0.f44465i;
                AbstractC10914J.m17773g(textView2, textView2.getContext(), iArr4, attributeSet, obtainStyledAttributes, i8);
                if (obtainStyledAttributes.hasValue(5)) {
                    c10449g0.f44457a = obtainStyledAttributes.getInt(5, i9);
                }
                float dimension = !obtainStyledAttributes.hasValue(4) ? obtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
                float dimension2 = !obtainStyledAttributes.hasValue(2) ? obtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
                float dimension3 = !obtainStyledAttributes.hasValue(1) ? obtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
                if (obtainStyledAttributes.hasValue(3) && (resourceId2 = obtainStyledAttributes.getResourceId(3, 0)) > 0) {
                    TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId2);
                    length = obtainTypedArray.length();
                    int[] iArr5 = new int[length];
                    if (length > 0) {
                        for (int i15 = 0; i15 < length; i15++) {
                            iArr5[i15] = obtainTypedArray.getDimensionPixelSize(i15, -1);
                        }
                        c10449g0.f44462f = C10449g0.m16737b(iArr5);
                        c10449g0.m16745i();
                    }
                    obtainTypedArray.recycle();
                }
                obtainStyledAttributes.recycle();
                if (c10449g0.m16746j()) {
                    c10449g0.f44457a = 0;
                } else if (c10449g0.f44457a == 1) {
                    if (!c10449g0.f44463g) {
                        DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                        if (dimension2 == -1.0f) {
                            dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                        }
                        if (dimension3 == -1.0f) {
                            dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                        }
                        float f9 = dimension3;
                        if (dimension == -1.0f) {
                            dimension = 1.0f;
                        }
                        c10449g0.m16747k(dimension2, f9, dimension);
                    }
                    c10449g0.m16744h();
                }
                if (AbstractC10462k1.f44507c && c10449g0.f44457a != 0) {
                    iArr = c10449g0.f44462f;
                    if (iArr.length > 0) {
                        if (AbstractC10420V.m16701a(textView) != -1.0f) {
                            AbstractC10420V.m16702b(textView, Math.round(c10449g0.f44460d), Math.round(c10449g0.f44461e), Math.round(c10449g0.f44459c), 0);
                        } else {
                            AbstractC10420V.m16703c(textView, iArr, 0);
                        }
                    }
                }
                obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr4);
                int resourceId4 = obtainStyledAttributes2.getResourceId(8, -1);
                C10479t c10479t2 = c10479t;
                Drawable m16793b5 = resourceId4 == -1 ? c10479t2.m16793b(context, resourceId4) : null;
                int resourceId5 = obtainStyledAttributes2.getResourceId(13, -1);
                m16793b = resourceId5 == -1 ? c10479t2.m16793b(context, resourceId5) : null;
                int resourceId6 = obtainStyledAttributes2.getResourceId(9, -1);
                Drawable m16793b6 = resourceId6 == -1 ? c10479t2.m16793b(context, resourceId6) : null;
                int resourceId7 = obtainStyledAttributes2.getResourceId(6, -1);
                m16793b2 = resourceId7 == -1 ? c10479t2.m16793b(context, resourceId7) : null;
                int resourceId8 = obtainStyledAttributes2.getResourceId(10, -1);
                m16793b3 = resourceId8 == -1 ? c10479t2.m16793b(context, resourceId8) : null;
                int resourceId9 = obtainStyledAttributes2.getResourceId(7, -1);
                m16793b4 = resourceId9 == -1 ? c10479t2.m16793b(context, resourceId9) : null;
                if (m16793b3 == null || m16793b4 != null) {
                    Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                    if (m16793b3 == null) {
                        m16793b3 = compoundDrawablesRelative[0];
                    }
                    if (m16793b == null) {
                        m16793b = compoundDrawablesRelative[1];
                    }
                    if (m16793b4 == null) {
                        m16793b4 = compoundDrawablesRelative[2];
                    }
                    if (m16793b2 == null) {
                        m16793b2 = compoundDrawablesRelative[3];
                    }
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(m16793b3, m16793b, m16793b4, m16793b2);
                } else if (m16793b5 != null || m16793b != null || m16793b6 != null || m16793b2 != null) {
                    Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
                    Drawable drawable = compoundDrawablesRelative2[0];
                    if (drawable == null && compoundDrawablesRelative2[2] == null) {
                        Drawable[] compoundDrawables = textView.getCompoundDrawables();
                        if (m16793b5 == null) {
                            m16793b5 = compoundDrawables[0];
                        }
                        if (m16793b == null) {
                            m16793b = compoundDrawables[1];
                        }
                        if (m16793b6 == null) {
                            m16793b6 = compoundDrawables[2];
                        }
                        if (m16793b2 == null) {
                            m16793b2 = compoundDrawables[3];
                        }
                        textView.setCompoundDrawablesWithIntrinsicBounds(m16793b5, m16793b, m16793b6, m16793b2);
                    } else {
                        if (m16793b == null) {
                            m16793b = compoundDrawablesRelative2[1];
                        }
                        if (m16793b2 == null) {
                            m16793b2 = compoundDrawablesRelative2[3];
                        }
                        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, m16793b, compoundDrawablesRelative2[2], m16793b2);
                    }
                }
                if (obtainStyledAttributes2.hasValue(11)) {
                    if (!obtainStyledAttributes2.hasValue(11) || (resourceId = obtainStyledAttributes2.getResourceId(11, 0)) == 0 || (colorStateList4 = AbstractC6537b.m11484C(context, resourceId)) == null) {
                        colorStateList4 = obtainStyledAttributes2.getColorStateList(11);
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        AbstractC8894f.m14776l(textView, colorStateList4);
                    } else if (textView instanceof InterfaceC11720k) {
                        ((InterfaceC11720k) textView).setSupportCompoundDrawablesTintList(colorStateList4);
                    }
                }
                if (obtainStyledAttributes2.hasValue(12)) {
                    PorterDuff.Mode m16777b = AbstractC10464l0.m16777b(obtainStyledAttributes2.getInt(12, -1), null);
                    if (Build.VERSION.SDK_INT >= 24) {
                        AbstractC8894f.m14777m(textView, m16777b);
                    } else if (textView instanceof InterfaceC11720k) {
                        ((InterfaceC11720k) textView).setSupportCompoundDrawablesTintMode(m16777b);
                    }
                }
                dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(15, -1);
                dimensionPixelSize2 = obtainStyledAttributes2.getDimensionPixelSize(18, -1);
                if (obtainStyledAttributes2.hasValue(19)) {
                    i10 = -1;
                    f8 = -1.0f;
                } else {
                    TypedValue peekValue = obtainStyledAttributes2.peekValue(19);
                    if (peekValue != null && peekValue.type == 5) {
                        int i16 = peekValue.data;
                        int i17 = i16 & 15;
                        f8 = TypedValue.complexToFloat(i16);
                        i11 = i17;
                        i10 = -1;
                        obtainStyledAttributes2.recycle();
                        if (dimensionPixelSize != i10) {
                            AbstractC6456k.m11138v(textView, dimensionPixelSize);
                        }
                        if (dimensionPixelSize2 != i10) {
                            AbstractC6456k.m11139w(textView, dimensionPixelSize2);
                        }
                        if (f8 != -1.0f) {
                            if (i11 == i10) {
                                AbstractC6456k.m11140x(textView, (int) f8);
                                return;
                            } else if (Build.VERSION.SDK_INT >= 34) {
                                AbstractC10968t.m17891d(textView, i11, f8);
                                return;
                            } else {
                                AbstractC6456k.m11140x(textView, Math.round(TypedValue.applyDimension(i11, f8, textView.getResources().getDisplayMetrics())));
                                return;
                            }
                        }
                        return;
                    }
                    i10 = -1;
                    f8 = obtainStyledAttributes2.getDimensionPixelSize(19, -1);
                }
                i11 = -1;
                obtainStyledAttributes2.recycle();
                if (dimensionPixelSize != i10) {
                }
                if (dimensionPixelSize2 != i10) {
                }
                if (f8 != -1.0f) {
                }
            }
        }
        i9 = 0;
        int[] iArr42 = AbstractC7721a.f31575i;
        c10449g0 = this.f44397i;
        Context context22 = c10449g0.f44466j;
        obtainStyledAttributes = context22.obtainStyledAttributes(attributeSet, iArr42, i8, i9);
        TextView textView22 = c10449g0.f44465i;
        AbstractC10914J.m17773g(textView22, textView22.getContext(), iArr42, attributeSet, obtainStyledAttributes, i8);
        if (obtainStyledAttributes.hasValue(5)) {
        }
        if (!obtainStyledAttributes.hasValue(4)) {
        }
        if (!obtainStyledAttributes.hasValue(2)) {
        }
        if (!obtainStyledAttributes.hasValue(1)) {
        }
        if (obtainStyledAttributes.hasValue(3)) {
            TypedArray obtainTypedArray2 = obtainStyledAttributes.getResources().obtainTypedArray(resourceId2);
            length = obtainTypedArray2.length();
            int[] iArr52 = new int[length];
            if (length > 0) {
            }
            obtainTypedArray2.recycle();
        }
        obtainStyledAttributes.recycle();
        if (c10449g0.m16746j()) {
        }
        if (AbstractC10462k1.f44507c) {
            iArr = c10449g0.f44462f;
            if (iArr.length > 0) {
            }
        }
        obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr42);
        int resourceId42 = obtainStyledAttributes2.getResourceId(8, -1);
        C10479t c10479t22 = c10479t;
        if (resourceId42 == -1) {
        }
        int resourceId52 = obtainStyledAttributes2.getResourceId(13, -1);
        if (resourceId52 == -1) {
        }
        int resourceId62 = obtainStyledAttributes2.getResourceId(9, -1);
        if (resourceId62 == -1) {
        }
        int resourceId72 = obtainStyledAttributes2.getResourceId(6, -1);
        if (resourceId72 == -1) {
        }
        int resourceId82 = obtainStyledAttributes2.getResourceId(10, -1);
        if (resourceId82 == -1) {
        }
        int resourceId92 = obtainStyledAttributes2.getResourceId(7, -1);
        if (resourceId92 == -1) {
        }
        if (m16793b3 == null) {
        }
        Drawable[] compoundDrawablesRelative3 = textView.getCompoundDrawablesRelative();
        if (m16793b3 == null) {
        }
        if (m16793b == null) {
        }
        if (m16793b4 == null) {
        }
        if (m16793b2 == null) {
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(m16793b3, m16793b, m16793b4, m16793b2);
        if (obtainStyledAttributes2.hasValue(11)) {
        }
        if (obtainStyledAttributes2.hasValue(12)) {
        }
        dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(15, -1);
        dimensionPixelSize2 = obtainStyledAttributes2.getDimensionPixelSize(18, -1);
        if (obtainStyledAttributes2.hasValue(19)) {
        }
        i11 = -1;
        obtainStyledAttributes2.recycle();
        if (dimensionPixelSize != i10) {
        }
        if (dimensionPixelSize2 != i10) {
        }
        if (f8 != -1.0f) {
        }
    }

    /* renamed from: g */
    public final void m16716g(Context context, int i8) {
        String string;
        ColorStateList m16243v;
        ColorStateList m16243v2;
        ColorStateList m16243v3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i8, AbstractC7721a.f31588v);
        C10127h c10127h = new C10127h(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f44389a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 23) {
            if (obtainStyledAttributes.hasValue(3) && (m16243v3 = c10127h.m16243v(3)) != null) {
                textView.setTextColor(m16243v3);
            }
            if (obtainStyledAttributes.hasValue(5) && (m16243v2 = c10127h.m16243v(5)) != null) {
                textView.setLinkTextColor(m16243v2);
            }
            if (obtainStyledAttributes.hasValue(4) && (m16243v = c10127h.m16243v(4)) != null) {
                textView.setHintTextColor(m16243v);
            }
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m16722m(context, c10127h);
        if (i9 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            AbstractC10420V.m16704d(textView, string);
        }
        c10127h.m16223D();
        Typeface typeface = this.f44400l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f44398j);
        }
    }

    /* renamed from: h */
    public final void m16717h(int i8, int i9, int i10, int i11) {
        C10449g0 c10449g0 = this.f44397i;
        if (c10449g0.m16746j()) {
            DisplayMetrics displayMetrics = c10449g0.f44466j.getResources().getDisplayMetrics();
            c10449g0.m16747k(TypedValue.applyDimension(i11, i8, displayMetrics), TypedValue.applyDimension(i11, i9, displayMetrics), TypedValue.applyDimension(i11, i10, displayMetrics));
            if (c10449g0.m16744h()) {
                c10449g0.m16740a();
            }
        }
    }

    /* renamed from: i */
    public final void m16718i(int[] iArr, int i8) {
        C10449g0 c10449g0 = this.f44397i;
        if (c10449g0.m16746j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i8 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c10449g0.f44466j.getResources().getDisplayMetrics();
                    for (int i9 = 0; i9 < length; i9++) {
                        iArr2[i9] = Math.round(TypedValue.applyDimension(i8, iArr[i9], displayMetrics));
                    }
                }
                c10449g0.f44462f = C10449g0.m16737b(iArr2);
                if (!c10449g0.m16745i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c10449g0.f44463g = false;
            }
            if (c10449g0.m16744h()) {
                c10449g0.m16740a();
            }
        }
    }

    /* renamed from: j */
    public final void m16719j(int i8) {
        C10449g0 c10449g0 = this.f44397i;
        if (c10449g0.m16746j()) {
            if (i8 == 0) {
                c10449g0.f44457a = 0;
                c10449g0.f44460d = -1.0f;
                c10449g0.f44461e = -1.0f;
                c10449g0.f44459c = -1.0f;
                c10449g0.f44462f = new int[0];
                c10449g0.f44458b = false;
                return;
            }
            if (i8 != 1) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c10449g0.f44466j.getResources().getDisplayMetrics();
            c10449g0.m16747k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c10449g0.m16744h()) {
                c10449g0.m16740a();
            }
        }
    }

    /* renamed from: k */
    public final void m16720k(ColorStateList colorStateList) {
        if (this.f44396h == null) {
            this.f44396h = new C8213r2(1);
        }
        C8213r2 c8213r2 = this.f44396h;
        c8213r2.f35179d = colorStateList;
        c8213r2.f35178c = colorStateList != null;
        this.f44390b = c8213r2;
        this.f44391c = c8213r2;
        this.f44392d = c8213r2;
        this.f44393e = c8213r2;
        this.f44394f = c8213r2;
        this.f44395g = c8213r2;
    }

    /* renamed from: l */
    public final void m16721l(PorterDuff.Mode mode) {
        if (this.f44396h == null) {
            this.f44396h = new C8213r2(1);
        }
        C8213r2 c8213r2 = this.f44396h;
        c8213r2.f35180e = mode;
        c8213r2.f35177b = mode != null;
        this.f44390b = c8213r2;
        this.f44391c = c8213r2;
        this.f44392d = c8213r2;
        this.f44393e = c8213r2;
        this.f44394f = c8213r2;
        this.f44395g = c8213r2;
    }

    /* renamed from: m */
    public final void m16722m(Context context, C10127h c10127h) {
        String string;
        int i8 = this.f44398j;
        TypedArray typedArray = (TypedArray) c10127h.f43375o;
        this.f44398j = typedArray.getInt(2, i8);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int i10 = typedArray.getInt(11, -1);
            this.f44399k = i10;
            if (i10 != -1) {
                this.f44398j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f44401m = false;
                int i11 = typedArray.getInt(1, 1);
                if (i11 == 1) {
                    this.f44400l = Typeface.SANS_SERIF;
                    return;
                } else if (i11 == 2) {
                    this.f44400l = Typeface.SERIF;
                    return;
                } else {
                    if (i11 != 3) {
                        return;
                    }
                    this.f44400l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f44400l = null;
        int i12 = typedArray.hasValue(12) ? 12 : 10;
        int i13 = this.f44399k;
        int i14 = this.f44398j;
        if (!context.isRestricted()) {
            try {
                Typeface m16246y = c10127h.m16246y(i12, this.f44398j, new C1426f(this, i13, i14, new WeakReference(this.f44389a)));
                if (m16246y != null) {
                    if (i9 < 28 || this.f44399k == -1) {
                        this.f44400l = m16246y;
                    } else {
                        this.f44400l = AbstractC10422W.m16705a(Typeface.create(m16246y, 0), this.f44399k, (this.f44398j & 2) != 0);
                    }
                }
                this.f44401m = this.f44400l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f44400l != null || (string = typedArray.getString(i12)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f44399k == -1) {
            this.f44400l = Typeface.create(string, this.f44398j);
        } else {
            this.f44400l = AbstractC10422W.m16705a(Typeface.create(string, 0), this.f44399k, (this.f44398j & 2) != 0);
        }
    }
}
