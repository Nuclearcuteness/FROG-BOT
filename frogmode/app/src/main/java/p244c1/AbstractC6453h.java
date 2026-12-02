package p244c1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.Window;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.widget.PopupWindow;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.WatchedFilter;
import com.frogmode.skeleton.ListeningService;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0224d;
import p008B.C0265x0;
import p009B0.AbstractC0276G;
import p009B0.C0293j;
import p009B0.C0305v;
import p041E6.C0900B;
import p041E6.C0910i;
import p041E6.C0913l;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.C1519c;
import p070I0.AbstractC1652w0;
import p091K4.C2620t4;
import p097L1.AbstractC2789f;
import p106M1.AbstractC2997b;
import p109M4.C3021Q;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p133P4.C3510a;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p150R4.AbstractC3918m0;
import p150R4.C3850Y0;
import p150R4.C3859a1;
import p150R4.C3861a3;
import p159S4.C4079I;
import p159S4.C4192u1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.C4272L3;
import p162T.C4370i0;
import p170U.C4592D;
import p172U1.AbstractC4668T;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4711s;
import p172U1.InterfaceC4703o;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p181V1.AbstractC4878a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5047h;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5280L;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p244c1.AbstractC6453h;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p248c5.C6554s;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.AbstractC7000k;
import p264e5.C6996i;
import p264e5.C6998j;
import p264e5.C7002l;
import p264e5.C7004m;
import p264e5.C7006n;
import p266e7.AbstractC7049p;
import p270f2.C7123e0;
import p270f2.InterfaceC7096H;
import p275f7.EnumC7327c;
import p278g1.C7388o;
import p282g5.AbstractC7502h;
import p282g5.C7503i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7998V2;
import p300i5.AbstractC8294z3;
import p300i5.C8103g2;
import p300i5.C8261w0;
import p300i5.C8264w3;
import p300i5.C8274x3;
import p301i6.AbstractC8318Q;
import p304j$.util.Objects;
import p306j0.C8883a;
import p306j0.C8885c;
import p306j0.C8886d;
import p306j0.C8888f;
import p307j1.AbstractC8894f;
import p307j1.AbstractC8900l;
import p316k1.AbstractC8970b;
import p320k5.C9180U6;
import p320k5.C9301h3;
import p320k5.EnumC9062H4;
import p322k7.C9492O;
import p322k7.C9528m0;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9524k0;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9854d2;
import p329l5.C9718O3;
import p329l5.C9927l2;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p358p.C10379A;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p396t3.C11122w;
import p407v.AbstractC11371g;
import p414v7.C11588d;
import p423w7.C11862s;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;

/* renamed from: c1.h */
/* loaded from: classes3.dex */
public abstract class AbstractC6453h {

    /* renamed from: a */
    public static volatile String f25987a;

    /* renamed from: b */
    public static Method f25988b;

    /* renamed from: c */
    public static boolean f25989c;

    /* renamed from: d */
    public static Field f25990d;

    /* renamed from: e */
    public static boolean f25991e;

    /* renamed from: A */
    public static final void m11072A(C8883a c8883a, SparseArray sparseArray) {
        int size = sparseArray.size();
        for (int i8 = 0; i8 < size; i8++) {
            int keyAt = sparseArray.keyAt(i8);
            AutofillValue m8057q = AbstractC4878a.m8057q(sparseArray.get(keyAt));
            C8886d c8886d = C8886d.f37181a;
            if (c8886d.m14753d(m8057q)) {
                C8888f c8888f = c8883a.f37178b;
                c8886d.m14758i(m8057q).toString();
                if (c8888f.f37183a.get(Integer.valueOf(keyAt)) != null) {
                    throw new ClassCastException();
                }
            } else {
                if (c8886d.m14751b(m8057q)) {
                    throw new C0910i("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (c8886d.m14752c(m8057q)) {
                    throw new C0910i("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (c8886d.m14754e(m8057q)) {
                    throw new C0910i("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    /* renamed from: B */
    public static final void m11073B(C8883a c8883a, ViewStructure viewStructure) {
        C8885c c8885c = C8885c.f37180a;
        int m14746a = c8885c.m14746a(viewStructure, c8883a.f37178b.f37183a.size());
        for (Map.Entry entry : c8883a.f37178b.f37183a.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            int i8 = m14746a;
            ViewStructure m14747b = c8885c.m14747b(viewStructure, i8);
            if (m14747b != null) {
                C8886d c8886d = C8886d.f37181a;
                AutofillId m14750a = c8886d.m14750a(viewStructure);
                AbstractC5444k.m9025e(m14750a);
                c8886d.m14756g(m14747b, m14750a, intValue);
                c8885c.m14749d(m14747b, intValue, c8883a.f37177a.getContext().getPackageName(), null, null);
                c8886d.m14757h(m14747b, 1);
                throw null;
            }
            m14746a = i8 + 1;
        }
    }

    /* renamed from: C */
    public static void m11074C(Window window, boolean z8) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z8 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    /* renamed from: D */
    public static void m11075D(C10379A c10379a, boolean z8) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC8894f.m14782r(c10379a, z8);
            return;
        }
        if (!f25991e) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f25990d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e3);
            }
            f25991e = true;
        }
        Field field = f25990d;
        if (field != null) {
            try {
                field.set(c10379a, Boolean.valueOf(z8));
            } catch (IllegalAccessException e8) {
                Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e8);
            }
        }
    }

    /* renamed from: E */
    public static void m11076E(PopupWindow popupWindow, int i8) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC8894f.m14783s(popupWindow, i8);
            return;
        }
        if (!f25989c) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f25988b = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f25989c = true;
        }
        Method method = f25988b;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i8));
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: F */
    public static final void m11077F(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: G */
    public static final void m11078G(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: H */
    public static Bitmap m11079H(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && intrinsicHeight == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, intrinsicHeight, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i8 = bounds.left;
        int i9 = bounds.top;
        int i10 = bounds.right;
        int i11 = bounds.bottom;
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(createBitmap));
        drawable.setBounds(i8, i9, i10, i11);
        return createBitmap;
    }

    /* renamed from: I */
    public static int m11080I(int i8) {
        return (int) (Integer.rotateLeft((int) (i8 * (-862048943)), 15) * 461845907);
    }

    /* renamed from: a */
    public static final void m11081a(long j8, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1444693471);
        int i9 = (c5155q.m8518f(j8) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C2620t4(13, j8);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a((i9 >> 3) & 14, (InterfaceC5042c) m8497O, c5155q, interfaceC7738q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7002l(j8, interfaceC7738q, i8, 0);
        }
    }

    /* renamed from: b */
    public static final void m11082b(InterfaceC5040a interfaceC5040a, C7735n c7735n, C5155q c5155q, int i8) {
        C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q2.m8509a0(-1485310050);
        if (((i8 | (c5155q2.m8524i(interfaceC5040a) ? 4 : 2) | 48) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            long j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
            float f8 = 18;
            C1519c m9664c = AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10214e(c7735n3, 1.0f), m9664c), AbstractC10513V.m16895e(4278718233L), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.65f, j8), m9664c), AbstractC3692p.m6858c(c5155q2), m9664c, 0.0f, c5155q2, 0, 4), false, null, null, interfaceC5040a, 7);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10179e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            m11081a(j8, C6076b.f24403a.m10202b(), c5155q2, 0);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c7735n3, 1.0f), f8);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(14), C7723b.f31609w, c5155q2, 54);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10197h);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            AbstractC4239F0.m7398b(AbstractC5852a.m9644G(), null, AbstractC6079e.m10221l(c7735n3, 36), j8, c5155q2, 432, 0);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n3);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
            long j9 = C10548x.f44717e;
            C4871t c4871t = C4871t.f19476w;
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("DISCOVERY DECK", null, j9, 0L, c4871t, null, AbstractC3488b.m6368I(1), null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16147h, c5155q, 12779910, 0, 65370);
            AbstractC4237E3.m7395b("Classics. High scores. Your own saved searches.", null, AbstractC10513V.m16895e(4290431183L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 390, 0, 65530);
            AbstractC4237E3.m7395b("PRESS START  ↗", AbstractC6075a.m10201l(c7735n3, 0.0f, 8, 0.0f, 0.0f, 13), j8, AbstractC3488b.m6368I(11), C4871t.f19475v, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 199734, 0, 130960);
            c5155q2 = c5155q;
            AbstractC5147m.m8422A(c5155q2, true, true, true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(interfaceC5040a, (Object) c7735n2, i8, 14);
        }
    }

    /* renamed from: c */
    public static final void m11083c(DiscoverFilters discoverFilters, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        Object m7903z;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C7006n c7006n;
        C7006n c7006n2;
        boolean z9;
        Object c3510a;
        long j8;
        AbstractC5444k.m9028h(discoverFilters, "filters");
        AbstractC5444k.m9028h(interfaceC5042c, "onApply");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(669116296);
        int i9 = (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | i8 | (c5155q.m8524i(discoverFilters) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(-1633490746);
            int i10 = i9 & 112;
            boolean m8520g = c5155q.m8520g(context) | (i10 == 32);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = new C6998j(context, z8);
                c5155q.m8525i0(m8497O);
            }
            C6998j c6998j = (C6998j) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(c6998j);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8520g2 || m8497O2 == obj) {
                String string = c6998j.f28183a.getString("cartridges", null);
                C11862s c11862s = AbstractC7000k.f28187a;
                Object obj2 = C1157z.f3959m;
                if (string != null) {
                    try {
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (string.length() <= 100000) {
                        C11862s c11862s2 = AbstractC7000k.f28187a;
                        c11862s2.getClass();
                        Iterable iterable = (Iterable) c11862s2.m19038b(string, new C11588d(C6996i.Companion.serializer(), 0));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : iterable) {
                            C6996i c6996i = (C6996i) obj3;
                            if (!AbstractC7049p.m12354c1(c6996i.f28178a) && !AbstractC7049p.m12354c1(c6996i.f28179b)) {
                                arrayList.add(obj3);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            if (hashSet.add(((C6996i) obj4).f28178a)) {
                                arrayList2.add(obj4);
                            }
                        }
                        m7903z = AbstractC1147p.m2326l1(arrayList2, 8);
                        if (!(m7903z instanceof C0913l)) {
                            obj2 = m7903z;
                        }
                        obj2 = (List) obj2;
                    }
                }
                m8497O2 = AbstractC5157r.m8564S(obj2, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == obj) {
                m507h3 = AbstractC5157r.m8564S(AbstractC7049p.m12332D1(32, AbstractC7049p.m12333E1(discoverFilters.getQuery()).toString()), c5112u);
                c5155q.m8525i0(m507h3);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m507h3;
            c5155q.m8536q(false);
            long j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            long m7101e = AbstractC3918m0.m7101e(j9);
            Object obj5 = (InterfaceC11884a) c5155q.m8530l(AbstractC1652w0.f5730j);
            boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
            c5155q.m8506Y(5004770);
            boolean z10 = i10 == 32;
            Object m8497O3 = c5155q.m8497O();
            if (z10 || m8497O3 == obj) {
                C11862s c11862s3 = AbstractC7000k.f28187a;
                Integer num = null;
                boolean z11 = false;
                WatchedFilter watchedFilter = null;
                AbstractC5439f abstractC5439f = null;
                String str = null;
                Set set = null;
                Set set2 = null;
                Set set3 = null;
                Set set4 = null;
                Integer num2 = null;
                String str2 = null;
                Integer num3 = null;
                String str3 = null;
                Integer num4 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                Integer num5 = null;
                interfaceC5122Z = interfaceC5122Z6;
                interfaceC5122Z2 = interfaceC5122Z5;
                C7006n c7006n3 = new C7006n("HIGH SCORE", "80%+ · the hall of fame", new DiscoverFilters(str, set, set2, set3, set4, num2, str2, num3, str3, num4, (Integer) null, str4, str5, str6, str7, num5, num, (Integer) 80, z11, watchedFilter, "SCORE_DESC", 917503, abstractC5439f));
                Integer num6 = null;
                C7006n c7006n4 = new C7006n("RETRO REWIND", "Classics before 2000", new DiscoverFilters(str, set, set2, set3, set4, num2, str2, num3, str3, num4, (Integer) 1999, str4, str5, str6, str7, num5, num, num6, z11, watchedFilter, "POPULARITY_DESC", 1047551, abstractC5439f));
                C7006n c7006n5 = new C7006n("COMPLETE RUN", "Finished · no waiting", new DiscoverFilters(str, set, set2, set3, set4, num2, str2, num3, str3, num4, (Integer) null, "FINISHED", str5, str6, str7, num5, num, num6, z11, watchedFilter, "SCORE_DESC", 1046527, abstractC5439f));
                if (z8) {
                    c7006n = c7006n5;
                    c7006n2 = new C7006n("FRESH INK", "Recently updated series", new DiscoverFilters((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, "UPDATED_AT_DESC", 1048575, (AbstractC5439f) null));
                } else {
                    c7006n = c7006n5;
                    c7006n2 = new C7006n("ONE NIGHT", "Movies · one sitting", new DiscoverFilters((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, "MOVIE", (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, "POPULARITY_DESC", 1044479, (AbstractC5439f) null));
                }
                z9 = false;
                m8497O3 = AbstractC1148q.m2345h0(c7006n3, c7006n4, c7006n, c7006n2);
                c5155q.m8525i0(m8497O3);
            } else {
                interfaceC5122Z = interfaceC5122Z6;
                interfaceC5122Z2 = interfaceC5122Z5;
                z9 = false;
            }
            List list = (List) m8497O3;
            c5155q.m8536q(z9);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = c5155q.m8524i(obj5) | ((i9 & 896) == 256);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i || m8497O4 == obj) {
                j8 = j9;
                c3510a = new C3510a(obj5, interfaceC5042c, interfaceC5040a, false, 21);
                c5155q.m8525i0(c3510a);
            } else {
                c3510a = m8497O4;
                j8 = j9;
            }
            c5155q.m8536q(false);
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(7, false), AbstractC6929b.m12224b(1391611537, new C7004m(j8, m6847i, m7101e, list, discoverFilters, z8, interfaceC5040a, (InterfaceC5042c) c3510a, interfaceC5122Z3, interfaceC5122Z2, interfaceC5122Z4, c6998j, interfaceC5122Z), c5155q), c5155q, 438, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(discoverFilters, z8, interfaceC5042c, interfaceC5040a, i8, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0192, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r10.m8497O(), java.lang.Integer.valueOf(r8)) == false) goto L47;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11084d(EnumC9062H4 enumC9062H4, C7735n c7735n, boolean z8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        Object c9927l2;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C5130d0 c5130d0;
        C7735n c7735n2;
        C7735n c7735n3;
        int i9;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        AbstractC5444k.m9028h(interfaceC5042c, "openPage");
        c5155q2.m8509a0(9379818);
        int i10 = i8 | 48 | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8524i(interfaceC5042c) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n3 = c7735n;
        } else {
            C7735n c7735n4 = C7735n.f31624m;
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            AbstractC2997b mo3697h = ((InterfaceC6230w) c5155q2.m8530l(AbstractC2789f.f9844a)).mo3697h();
            c5155q2.m8506Y(5004770);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m8497O);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O;
            Object m507h = AbstractC0203L.m507h(5004770, c5155q2, false);
            C5112U c5112u2 = C5112U.f20651r;
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q2.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(5004770, c5155q2, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q2.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m507h2;
            c5155q2.m8536q(false);
            Boolean valueOf = Boolean.valueOf(m11085e(interfaceC5122Z3));
            c5155q2.m8506Y(-1224400529);
            boolean m8520g = ((i10 & 7168) == 2048) | c5155q2.m8520g(interfaceC5122Z3) | c5155q2.m8524i(mo3697h) | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(c5130d02);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                interfaceC5122Z = interfaceC5122Z4;
                c9927l2 = new C9927l2(mo3697h, interfaceC5042c, interfaceC5122Z3, interfaceC5122Z, c5130d02, null);
                interfaceC5122Z2 = interfaceC5122Z3;
                c5130d0 = c5130d02;
                c5155q2.m8525i0(c9927l2);
            } else {
                c9927l2 = m8497O2;
                c5130d0 = c5130d02;
                interfaceC5122Z2 = interfaceC5122Z3;
                interfaceC5122Z = interfaceC5122Z4;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) c9927l2, c5155q2, valueOf);
            C5130d0 c5130d03 = c5130d0;
            C6928a m12224b = AbstractC6929b.m12224b(-1896406520, new C3850Y0(enumC9062H4, interfaceC5122Z2, c5130d03, interfaceC5122Z, 12), c5155q2);
            C6928a m12224b2 = AbstractC6929b.m12224b(-109025543, new C8261w0(c9180u6, z8, interfaceC5122Z2, c5130d03, interfaceC5122Z), c5155q2);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC9778V1.m15964z(AbstractC6079e.m10214e(c7735n4, 1.0f), c9180u6, 14, C10548x.m17061c(0.9f, c9180u6.f38627h), c9180u6.f38629j, false, false, 224), 20, 12);
            if (z8) {
                c5155q2.m8506Y(264232024);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(18), C7723b.f31609w, c5155q2, 54);
                int i11 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (c5155q2.f20739O) {
                    i9 = 6;
                } else {
                    i9 = 6;
                }
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                m12224b.mo3i(c5155q2, Integer.valueOf(i9));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
                int i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                AbstractC4237E3.m7395b("Donate", null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41704c, c5155q, 6, 1572864, 65530);
                c5155q2 = c5155q;
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n4, 4));
                m12224b2.mo3i(c5155q2, Integer.valueOf(i9));
                c5155q2.m8536q(true);
                c5155q2.m8536q(true);
                c5155q2.m8536q(false);
                c7735n2 = c7735n4;
            } else {
                c5155q2.m8506Y(264584928);
                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
                int i13 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10198i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n3);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c3);
                AbstractC4237E3.m7395b("Donate", null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41704c, c5155q, 6, 1572864, 65530);
                c5155q2 = c5155q;
                float f8 = 6;
                c7735n2 = c7735n4;
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n2, f8));
                m12224b.mo3i(c5155q2, 6);
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n2, f8));
                m12224b2.mo3i(c5155q2, 6);
                c5155q2.m8536q(true);
                c5155q2.m8536q(false);
            }
            c7735n3 = c7735n2;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(enumC9062H4, c7735n3, z8, interfaceC5042c, i8, 6);
        }
    }

    /* renamed from: e */
    public static final boolean m11085e(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: f */
    public static final void m11086f(C4662M c4662m, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5040a, "onOpen");
        c5155q.m8509a0(1881686201);
        if (((i8 | (c5155q.m8524i(c4662m) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C9718O3(16, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Queue", false, (InterfaceC5040a) m8497O2, null, 0, c5155q, 438, 24);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C9718O3(17, interfaceC5122Z);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(-260894994, new C4079I(c4662m, interfaceC5040a, interfaceC5122Z, 24), c5155q), c5155q, 48, 2044);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c4662m, interfaceC5040a, i8, 21);
        }
    }

    /* renamed from: g */
    public static final void m11087g(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: h */
    public static final void m11088h(C11122w c11122w, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9 = 3;
        AbstractC5444k.m9028h(interfaceC5040a, "onClose");
        c5155q.m8509a0(-638136847);
        int i10 = i8 | (c5155q.m8524i(c11122w) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                C9301h3 c9301h3 = ListeningService.f26594y;
                m8497O = AbstractC5157r.m8564S(C9301h3.m15454c(), C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c11122w);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                m8497O2 = new C6554s(c11122w, 26, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c11122w, (InterfaceC5042c) m8497O2, c5155q);
            AbstractC4283O0.m7419a(interfaceC5040a, AbstractC6929b.m12224b(504589993, new C5280L(i9, interfaceC5040a), c5155q), null, null, AbstractC9854d2.f41950e, AbstractC6929b.m12224b(-79514364, new C3021Q(20, interfaceC5122Z), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, ((i10 >> 3) & 14) | 1769520, 16284);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c11122w, interfaceC5040a, i8, 22);
        }
    }

    /* renamed from: i */
    public static final void m11089i(final long j8, final long j9, final long j10, final InterfaceC5042c interfaceC5042c, C7735n c7735n, final InterfaceC5040a interfaceC5040a, final InterfaceC5042c interfaceC5042c2, final List list, final float f8, final float f9, C5155q c5155q, final int i8) {
        float f10;
        C5155q c5155q2;
        float f11;
        long j11;
        boolean z8;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        final C7735n c7735n2;
        AbstractC5444k.m9028h(interfaceC5042c, "onSeek");
        c5155q.m8509a0(842574927);
        int i9 = i8 | (c5155q.m8518f(j8) ? 4 : 2) | (c5155q.m8518f(j9) ? 32 : 16) | (c5155q.m8518f(j10) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024) | 24576 | (c5155q.m8524i(interfaceC5040a) ? 131072 : 65536) | (c5155q.m8524i(list) ? 8388608 : 4194304) | (c5155q.m8514d(f8) ? 67108864 : 33554432) | (c5155q.m8514d(f9) ? 536870912 : 268435456);
        if ((306783379 & i9) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
            c5155q2 = c5155q;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C5112U c5112u = C5145l.f20694a;
            boolean z9 = j9 > 0;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(interfaceC5042c2, c5155q);
            InterfaceC5122Z m8571Z4 = AbstractC5157r.m8571Z(Long.valueOf(j9), c5155q);
            Float f12 = (Float) interfaceC5122Z3.getValue();
            final float floatValue = f12 != null ? f12.floatValue() : j9 <= 0 ? 0.0f : AbstractC3487a.m6300D(j8 / j9, 0.0f, 1.0f);
            float f13 = AbstractC7998V2.f33537a;
            float m6300D = (j9 <= 0 || j10 <= 0) ? 0.0f : AbstractC3487a.m6300D(j10 / j9, 0.0f, 1.0f);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(list) | ((i9 & 112) == 32);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                m8497O2 = AbstractC8294z3.m13884b(j9, list);
                c5155q.m8525i0(m8497O2);
            }
            final List list2 = (List) m8497O2;
            c5155q.m8536q(false);
            boolean z10 = ((Float) interfaceC5122Z3.getValue()) != null;
            final InterfaceC5113U0 m18590a = AbstractC11371g.m18590a(z10 ? 1.5f * f8 : f8, null, "seekBarTrackHeight", c5155q, 384, 10);
            if (z9) {
                f10 = z10 ? 9 : 6;
            } else {
                f10 = 0;
            }
            final InterfaceC5113U0 m18590a2 = AbstractC11371g.m18590a(f10, null, "seekBarThumbRadius", c5155q, 384, 10);
            c5155q2 = c5155q;
            long j12 = ((C7503i) c5155q2.m8530l(AbstractC7502h.f30947a)).f30958k;
            if (!z9) {
                j12 = C10548x.m17061c(0.38f, j12);
            }
            long j13 = C10548x.f44717e;
            final long j14 = j12;
            long m17061c = C10548x.m17061c(z9 ? 0.5f : 0.24f, j13);
            final long m17061c2 = C10548x.m17061c(z9 ? 0.3f : 0.16f, j13);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n3, 1.0f), f9);
            c5155q2.m8506Y(1849434622);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                f11 = m6300D;
                m8497O3 = new C8103g2(10);
                c5155q2.m8525i0(m8497O3);
            } else {
                f11 = m6300D;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10216g, false, (InterfaceC5042c) m8497O3);
            Boolean valueOf = Boolean.valueOf(z9);
            c5155q2.m8506Y(-1224400529);
            boolean z11 = z9;
            boolean m8522h = c5155q2.m8522h(z9) | c5155q2.m8520g(m8571Z) | c5155q2.m8520g(m8571Z4) | c5155q2.m8520g(m8571Z2);
            Object m8497O4 = c5155q2.m8497O();
            if (m8522h || m8497O4 == c5112u) {
                j11 = m17061c;
                m8497O4 = new C8264w3(z11, m8571Z4, m8571Z, m8571Z2, null);
                z8 = z11;
                interfaceC5122Z = m8571Z4;
                interfaceC5122Z2 = m8571Z2;
                c5155q2.m8525i0(m8497O4);
            } else {
                j11 = m17061c;
                interfaceC5122Z = m8571Z4;
                z8 = z11;
                interfaceC5122Z2 = m8571Z2;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m595a = AbstractC0276G.m595a(m5612a, valueOf, (InterfaceC5044e) m8497O4);
            Boolean valueOf2 = Boolean.valueOf(z8);
            c5155q2.m8506Y(-1224400529);
            boolean m8522h2 = c5155q2.m8522h(z8) | c5155q2.m8520g(m8571Z3) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8520g(m8571Z);
            Object m8497O5 = c5155q2.m8497O();
            if (m8522h2 || m8497O5 == c5112u) {
                m8497O5 = new C8274x3(z8, interfaceC5122Z3, m8571Z3, interfaceC5122Z, interfaceC5122Z2, m8571Z, null);
                c5155q2.m8525i0(m8497O5);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m595a2 = AbstractC0276G.m595a(m595a, valueOf2, (InterfaceC5044e) m8497O5);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m595a2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            final InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q2.m8530l(AbstractC1652w0.f5726f);
            InterfaceC7738q m10216g2 = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n3, 1.0f), f9);
            c5155q2.m8506Y(-1224400529);
            final long j15 = j11;
            final float f14 = f11;
            boolean m8520g2 = c5155q2.m8520g(interfaceC6447b) | c5155q2.m8520g(m18590a) | c5155q2.m8520g(m18590a2) | c5155q2.m8518f(m17061c2) | c5155q2.m8518f(j15) | c5155q2.m8514d(f14) | c5155q2.m8514d(floatValue) | c5155q2.m8518f(j14) | c5155q2.m8524i(list2);
            Object m8497O6 = c5155q2.m8497O();
            if (m8520g2 || m8497O6 == c5112u) {
                m8497O6 = new InterfaceC5042c() { // from class: i5.t3
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) / 2.0f;
                        float f15 = ((C6450e) m18590a.getValue()).f25985m;
                        InterfaceC6447b interfaceC6447b2 = InterfaceC6447b.this;
                        float mo627y = interfaceC6447b2.mo627y(f15);
                        float mo627y2 = interfaceC6447b2.mo627y(((C6450e) m18590a2.getValue()).f25985m);
                        float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c()) - mo627y2;
                        if (m16555e < mo627y2) {
                            m16555e = mo627y2;
                        }
                        float f16 = m16555e - mo627y2;
                        AbstractC6453h.m11090j(f16, interfaceC10742d, mo627y2, m16552b, mo627y, m17061c2, 1.0f);
                        float f17 = f14;
                        float f18 = floatValue;
                        AbstractC6453h.m11090j(f16, interfaceC10742d, mo627y2, m16552b, mo627y, j15, Math.max(f17, f18));
                        long j16 = j14;
                        AbstractC6453h.m11090j(f16, interfaceC10742d, mo627y2, m16552b, mo627y, j16, f18);
                        AbstractC8294z3.m13883a(interfaceC10742d, list2, mo627y2, f16, m16552b, mo627y);
                        if (mo627y2 > 0.0f) {
                            AbstractC10303E.m16451e(interfaceC10742d, j16, mo627y2, AbstractC10102f.m16042I((AbstractC3487a.m6300D(f18, 0.0f, 1.0f) * f16) + mo627y2, m16552b), null, 120);
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q2.m8525i0(m8497O6);
            }
            c5155q2.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O6, c5155q2, m10216g2);
            c5155q2.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(j8, j9, j10, interfaceC5042c, c7735n2, interfaceC5040a, interfaceC5042c2, list, f8, f9, i8) { // from class: i5.u3

                /* renamed from: m */
                public final /* synthetic */ long f35396m;

                /* renamed from: n */
                public final /* synthetic */ long f35397n;

                /* renamed from: o */
                public final /* synthetic */ long f35398o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f35399p;

                /* renamed from: q */
                public final /* synthetic */ C7735n f35400q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f35401r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5042c f35402s;

                /* renamed from: t */
                public final /* synthetic */ List f35403t;

                /* renamed from: u */
                public final /* synthetic */ float f35404u;

                /* renamed from: v */
                public final /* synthetic */ float f35405v;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1572865);
                    float f15 = this.f35404u;
                    float f16 = this.f35405v;
                    AbstractC6453h.m11089i(this.f35396m, this.f35397n, this.f35398o, this.f35399p, this.f35400q, this.f35401r, this.f35402s, this.f35403t, f15, f16, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: j */
    public static final void m11090j(float f8, InterfaceC10742d interfaceC10742d, float f9, float f10, float f11, long j8, float f12) {
        if (f12 <= 0.0f || f8 <= 0.0f) {
            return;
        }
        interfaceC10742d.mo2897Q(j8, AbstractC10102f.m16042I(f9, f10), AbstractC10102f.m16042I((AbstractC3487a.m6300D(f12, 0.0f, 1.0f) * f8) + f9, f10), f11, (r19 & 16) != 0 ? 0 : 1);
    }

    /* renamed from: k */
    public static final void m11091k(C7006n c7006n, int i8, boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i9) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-860629086);
        if (((i9 | (c5155q2.m8524i(c7006n) ? 4 : 2) | (c5155q2.m8516e(i8) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8520g(interfaceC7738q) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a) ? 16384 : 8192)) & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            long j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
            float f8 = 15;
            C1519c m9664c = AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10);
            InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6075a.m10197h(AbstractC3918m0.m7097a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, m9664c), z8 ? C10548x.m17061c(0.22f, j8) : AbstractC10513V.m16895e(4279244066L), AbstractC10513V.f44630a), 1, C10548x.m17061c(z8 ? 0.95f : 0.4f, j8), m9664c), AbstractC3692p.m6858c(c5155q2), m9664c, 0.0f, c5155q2, 0, 4), false, null, null, interfaceC5040a, 7), j8), 16), 100, 0.0f, 2);
            C0224d c0224d = AbstractC0240l.f812g;
            C0181A m591a = AbstractC0266y.m591a(c0224d, C7723b.f31611y, c5155q2, 6);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10218i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            C0265x0 m589b = AbstractC0261v0.m589b(c0224d, C7723b.f31608v, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10214e);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            long m6368I = AbstractC3488b.m6368I(24);
            C4871t c4871t = C4871t.f19476w;
            AbstractC4237E3.m7395b("0" + i8, null, j8, m6368I, c4871t, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 199680, 0, 130962);
            AbstractC4237E3.m7395b(z8 ? "LOADED" : "↗", null, AbstractC3918m0.m7101e(j8), AbstractC3488b.m6368I(11), null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3072, 0, 131058);
            c5155q.m8536q(true);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, 12));
            AbstractC4237E3.m7395b(c7006n.f28215a, null, C10548x.f44717e, AbstractC3488b.m6368I(13), c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200064, 0, 131026);
            AbstractC4237E3.m7395b(c7006n.f28216b, null, AbstractC10513V.m16895e(4290431183L), AbstractC3488b.m6368I(11), null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3456, 0, 131058);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4192u1(c7006n, i8, z8, interfaceC7738q, interfaceC5040a, i9, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: l */
    public static final long m11092l(C0293j c0293j, boolean z8) {
        ?? r72 = c0293j.f953a;
        int size = r72.size();
        long j8 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            C0305v c0305v = (C0305v) r72.get(i9);
            if (c0305v.f976d && c0305v.f980h) {
                j8 = C10333c.m16537j(j8, z8 ? c0305v.f975c : c0305v.f979g);
                i8++;
            }
        }
        if (i8 == 0) {
            return 9205357640488583168L;
        }
        return C10333c.m16529b(i8, j8);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: m */
    public static final float m11093m(C0293j c0293j, boolean z8) {
        long m11092l = m11092l(c0293j, z8);
        float f8 = 0.0f;
        if (C10333c.m16530c(m11092l, 9205357640488583168L)) {
            return 0.0f;
        }
        ?? r8 = c0293j.f953a;
        int size = r8.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            C0305v c0305v = (C0305v) r8.get(i9);
            if (c0305v.f976d && c0305v.f980h) {
                i8++;
                f8 = C10333c.m16531d(C10333c.m16536i(z8 ? c0305v.f975c : c0305v.f979g, m11092l)) + f8;
            }
        }
        return f8 / i8;
    }

    /* renamed from: n */
    public static final C4592D m11094n(InterfaceC9524k0 interfaceC9524k0, C9528m0 c9528m0, InterfaceC9524k0 interfaceC9524k02, C9528m0 c9528m02, InterfaceC5047h interfaceC5047h) {
        return new C4592D(new InterfaceC9517h[]{interfaceC9524k0, c9528m0, interfaceC9524k02, c9528m02}, interfaceC5047h);
    }

    /* renamed from: o */
    public static final C9492O m11095o(InterfaceC9517h interfaceC9517h, InterfaceC9517h interfaceC9517h2, InterfaceC5045f interfaceC5045f) {
        return new C9492O(interfaceC9517h, interfaceC9517h2, interfaceC5045f);
    }

    /* renamed from: p */
    public static long[] m11096p(long[]... jArr) {
        long j8 = 0;
        for (long[] jArr2 : jArr) {
            j8 += jArr2.length;
        }
        int i8 = (int) j8;
        AbstractC3487a.m6349p(j8, "the total number of elements (%s) in the arrays must fit in an int", j8 == ((long) i8));
        long[] jArr3 = new long[i8];
        int i9 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, i9, jArr4.length);
            i9 += jArr4.length;
        }
        return jArr3;
    }

    /* renamed from: q */
    public static final double m11097q(double d8, EnumC7327c enumC7327c, EnumC7327c enumC7327c2) {
        AbstractC5444k.m9028h(enumC7327c2, "targetUnit");
        long convert = enumC7327c2.f30101m.convert(1L, enumC7327c.f30101m);
        return convert > 0 ? d8 * convert : d8 / r9.convert(1L, r10);
    }

    /* renamed from: r */
    public static final long m11098r(long j8, EnumC7327c enumC7327c, EnumC7327c enumC7327c2) {
        AbstractC5444k.m9028h(enumC7327c, "sourceUnit");
        AbstractC5444k.m9028h(enumC7327c2, "targetUnit");
        return enumC7327c2.f30101m.convert(j8, enumC7327c.f30101m);
    }

    /* renamed from: s */
    public static final long m11099s(long j8, EnumC7327c enumC7327c, EnumC7327c enumC7327c2) {
        AbstractC5444k.m9028h(enumC7327c, "sourceUnit");
        AbstractC5444k.m9028h(enumC7327c2, "targetUnit");
        return enumC7327c2.f30101m.convert(j8, enumC7327c.f30101m);
    }

    /* renamed from: t */
    public static final EnumC7327c m11100t(char c6, boolean z8) {
        if (!z8) {
            if (c6 == 'D') {
                return EnumC7327c.f30099s;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c6);
        }
        if (c6 == 'H') {
            return EnumC7327c.f30098r;
        }
        if (c6 == 'M') {
            return EnumC7327c.f30097q;
        }
        if (c6 == 'S') {
            return EnumC7327c.f30096p;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0165, code lost:
    
        if (r5.equals("bmp") == false) goto L20;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m11101u(Context context, C4662M c4662m) {
        char c6 = 1;
        C4656H c4656h = c4662m.f18121b;
        if (c4656h == null) {
            return null;
        }
        String str = c4656h.f18071b;
        if (str == null) {
            Uri uri = c4656h.f18070a;
            if (Objects.equals(uri.getScheme(), "content")) {
                return context.getContentResolver().getType(uri);
            }
            String path = uri.getPath();
            if (path == null) {
                return null;
            }
            int lastIndexOf = path.lastIndexOf(".");
            if (lastIndexOf >= 0 && lastIndexOf < path.length() - 1) {
                String m11801z = AbstractC6581D.m11801z(path.substring(lastIndexOf + 1));
                m11801z.getClass();
                switch (m11801z.hashCode()) {
                    case 96870:
                        if (m11801z.equals("arw")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 97669:
                        break;
                    case 98723:
                        if (m11801z.equals("cr2")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 99453:
                        if (m11801z.equals("dib")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 102340:
                        if (m11801z.equals("gif")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 104085:
                        if (m11801z.equals("ico")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 104430:
                        if (m11801z.equals("k25")) {
                            c6 = 6;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 105133:
                        if (m11801z.equals("jfi")) {
                            c6 = 7;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 105223:
                        if (m11801z.equals("jif")) {
                            c6 = '\b';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 105439:
                        if (m11801z.equals("jpe")) {
                            c6 = '\t';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 105441:
                        if (m11801z.equals("jpg")) {
                            c6 = '\n';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 111145:
                        if (m11801z.equals("png")) {
                            c6 = 11;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 112680:
                        if (m11801z.equals("raw")) {
                            c6 = '\f';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 114276:
                        if (m11801z.equals("svg")) {
                            c6 = '\r';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 114833:
                        if (m11801z.equals("tif")) {
                            c6 = 14;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3006482:
                        if (m11801z.equals("avif")) {
                            c6 = 15;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3198679:
                        if (m11801z.equals("heic")) {
                            c6 = 16;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3198682:
                        if (m11801z.equals("heif")) {
                            c6 = 17;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3259225:
                        if (m11801z.equals("jfif")) {
                            c6 = 18;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3268712:
                        if (m11801z.equals("jpeg")) {
                            c6 = 19;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3542678:
                        if (m11801z.equals("svgz")) {
                            c6 = 20;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3559925:
                        if (m11801z.equals("tiff")) {
                            c6 = 21;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3645340:
                        if (m11801z.equals("webp")) {
                            c6 = 22;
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
                    case 2:
                    case 6:
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        return "image/raw";
                    case 1:
                    case 3:
                        return "image/bmp";
                    case 4:
                        return "image/gif";
                    case 5:
                        return "image/x-icon";
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 18:
                    case 19:
                        return "image/jpeg";
                    case 11:
                        return "image/png";
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    case 20:
                        return "image/svg+xml";
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    case 21:
                        return "image/tiff";
                    case AbstractC12295c.f51960e /* 15 */:
                        return "image/avif";
                    case 16:
                        return "image/heic";
                    case 17:
                        return "image/heif";
                    case 22:
                        return "image/webp";
                    default:
                        return null;
                }
            }
        }
        return str;
    }

    /* renamed from: v */
    public static int m11102v(String str) {
        int m7734i = AbstractC4668T.m7734i(str);
        if (m7734i == 4) {
            return 2;
        }
        return m7734i;
    }

    /* renamed from: w */
    public static int m11103w(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }

    /* renamed from: x */
    public static boolean m11104x(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return AbstractC8900l.m14813f(context);
        }
        return true;
    }

    /* renamed from: y */
    public static String m11105y(String str, Object... objArr) {
        int indexOf;
        String sb;
        int i8 = 0;
        for (int i9 = 0; i9 < objArr.length; i9++) {
            Object obj = objArr[i9];
            if (obj == null) {
                sb = "null";
            } else {
                try {
                    sb = obj.toString();
                } catch (Exception e3) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e3);
                    StringBuilder m8452w = AbstractC5147m.m8452w("<", str2, " threw ");
                    m8452w.append(e3.getClass().getName());
                    m8452w.append(">");
                    sb = m8452w.toString();
                }
            }
            objArr[i9] = sb;
        }
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + str.length());
        int i10 = 0;
        while (i8 < objArr.length && (indexOf = str.indexOf("%s", i10)) != -1) {
            sb2.append((CharSequence) str, i10, indexOf);
            sb2.append(objArr[i8]);
            i10 = indexOf + 2;
            i8++;
        }
        sb2.append((CharSequence) str, i10, str.length());
        if (i8 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i8]);
            for (int i11 = i8 + 1; i11 < objArr.length; i11++) {
                sb2.append(", ");
                sb2.append(objArr[i11]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    /* renamed from: z */
    public static float m11106z(C4711s c4711s, AbstractC8318Q abstractC8318Q) {
        int i8 = c4711s.f18576z % 180;
        int i9 = c4711s.f18572v;
        int i10 = c4711s.f18571u;
        int i11 = i8 == 0 ? i10 : i9;
        int i12 = i8 == 0 ? i9 : i10;
        float f8 = 0.0f;
        for (int i13 = 0; i13 < abstractC8318Q.size(); i13++) {
            InterfaceC4703o interfaceC4703o = (InterfaceC4703o) abstractC8318Q.get(i13);
            if (!(interfaceC4703o instanceof InterfaceC7096H)) {
                return -1.0f;
            }
            InterfaceC7096H interfaceC7096H = (InterfaceC7096H) interfaceC4703o;
            if (interfaceC4703o instanceof C7123e0) {
                C7123e0 c7123e0 = (C7123e0) interfaceC4703o;
                c7123e0.getClass();
                float f9 = c7123e0.f28661a;
                if (f9 % 90.0f != 0.0f) {
                    return -1.0f;
                }
                f8 += f9;
                float f10 = f8 % 180.0f;
                i11 = f10 == 0.0f ? i10 : i9;
                i12 = f10 == 0.0f ? i9 : i10;
            } else if (!interfaceC7096H.mo12438f(i11, i12)) {
                return -1.0f;
            }
        }
        float f11 = f8 % 360.0f;
        if (f11 % 90.0f == 0.0f) {
            return f11;
        }
        return -1.0f;
    }
}
