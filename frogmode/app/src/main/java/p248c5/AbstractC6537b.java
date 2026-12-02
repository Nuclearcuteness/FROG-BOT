package p248c5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.internal.cast.AbstractC6611K1;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0224d;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p009B0.AbstractC0276G;
import p017C.InterfaceC0425y;
import p026D.C0513u;
import p039E4.AbstractC0855q;
import p039E4.C0853p;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p044F0.C1012Z;
import p044F0.C1020d0;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1157z;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.C2240R9;
import p091K4.C2254S9;
import p091K4.C2409e3;
import p093K6.InterfaceC2723j;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3021Q;
import p109M4.C3036d;
import p111M6.AbstractC3097c;
import p117N4.EnumC3170a;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3366c2;
import p125O4.C3389h0;
import p125O4.C3419n0;
import p125O4.C3467y0;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p133P4.C3519j;
import p137Q0.C3617M;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3673N;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.EnumC3674O;
import p150R4.C3826S0;
import p150R4.C3846X0;
import p150R4.C3850Y0;
import p150R4.C3859a1;
import p150R4.C3874d1;
import p150R4.C3920m2;
import p150R4.C3933p0;
import p150R4.C3940q2;
import p150R4.C3963v0;
import p150R4.C3964v1;
import p150R4.C3968w0;
import p150R4.C3979y1;
import p159S4.AbstractC4069E1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4288P1;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4225C1;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4364h;
import p162T.C4370i0;
import p167T4.AbstractC4582z;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p184V4.C4949V;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5208v;
import p193W4.C5276J1;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p210Y3.C5755l;
import p213Y6.AbstractC5779a;
import p219Z4.C5825i;
import p228a5.C5979d0;
import p228a5.C6022z;
import p239b5.C6364O;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7038e;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p273f5.AbstractC7284o;
import p273f5.C7187B;
import p273f5.C7206H0;
import p273f5.C7308w;
import p284g7.C7519a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7625A;
import p293h7.InterfaceC7627B;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p300i5.AbstractC8210r;
import p300i5.C7817C2;
import p300i5.C7854G;
import p300i5.C8083e2;
import p300i5.C8103g2;
import p300i5.C8263w2;
import p300i5.C8273x2;
import p300i5.C8283y2;
import p302i7.C8382d;
import p311j5.AbstractC8939a;
import p316k1.AbstractC8970b;
import p320k5.AbstractC9037E6;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9300h2;
import p320k5.C9019C6;
import p320k5.C9047F7;
import p320k5.C9056G7;
import p320k5.C9132P2;
import p320k5.C9167T2;
import p320k5.C9171T6;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9402s0;
import p320k5.C9405s3;
import p320k5.C9435v6;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;
import p325l1.AbstractC9555c;
import p325l1.AbstractC9560h;
import p325l1.AbstractC9563k;
import p325l1.C9561i;
import p325l1.C9562j;
import p327l3.C9574g;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9844c2;
import p329l5.AbstractC9873f2;
import p329l5.C10042y0;
import p329l5.C9649G6;
import p329l5.C9658H6;
import p329l5.C9661I0;
import p329l5.C9685K6;
import p329l5.C9718O3;
import p329l5.C9727P3;
import p329l5.C9762T3;
import p329l5.C9804Y0;
import p329l5.C9935m1;
import p329l5.C9936m2;
import p329l5.C9990s2;
import p329l5.C9999t2;
import p333m0.AbstractC10102f;
import p334m1.C10112d;
import p340m7.AbstractC10212j;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p358p.C10404M0;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p423w7.C11862s;
import p424x.AbstractC11880k;
import p424x.AbstractC11883n;
import p424x.C11872c;
import p424x.C11874e;
import p424x.C11875f;
import p424x.C11879j;
import p424x.C11881l;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;
import p446z4.C12460x;

/* renamed from: c5.b */
/* loaded from: classes3.dex */
public abstract class AbstractC6537b {
    /* renamed from: A */
    public static final List m11482A(Map map, String... strArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (AbstractC1145n.m2262V(strArr, (String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC1147p.m2332r1(linkedHashMap.keySet());
    }

    /* renamed from: B */
    public static final void m11483B(long j8, byte[] bArr, int i8, int i9, int i10) {
        int i11 = 7 - i9;
        int i12 = 8 - i10;
        if (i12 > i11) {
            return;
        }
        while (true) {
            int i13 = AbstractC7038e.f28366a[(int) ((j8 >> (i11 << 3)) & 255)];
            int i14 = i8 + 1;
            bArr[i8] = (byte) (i13 >> 8);
            i8 += 2;
            bArr[i14] = (byte) i13;
            if (i11 == i12) {
                return;
            } else {
                i11--;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0046, code lost:
    
        if (r5.f40292c == r8.hashCode()) goto L21;
     */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m11484C(Context context, int i8) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C9561i c9561i;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        C9562j c9562j = new C9562j(resources, theme);
        synchronized (AbstractC9563k.f40297c) {
            try {
                SparseArray sparseArray = (SparseArray) AbstractC9563k.f40296b.get(c9562j);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (c9561i = (C9561i) sparseArray.get(i8)) != null) {
                    if (c9561i.f40291b.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (c9561i.f40292c != 0) {
                            }
                            colorStateList2 = c9561i.f40290a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i8);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = AbstractC9563k.f40295a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i8, typedValue, true);
        int i9 = typedValue.type;
        if (i9 < 28 || i9 > 31) {
            try {
                colorStateList = AbstractC9555c.m15846a(resources, resources.getXml(i8), theme);
            } catch (Exception e3) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e3);
            }
        }
        if (colorStateList == null) {
            return Build.VERSION.SDK_INT >= 23 ? AbstractC9560h.m15859a(resources, i8, theme) : resources.getColorStateList(i8);
        }
        AbstractC9563k.m15860a(c9562j, i8, colorStateList, theme);
        return colorStateList;
    }

    /* renamed from: D */
    public static Drawable m11485D(Context context, int i8) {
        return C10404M0.m16676d().m16683f(context, i8);
    }

    /* renamed from: E */
    public static int m11486E(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }

    /* renamed from: F */
    public static final void m11487F(InterfaceC2723j interfaceC2723j, Throwable th) {
        try {
            InterfaceC7627B interfaceC7627B = (InterfaceC7627B) interfaceC2723j.mo3363z(C7625A.f31438m);
            if (interfaceC7627B != null) {
                interfaceC7627B.mo8031M(th);
            } else {
                AbstractC10212j.m16319a(interfaceC2723j, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC7972S3.m13597l(runtimeException, th);
                th = runtimeException;
            }
            AbstractC10212j.m16319a(interfaceC2723j, th);
        }
    }

    /* renamed from: G */
    public static final String m11488G(String str) {
        String obj;
        Object m7903z;
        if (str != null && (obj = AbstractC7049p.m12333E1(str).toString()) != null) {
            String lowerCase = obj.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() <= 0) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                if (lowerCase.length() != 2) {
                    return lowerCase;
                }
                try {
                    m7903z = Locale.forLanguageTag(lowerCase).getISO3Language();
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                String str2 = (String) m7903z;
                if (str2 == null) {
                    return lowerCase;
                }
                String str3 = str2.length() > 0 ? str2 : null;
                return str3 != null ? str3 : lowerCase;
            }
        }
        return null;
    }

    /* renamed from: H */
    public static Object m11489H(Parcelable parcelable) {
        if (Build.VERSION.SDK_INT < 23) {
            if (parcelable instanceof MediaBrowserCompat$MediaItem) {
                MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) parcelable;
                MediaDescriptionCompat mediaDescriptionCompat = mediaBrowserCompat$MediaItem.f24024n;
                return new MediaBrowserCompat$MediaItem(new MediaDescriptionCompat(mediaDescriptionCompat.f24025m, mediaDescriptionCompat.f24026n, mediaDescriptionCompat.f24027o, mediaDescriptionCompat.f24028p, mediaDescriptionCompat.f24029q, mediaDescriptionCompat.f24030r, mediaDescriptionCompat.f24031s, mediaDescriptionCompat.f24032t), mediaBrowserCompat$MediaItem.f24023m);
            }
            if (parcelable instanceof MediaDescriptionCompat) {
                MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat) parcelable;
                return new MediaDescriptionCompat(mediaDescriptionCompat2.f24025m, mediaDescriptionCompat2.f24026n, mediaDescriptionCompat2.f24027o, mediaDescriptionCompat2.f24028p, mediaDescriptionCompat2.f24029q, mediaDescriptionCompat2.f24030r, mediaDescriptionCompat2.f24031s, mediaDescriptionCompat2.f24032t);
            }
        }
        return parcelable;
    }

    /* renamed from: I */
    public static void m11490I(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* renamed from: J */
    public static C9574g m11491J(C9574g c9574g, String[] strArr, Map map) {
        int i8 = 0;
        if (c9574g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (C9574g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C9574g c9574g2 = new C9574g();
                int length = strArr.length;
                while (i8 < length) {
                    c9574g2.m15887a((C9574g) map.get(strArr[i8]));
                    i8++;
                }
                return c9574g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                c9574g.m15887a((C9574g) map.get(strArr[0]));
                return c9574g;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i8 < length2) {
                    c9574g.m15887a((C9574g) map.get(strArr[i8]));
                    i8++;
                }
            }
        }
        return c9574g;
    }

    /* renamed from: K */
    public static final ArrayList m11492K(String str) {
        AbstractC5444k.m9028h(str, "text");
        ArrayList arrayList = new ArrayList(4);
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(Character.toLowerCase(charAt));
            } else if (charAt != '\'' && charAt != 8217 && sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    /* renamed from: L */
    public static final C7519a m11493L(String str) {
        long m12312b = AbstractC7038e.m12312b(0, 16, str);
        long m12312b2 = AbstractC7038e.m12312b(16, 32, str);
        return (m12312b == 0 && m12312b2 == 0) ? C7519a.f30989o : new C7519a(m12312b, m12312b2);
    }

    /* renamed from: M */
    public static final C7519a m11494M(String str) {
        long m12312b = AbstractC7038e.m12312b(0, 8, str);
        m11515t(8, str);
        long m12312b2 = AbstractC7038e.m12312b(9, 13, str);
        m11515t(13, str);
        long m12312b3 = AbstractC7038e.m12312b(14, 18, str);
        m11515t(18, str);
        long m12312b4 = AbstractC7038e.m12312b(19, 23, str);
        m11515t(23, str);
        long j8 = (m12312b << 32) | (m12312b2 << 16) | m12312b3;
        long m12312b5 = AbstractC7038e.m12312b(24, 36, str) | (m12312b4 << 48);
        return (j8 == 0 && m12312b5 == 0) ? C7519a.f30989o : new C7519a(j8, m12312b5);
    }

    /* renamed from: N */
    public static /* synthetic */ boolean m11495N(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC6611K1 abstractC6611K1, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC6611K1, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC6611K1) != obj && atomicReferenceFieldUpdater.get(abstractC6611K1) != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static final void m11496a(C11881l c11881l, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C0513u c0513u, C5155q c5155q, int i8) {
        int i9;
        C11881l c11881l2;
        InterfaceC5040a interfaceC5040a2;
        C0513u c0513u2;
        int i10;
        c5155q.m8509a0(645832757);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11881l) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i11 = i9 | 384;
        if ((i8 & 3072) == 0) {
            i11 |= c5155q.m8524i(c0513u) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c11881l2 = c11881l;
            interfaceC5040a2 = interfaceC5040a;
            c0513u2 = c0513u;
            i10 = i8;
        } else {
            interfaceC7738q = C7735n.f31624m;
            AbstractC11880k abstractC11880k = (AbstractC11880k) c11881l.f50217a.getValue();
            if (!(abstractC11880k instanceof C11879j)) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C1020d0(c11881l, interfaceC5040a, c0513u, i8, 5);
                    return;
                }
                return;
            }
            c11881l2 = c11881l;
            interfaceC5040a2 = interfaceC5040a;
            c0513u2 = c0513u;
            i10 = i8;
            boolean m8520g = c5155q.m8520g(abstractC11880k);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C11875f(AbstractC3489c.m6476o0(((C11879j) abstractC11880k).f50216a));
                c5155q.m8525i0(m8497O);
            }
            AbstractC11883n.m19063c((C11875f) m8497O, interfaceC5040a2, c0513u2, c5155q, i11 & 8176);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C4364h(c11881l2, interfaceC5040a2, interfaceC7738q, c0513u2, i10, 3);
        }
    }

    /* renamed from: b */
    public static final void m11497b(C11881l c11881l, InterfaceC5040a interfaceC5040a, C0513u c0513u, C7735n c7735n, boolean z8, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C0513u c0513u2;
        C7735n c7735n2;
        c5155q.m8509a0(-84584070);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11881l) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            c0513u2 = c0513u;
            i9 |= c5155q.m8524i(c0513u2) ? 256 : 128;
        } else {
            c0513u2 = c0513u;
        }
        int i10 = i9 | 3072;
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8522h(z8) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
        }
        if ((74899 & i10) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            c7735n2 = C7735n.f31624m;
            InterfaceC7738q m595a = z8 ? AbstractC0276G.m595a(c7735n2, C11874e.f50199a, new C11872c(c11881l, null)) : c7735n2;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, true);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m595a);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c6928a.mo3i(c5155q, Integer.valueOf((i10 >> 15) & 14));
            m11496a(c11881l, interfaceC5040a, null, c0513u2, c5155q, (i10 & 126) | ((i10 << 3) & 7168));
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4225C1(c11881l, interfaceC5040a, c0513u, c7735n2, z8, c6928a, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x067d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11498c(final C9181U7 c9181u7, C5155q c5155q, int i8) {
        List list;
        boolean z8;
        List list2;
        List list3;
        final ArrayList arrayList;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Object obj;
        final ArrayList arrayList2;
        Iterator it4;
        final ArrayList arrayList3;
        final ArrayList arrayList4;
        boolean z9;
        boolean z10;
        final C10207e c10207e;
        boolean m8516e;
        Object m8497O;
        Object obj2;
        final InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        C10207e c10207e2;
        Context context;
        C9462y6 c9462y6;
        InterfaceC5122Z interfaceC5122Z4;
        Context context2;
        C10207e c10207e3;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        Object obj3;
        C5399s2 c5399s2;
        InterfaceC5122Z interfaceC5122Z7;
        Context context3;
        Object obj4;
        C3356a2 c3356a2;
        InterfaceC5122Z interfaceC5122Z8;
        Iterator it5;
        LinkedHashMap linkedHashMap;
        C0911j c0911j;
        C9936m2 c9936m2;
        int i9;
        Integer num;
        C9936m2 c9936m22;
        int i10;
        Integer num2;
        int i11;
        Integer num3;
        c5155q.m8509a0(-1442887686);
        int i12 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2);
        if ((i12 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context4 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            Object obj5 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj5) {
                m507h = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h);
            }
            final InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj5) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h2);
            }
            final InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
            boolean m8516e2 = c5155q.m8516e(enumC9062H4.ordinal());
            Object m8497O3 = c5155q.m8497O();
            if (m8516e2 || m8497O3 == obj5) {
                m8497O3 = AbstractC5157r.m8564S("", c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m8497O3;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == obj5) {
                m507h3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h3);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m507h3;
            c5155q.m8536q(false);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj5) {
                m8497O4 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e4 = ((C5171y) m8497O4).f20858m;
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(context4) | c5155q.m8516e(enumC9062H4.ordinal());
            Object m8497O5 = c5155q.m8497O();
            if (m8520g || m8497O5 == obj5) {
                C11862s c11862s = AbstractC9037E6.f37813a;
                AbstractC5444k.m9028h(context4, "context");
                m8497O5 = AbstractC9502Z.m15760n(new C5755l(new C9019C6(enumC9062H4, context4, null)), AbstractC7655P.f31476b);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z14 = interfaceC5122Z12;
            EnumC9062H4 enumC9062H42 = enumC9062H4;
            C10207e c10207e5 = c10207e4;
            InterfaceC5122Z m8605y = AbstractC5157r.m8605y((InterfaceC9517h) m8497O5, null, null, c5155q, 48, 2);
            C5155q c5155q3 = c5155q;
            boolean z11 = enumC9062H42 == EnumC9062H4.f37937r || enumC9062H42 == EnumC9062H4.f37942w;
            c5155q3.m8506Y(659406351);
            Map map = z11 ? (Map) AbstractC5157r.m8606z(C3467y0.f12544f, c5155q3).getValue() : C1119A.f3913m;
            c5155q3.m8536q(false);
            c5155q3.m8506Y(659410468);
            C1157z c1157z = C1157z.f3959m;
            if (z11) {
                InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context4), c5155q3);
                C3355a1 c3355a1 = C3355a1.f12085a;
                InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c3355a1.m5982d(context4), c5155q3);
                c3355a1.m5984g(context4);
                InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C3355a1.f12089e, c5155q3);
                Object obj6 = (List) m8606z.getValue();
                Object obj7 = (List) m8606z2.getValue();
                Object obj8 = (Map) m8606z3.getValue();
                c5155q3.m8506Y(-1224400529);
                boolean m8520g2 = c5155q3.m8520g(obj7) | c5155q3.m8520g(obj6) | c5155q3.m8516e(enumC9062H42.ordinal()) | c5155q3.m8520g(obj8);
                Object m8497O6 = c5155q3.m8497O();
                if (m8520g2 || m8497O6 == obj5) {
                    LinkedHashMap m7864F = AbstractC4759u.m7864F((List) m8606z.getValue(), (Map) m8606z3.getValue(), (List) m8606z2.getValue());
                    List m19510E = AbstractC12295c.m19510E((List) m8606z.getValue(), (List) m8606z2.getValue());
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj9 : m19510E) {
                        if (m11513r(((C3356a2) obj9).m5990b(), enumC9062H42)) {
                            arrayList5.add(obj9);
                        }
                    }
                    List m2324j1 = AbstractC1147p.m2324j1(AbstractC12295c.m19512G(arrayList5), new C9661I0(2));
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it6 = m2324j1.iterator();
                    while (it6.hasNext()) {
                        List<C3356a2> list4 = ((C3366c2) it6.next()).f12137d;
                        ArrayList arrayList7 = new ArrayList();
                        for (C3356a2 c3356a22 : list4) {
                            C3419n0 c3419n0 = (C3419n0) m7864F.get(c3356a22.f12094a);
                            if (c3419n0 != null) {
                                int ordinal = c3419n0.f12354a.ordinal();
                                if (ordinal != 0) {
                                    it5 = it6;
                                    linkedHashMap = m7864F;
                                    Float f8 = c3419n0.f12355b;
                                    if (ordinal == 1) {
                                        if (f8 != null) {
                                            i9 = 100;
                                            num = Integer.valueOf(AbstractC5779a.m9570M(f8.floatValue() * 100));
                                        } else {
                                            i9 = 100;
                                            num = null;
                                        }
                                        if (num != null) {
                                            int m6301E = AbstractC3487a.m6301E(num.intValue(), 0, i9);
                                            c9936m22 = new C9936m2(AbstractC0203L.m513n("Downloading ", m6301E, "%"), Float.valueOf(m6301E / 100.0f));
                                        } else {
                                            c0911j = null;
                                            c9936m2 = new C9936m2("Downloading", null);
                                        }
                                    } else if (ordinal != 2) {
                                        if (ordinal == 3) {
                                            if (f8 != null) {
                                                i11 = 100;
                                                num3 = Integer.valueOf(AbstractC5779a.m9570M(f8.floatValue() * 100));
                                            } else {
                                                i11 = 100;
                                                num3 = null;
                                            }
                                            if (num3 != null) {
                                                int m6301E2 = AbstractC3487a.m6301E(num3.intValue(), 0, i11);
                                                c9936m22 = new C9936m2(AbstractC0203L.m513n("Converting ", m6301E2, "%"), Float.valueOf(m6301E2 / 100.0f));
                                            } else {
                                                c9936m2 = new C9936m2("Converting", null);
                                            }
                                        } else if (ordinal == 4) {
                                            c9936m2 = null;
                                        } else {
                                            if (ordinal != 5) {
                                                throw new C0907f();
                                            }
                                            c9936m2 = new C9936m2("Failed", null);
                                        }
                                        c0911j = null;
                                    } else {
                                        if (f8 != null) {
                                            i10 = 100;
                                            num2 = Integer.valueOf(AbstractC5779a.m9570M(f8.floatValue() * 100));
                                        } else {
                                            i10 = 100;
                                            num2 = null;
                                        }
                                        if (num2 != null) {
                                            int m6301E3 = AbstractC3487a.m6301E(num2.intValue(), 0, i10);
                                            c9936m22 = new C9936m2(AbstractC0203L.m513n("Paused ", m6301E3, "%"), Float.valueOf(m6301E3 / 100.0f));
                                        } else {
                                            c9936m2 = new C9936m2("Paused", null);
                                            c0911j = null;
                                        }
                                    }
                                    c9936m2 = c9936m22;
                                    c0911j = null;
                                } else {
                                    it5 = it6;
                                    linkedHashMap = m7864F;
                                    c0911j = null;
                                    c9936m2 = new C9936m2("Queued", null);
                                }
                            } else {
                                it5 = it6;
                                linkedHashMap = m7864F;
                                c0911j = null;
                                c9936m2 = null;
                            }
                            C0911j c0911j2 = (c3356a22.m5994f() || c9936m2 != null) ? new C0911j(c3356a22, c9936m2) : c0911j;
                            if (c0911j2 != null) {
                                arrayList7.add(c0911j2);
                            }
                            it6 = it5;
                            m7864F = linkedHashMap;
                        }
                        AbstractC1154w.m2361v0(arrayList6, arrayList7);
                        m7864F = m7864F;
                    }
                    list = null;
                    m8497O6 = AbstractC1147p.m2324j1(arrayList6, new C9661I0(3));
                    c5155q3.m8525i0(m8497O6);
                } else {
                    list = null;
                }
                list2 = (List) m8497O6;
                z8 = false;
                c5155q3.m8536q(false);
            } else {
                list = null;
                z8 = false;
                list2 = c1157z;
            }
            c5155q3.m8536q(z8);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (m11513r((C3389h0) entry.getValue(), enumC9062H42)) {
                    List list5 = list2;
                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                        Iterator it7 = list5.iterator();
                        while (it7.hasNext()) {
                            if (AbstractC5444k.m9023c(((C3356a2) ((C0911j) it7.next()).f3268m).f12094a, str)) {
                                break;
                            }
                        }
                    }
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            C9435v6 c9435v6 = (C9435v6) m8605y.getValue();
            final List list6 = c9435v6 != null ? c9435v6.f39839c : list;
            if (list6 == null) {
                list6 = c1157z;
            }
            C9435v6 c9435v62 = (C9435v6) m8605y.getValue();
            List list7 = c9435v62 != null ? c9435v62.f39837a : list;
            if (list7 == null) {
                list7 = c1157z;
            }
            C9435v6 c9435v63 = (C9435v6) m8605y.getValue();
            List list8 = c9435v63 != null ? c9435v63.f39838b : list;
            if (list8 == null) {
                list8 = c1157z;
            }
            String obj10 = AbstractC7049p.m12333E1((String) interfaceC5122Z14.getValue()).toString();
            ArrayList arrayList8 = new ArrayList();
            Iterator it8 = list6.iterator();
            while (it8.hasNext()) {
                Object next = it8.next();
                C1157z c1157z2 = c1157z;
                C9462y6 c9462y62 = ((C9171T6) next).f38577a;
                EnumC9062H4 enumC9062H43 = enumC9062H42;
                C9132P2 c9132p2 = c9462y62.f39948b;
                Iterator it9 = it8;
                if (m11499d(obj10, c9132p2.f38352c, c9132p2.f38367r, c9462y62.f39950d)) {
                    arrayList8.add(next);
                }
                c1157z = c1157z2;
                enumC9062H42 = enumC9062H43;
                it8 = it9;
            }
            C1157z c1157z3 = c1157z;
            final EnumC9062H4 enumC9062H44 = enumC9062H42;
            if (linkedHashMap2.size() != 0) {
                Iterator it10 = linkedHashMap2.entrySet().iterator();
                if (it10.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it10.next();
                    if (it10.hasNext()) {
                        ArrayList arrayList9 = new ArrayList(linkedHashMap2.size());
                        arrayList9.add(new C0911j(entry2.getKey(), entry2.getValue()));
                        while (true) {
                            Map.Entry entry3 = (Map.Entry) it10.next();
                            arrayList9.add(new C0911j(entry3.getKey(), entry3.getValue()));
                            if (!it10.hasNext()) {
                                break;
                            }
                            InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z13;
                            interfaceC5122Z11 = interfaceC5122Z11;
                            list7 = list7;
                            c5155q3 = c5155q;
                            list2 = list2;
                            m8605y = m8605y;
                            interfaceC5122Z9 = interfaceC5122Z9;
                            list6 = list6;
                            arrayList8 = arrayList8;
                            i12 = i12;
                            interfaceC5122Z14 = interfaceC5122Z14;
                            context4 = context4;
                            interfaceC5122Z10 = interfaceC5122Z10;
                            c10207e5 = c10207e5;
                            linkedHashMap2 = linkedHashMap2;
                            interfaceC5122Z13 = interfaceC5122Z15;
                            list8 = list8;
                        }
                        list3 = arrayList9;
                    } else {
                        list3 = AbstractC4759u.m7871M(new C0911j(entry2.getKey(), entry2.getValue()));
                    }
                    arrayList = new ArrayList();
                    it = list3.iterator();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        C3389h0 c3389h0 = (C3389h0) ((C0911j) next2).f3269n;
                        Iterator it11 = it;
                        if (m11499d(obj10, c3389h0.f12233b, c3389h0.f12234c.toString())) {
                            arrayList.add(next2);
                        }
                        it = it11;
                    }
                    ArrayList arrayList10 = new ArrayList();
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Object next3 = it2.next();
                        Iterator it12 = it2;
                        C0911j c0911j3 = (C0911j) next3;
                        int i13 = i12;
                        if (m11499d(obj10, ((C3356a2) c0911j3.f3268m).m5990b().f12233b, ((C3356a2) c0911j3.f3268m).m5990b().f12234c.toString())) {
                            arrayList10.add(next3);
                        }
                        it2 = it12;
                        i12 = i13;
                    }
                    int i14 = i12;
                    ArrayList arrayList11 = new ArrayList();
                    it3 = list8.iterator();
                    while (it3.hasNext()) {
                        Object next4 = it3.next();
                        Iterator it13 = it3;
                        C5399s2 c5399s22 = (C5399s2) next4;
                        Object obj11 = obj5;
                        if (m11499d(obj10, c5399s22.f21973a.f21845b, c5399s22.f21975c.f22017a)) {
                            arrayList11.add(next4);
                        }
                        it3 = it13;
                        obj5 = obj11;
                    }
                    obj = obj5;
                    arrayList2 = new ArrayList();
                    it4 = list7.iterator();
                    while (it4.hasNext()) {
                        Object next5 = it4.next();
                        Iterator it14 = it4;
                        C9462y6 c9462y63 = (C9462y6) next5;
                        ArrayList arrayList12 = arrayList11;
                        C9132P2 c9132p22 = c9462y63.f39948b;
                        ArrayList arrayList13 = arrayList10;
                        if (m11499d(obj10, c9132p22.f38352c, c9132p22.f38367r, c9462y63.f39950d)) {
                            arrayList2.add(next5);
                        }
                        it4 = it14;
                        arrayList11 = arrayList12;
                        arrayList10 = arrayList13;
                    }
                    arrayList3 = arrayList10;
                    arrayList4 = arrayList11;
                    z9 = (!list6.isEmpty() && list7.isEmpty() && list8.isEmpty() && list2.isEmpty() && linkedHashMap2.isEmpty()) ? false : true;
                    z10 = (!arrayList8.isEmpty() && arrayList.isEmpty() && arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList2.isEmpty()) ? false : true;
                    FillElement fillElement = AbstractC6079e.f24408c;
                    C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, AbstractC9778V1.f41432j, 7);
                    c5155q3.m8506Y(-1224400529);
                    final InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z14;
                    c10207e = c10207e5;
                    final LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    final InterfaceC5122Z interfaceC5122Z17 = m8605y;
                    m8516e = c5155q3.m8516e(enumC9062H44.ordinal()) | c5155q3.m8522h(z9) | c5155q3.m8520g(interfaceC5122Z16) | c5155q3.m8522h(z10) | c5155q3.m8520g(m8605y) | c5155q3.m8524i(list6) | c5155q3.m8524i(list7) | c5155q3.m8524i(list8) | c5155q3.m8524i(list2) | c5155q3.m8524i(linkedHashMap2) | c5155q3.m8524i(arrayList8) | c5155q3.m8524i(c10207e) | c5155q3.m8524i(context4) | c5155q3.m8524i(arrayList) | ((i14 & 14) != 4) | c5155q3.m8524i(arrayList3) | c5155q3.m8524i(arrayList4) | c5155q3.m8524i(arrayList2);
                    m8497O = c5155q3.m8497O();
                    if (!m8516e || m8497O == obj) {
                        obj2 = obj;
                        final boolean z12 = z10;
                        final List list9 = list7;
                        final List list10 = list8;
                        final boolean z13 = z9;
                        interfaceC5122Z = interfaceC5122Z13;
                        final List list11 = list2;
                        final ArrayList arrayList14 = arrayList8;
                        final Context context5 = context4;
                        final InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z9;
                        m8497O = new InterfaceC5042c() { // from class: l5.K3
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj12) {
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj12;
                                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                EnumC9062H4 enumC9062H45 = enumC9062H44;
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9691L3(enumC9062H45, 0), true, 1676282086), 3);
                                InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z16;
                                boolean z14 = z13;
                                if (z14 || ((String) interfaceC5122Z19.getValue()).length() > 0) {
                                    AbstractC0203L.m501b(interfaceC0425y, "download-search", new C6928a(new C7206H0(8, interfaceC5122Z19), true, -1214800725), 2);
                                }
                                InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z;
                                String str2 = (String) interfaceC5122Z20.getValue();
                                if (str2 != null) {
                                    AbstractC0203L.m501b(interfaceC0425y, "download-operation-error", new C6928a(new C3968w0(str2, 22), true, -254526970), 2);
                                }
                                if (z14 && !z12) {
                                    AbstractC0203L.m501b(interfaceC0425y, "download-no-match", AbstractC9844c2.f41874a, 2);
                                }
                                if (((C9435v6) interfaceC5122Z17.getValue()) != null && list6.isEmpty() && list9.isEmpty() && list10.isEmpty() && list11.isEmpty() && linkedHashMap3.isEmpty()) {
                                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9691L3(enumC9062H45, 1), true, -1862667981), 3);
                                }
                                C9906j c9906j = new C9906j(21);
                                ArrayList arrayList15 = arrayList14;
                                int size = arrayList15.size();
                                C8382d c8382d = new C8382d(c9906j, 16, arrayList15);
                                C1012Z c1012z = new C1012Z(26, arrayList15, false);
                                C10207e c10207e6 = c10207e;
                                Context context6 = context5;
                                InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z18;
                                InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z10;
                                interfaceC0425y.mo988c(size, c8382d, c1012z, new C6928a(new C9744R3(arrayList15, c10207e6, context6, interfaceC5122Z20, interfaceC5122Z21, interfaceC5122Z22), true, -632812321));
                                C9906j c9906j2 = new C9906j(22);
                                ArrayList arrayList16 = arrayList;
                                int size2 = arrayList16.size();
                                C8382d c8382d2 = new C8382d(c9906j2, 17, arrayList16);
                                C1012Z c1012z2 = new C1012Z(27, arrayList16, false);
                                C9181U7 c9181u72 = c9181u7;
                                interfaceC0425y.mo988c(size2, c8382d2, c1012z2, new C6928a(new C9795X0(1, arrayList16, c9181u72), true, -632812321));
                                C9906j c9906j3 = new C9906j(23);
                                ArrayList arrayList17 = arrayList3;
                                interfaceC0425y.mo988c(arrayList17.size(), new C8382d(c9906j3, 13, arrayList17), new C1012Z(23, arrayList17, false), new C6928a(new C9736Q3(arrayList17, c9181u72, interfaceC5122Z11, 0), true, -632812321));
                                C9906j c9906j4 = new C9906j(24);
                                ArrayList arrayList18 = arrayList4;
                                interfaceC0425y.mo988c(arrayList18.size(), new C8382d(c9906j4, 14, arrayList18), new C1012Z(24, arrayList18, false), new C6928a(new C9736Q3(arrayList18, c9181u72, interfaceC5122Z22, 1), true, -632812321));
                                C9906j c9906j5 = new C9906j(25);
                                ArrayList arrayList19 = arrayList2;
                                interfaceC0425y.mo988c(arrayList19.size(), new C8382d(c9906j5, 15, arrayList19), new C1012Z(25, arrayList19, false), new C6928a(new C4949V(arrayList19, context6, c9181u72, interfaceC5122Z21, 4), true, -632812321));
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2 = c5155q;
                        interfaceC5122Z2 = interfaceC5122Z18;
                        interfaceC5122Z3 = interfaceC5122Z10;
                        c10207e2 = c10207e;
                        context = context5;
                        c5155q2.m8525i0(m8497O);
                    } else {
                        obj2 = obj;
                        c5155q2 = c5155q3;
                        c10207e2 = c10207e;
                        context = context4;
                        interfaceC5122Z2 = interfaceC5122Z9;
                        interfaceC5122Z = interfaceC5122Z13;
                        interfaceC5122Z3 = interfaceC5122Z10;
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19526c(fillElement, null, m10192c, null, null, null, false, (InterfaceC5042c) m8497O, c5155q, 390, 250);
                    C5155q c5155q4 = c5155q;
                    c9462y6 = (C9462y6) interfaceC5122Z2.getValue();
                    c5155q4.m8506Y(659598254);
                    if (c9462y6 != null) {
                        interfaceC5122Z6 = interfaceC5122Z2;
                        interfaceC5122Z4 = interfaceC5122Z;
                        interfaceC5122Z5 = interfaceC5122Z3;
                        context2 = context;
                        c10207e3 = c10207e2;
                        obj3 = obj2;
                    } else {
                        c5155q4.m8506Y(5004770);
                        Object m8497O7 = c5155q4.m8497O();
                        Object obj12 = obj2;
                        if (m8497O7 == obj12) {
                            m8497O7 = new C9935m1(25, interfaceC5122Z2);
                            c5155q4.m8525i0(m8497O7);
                        }
                        c5155q4.m8536q(false);
                        InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z2;
                        interfaceC5122Z4 = interfaceC5122Z;
                        context2 = context;
                        c10207e3 = c10207e2;
                        interfaceC5122Z5 = interfaceC5122Z3;
                        interfaceC5122Z6 = interfaceC5122Z19;
                        obj3 = obj12;
                        AbstractC4283O0.m7419a((InterfaceC5040a) m8497O7, AbstractC6929b.m12224b(630876160, new C5825i(6, interfaceC5122Z2, interfaceC5122Z, interfaceC5122Z3, context, c9462y6, c10207e2), c5155q4), null, AbstractC6929b.m12224b(-1564352706, new C3021Q(17, interfaceC5122Z19), c5155q4), AbstractC9844c2.f41877d, AbstractC6929b.m12224b(1585254939, new C3964v1(15, c9462y6), c5155q4), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772598, 16276);
                        c5155q4 = c5155q;
                    }
                    c5155q4.m8536q(false);
                    c5399s2 = (C5399s2) interfaceC5122Z5.getValue();
                    c5155q4.m8506Y(659613030);
                    if (c5399s2 != null) {
                        context3 = context2;
                        obj4 = obj3;
                    } else {
                        c5155q4.m8506Y(5004770);
                        Object m8497O8 = c5155q4.m8497O();
                        Object obj13 = obj3;
                        if (m8497O8 == obj13) {
                            interfaceC5122Z7 = interfaceC5122Z5;
                            m8497O8 = new C9935m1(26, interfaceC5122Z7);
                            c5155q4.m8525i0(m8497O8);
                        } else {
                            interfaceC5122Z7 = interfaceC5122Z5;
                        }
                        c5155q4.m8536q(false);
                        Context context6 = context2;
                        context3 = context6;
                        obj4 = obj13;
                        AbstractC4283O0.m7419a((InterfaceC5040a) m8497O8, AbstractC6929b.m12224b(746860804, new C5825i(7, interfaceC5122Z7, interfaceC5122Z4, interfaceC5122Z6, context6, c5399s2, c10207e3), c5155q4), null, AbstractC6929b.m12224b(-39137086, new C3021Q(18, interfaceC5122Z7), c5155q4), AbstractC9844c2.f41880g, AbstractC6929b.m12224b(-1218133921, new C3964v1(16, c5399s2), c5155q4), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772598, 16276);
                        c5155q4 = c5155q;
                    }
                    c5155q4.m8536q(false);
                    c3356a2 = (C3356a2) interfaceC5122Z11.getValue();
                    if (c3356a2 != null) {
                        c5155q4.m8506Y(5004770);
                        Object m8497O9 = c5155q4.m8497O();
                        if (m8497O9 == obj4) {
                            interfaceC5122Z8 = interfaceC5122Z11;
                            m8497O9 = new C9935m1(27, interfaceC5122Z8);
                            c5155q4.m8525i0(m8497O9);
                        } else {
                            interfaceC5122Z8 = interfaceC5122Z11;
                        }
                        c5155q4.m8536q(false);
                        AbstractC4283O0.m7419a((InterfaceC5040a) m8497O9, AbstractC6929b.m12224b(-874804015, new C3920m2(c3356a2, context3, interfaceC5122Z8, 21), c5155q4), null, AbstractC6929b.m12224b(-304532209, new C3021Q(19, interfaceC5122Z8), c5155q4), AbstractC9844c2.f41883j, AbstractC6929b.m12224b(550875500, new C3964v1(17, c3356a2), c5155q4), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772598, 16276);
                    }
                }
            }
            list3 = c1157z3;
            arrayList = new ArrayList();
            it = list3.iterator();
            while (it.hasNext()) {
            }
            ArrayList arrayList102 = new ArrayList();
            it2 = list2.iterator();
            while (it2.hasNext()) {
            }
            int i142 = i12;
            ArrayList arrayList112 = new ArrayList();
            it3 = list8.iterator();
            while (it3.hasNext()) {
            }
            obj = obj5;
            arrayList2 = new ArrayList();
            it4 = list7.iterator();
            while (it4.hasNext()) {
            }
            arrayList3 = arrayList102;
            arrayList4 = arrayList112;
            if (!list6.isEmpty()) {
            }
            if (!arrayList8.isEmpty()) {
            }
            FillElement fillElement2 = AbstractC6079e.f24408c;
            C0253r0 m10192c2 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, AbstractC9778V1.f41432j, 7);
            c5155q3.m8506Y(-1224400529);
            final InterfaceC5122Z interfaceC5122Z162 = interfaceC5122Z14;
            c10207e = c10207e5;
            final LinkedHashMap linkedHashMap32 = linkedHashMap2;
            final InterfaceC5122Z interfaceC5122Z172 = m8605y;
            m8516e = c5155q3.m8516e(enumC9062H44.ordinal()) | c5155q3.m8522h(z9) | c5155q3.m8520g(interfaceC5122Z162) | c5155q3.m8522h(z10) | c5155q3.m8520g(m8605y) | c5155q3.m8524i(list6) | c5155q3.m8524i(list7) | c5155q3.m8524i(list8) | c5155q3.m8524i(list2) | c5155q3.m8524i(linkedHashMap2) | c5155q3.m8524i(arrayList8) | c5155q3.m8524i(c10207e) | c5155q3.m8524i(context4) | c5155q3.m8524i(arrayList) | ((i142 & 14) != 4) | c5155q3.m8524i(arrayList3) | c5155q3.m8524i(arrayList4) | c5155q3.m8524i(arrayList2);
            m8497O = c5155q3.m8497O();
            if (m8516e) {
            }
            obj2 = obj;
            final boolean z122 = z10;
            final List list92 = list7;
            final List list102 = list8;
            final boolean z132 = z9;
            interfaceC5122Z = interfaceC5122Z13;
            final List list112 = list2;
            final ArrayList arrayList142 = arrayList8;
            final Context context52 = context4;
            final InterfaceC5122Z interfaceC5122Z182 = interfaceC5122Z9;
            m8497O = new InterfaceC5042c() { // from class: l5.K3
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj122) {
                    InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj122;
                    AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                    EnumC9062H4 enumC9062H45 = enumC9062H44;
                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9691L3(enumC9062H45, 0), true, 1676282086), 3);
                    InterfaceC5122Z interfaceC5122Z192 = interfaceC5122Z162;
                    boolean z14 = z132;
                    if (z14 || ((String) interfaceC5122Z192.getValue()).length() > 0) {
                        AbstractC0203L.m501b(interfaceC0425y, "download-search", new C6928a(new C7206H0(8, interfaceC5122Z192), true, -1214800725), 2);
                    }
                    InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z;
                    String str2 = (String) interfaceC5122Z20.getValue();
                    if (str2 != null) {
                        AbstractC0203L.m501b(interfaceC0425y, "download-operation-error", new C6928a(new C3968w0(str2, 22), true, -254526970), 2);
                    }
                    if (z14 && !z122) {
                        AbstractC0203L.m501b(interfaceC0425y, "download-no-match", AbstractC9844c2.f41874a, 2);
                    }
                    if (((C9435v6) interfaceC5122Z172.getValue()) != null && list6.isEmpty() && list92.isEmpty() && list102.isEmpty() && list112.isEmpty() && linkedHashMap32.isEmpty()) {
                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9691L3(enumC9062H45, 1), true, -1862667981), 3);
                    }
                    C9906j c9906j = new C9906j(21);
                    ArrayList arrayList15 = arrayList142;
                    int size = arrayList15.size();
                    C8382d c8382d = new C8382d(c9906j, 16, arrayList15);
                    C1012Z c1012z = new C1012Z(26, arrayList15, false);
                    C10207e c10207e6 = c10207e;
                    Context context62 = context52;
                    InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z182;
                    InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z10;
                    interfaceC0425y.mo988c(size, c8382d, c1012z, new C6928a(new C9744R3(arrayList15, c10207e6, context62, interfaceC5122Z20, interfaceC5122Z21, interfaceC5122Z22), true, -632812321));
                    C9906j c9906j2 = new C9906j(22);
                    ArrayList arrayList16 = arrayList;
                    int size2 = arrayList16.size();
                    C8382d c8382d2 = new C8382d(c9906j2, 17, arrayList16);
                    C1012Z c1012z2 = new C1012Z(27, arrayList16, false);
                    C9181U7 c9181u72 = c9181u7;
                    interfaceC0425y.mo988c(size2, c8382d2, c1012z2, new C6928a(new C9795X0(1, arrayList16, c9181u72), true, -632812321));
                    C9906j c9906j3 = new C9906j(23);
                    ArrayList arrayList17 = arrayList3;
                    interfaceC0425y.mo988c(arrayList17.size(), new C8382d(c9906j3, 13, arrayList17), new C1012Z(23, arrayList17, false), new C6928a(new C9736Q3(arrayList17, c9181u72, interfaceC5122Z11, 0), true, -632812321));
                    C9906j c9906j4 = new C9906j(24);
                    ArrayList arrayList18 = arrayList4;
                    interfaceC0425y.mo988c(arrayList18.size(), new C8382d(c9906j4, 14, arrayList18), new C1012Z(24, arrayList18, false), new C6928a(new C9736Q3(arrayList18, c9181u72, interfaceC5122Z22, 1), true, -632812321));
                    C9906j c9906j5 = new C9906j(25);
                    ArrayList arrayList19 = arrayList2;
                    interfaceC0425y.mo988c(arrayList19.size(), new C8382d(c9906j5, 15, arrayList19), new C1012Z(25, arrayList19, false), new C6928a(new C4949V(arrayList19, context62, c9181u72, interfaceC5122Z21, 4), true, -632812321));
                    return C0900B.f3255a;
                }
            };
            c5155q2 = c5155q;
            interfaceC5122Z2 = interfaceC5122Z182;
            interfaceC5122Z3 = interfaceC5122Z10;
            c10207e2 = c10207e;
            context = context52;
            c5155q2.m8525i0(m8497O);
            c5155q2.m8536q(false);
            AbstractC12295c.m19526c(fillElement2, null, m10192c2, null, null, null, false, (InterfaceC5042c) m8497O, c5155q, 390, 250);
            C5155q c5155q42 = c5155q;
            c9462y6 = (C9462y6) interfaceC5122Z2.getValue();
            c5155q42.m8506Y(659598254);
            if (c9462y6 != null) {
            }
            c5155q42.m8536q(false);
            c5399s2 = (C5399s2) interfaceC5122Z5.getValue();
            c5155q42.m8506Y(659613030);
            if (c5399s2 != null) {
            }
            c5155q42.m8536q(false);
            c3356a2 = (C3356a2) interfaceC5122Z11.getValue();
            if (c3356a2 != null) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 9);
        }
    }

    /* renamed from: d */
    public static final boolean m11499d(String str, String... strArr) {
        if (!AbstractC7049p.m12354c1(str)) {
            for (String str2 : strArr) {
                if (!AbstractC7049p.m12340O0(str2, str, true)) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static final void m11500e(C9181U7 c9181u7, C3389h0 c3389h0, C9936m2 c9936m2, InterfaceC5040a interfaceC5040a, C3356a2 c3356a2, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8, int i9) {
        InterfaceC5040a interfaceC5040a3;
        int i10;
        InterfaceC5040a interfaceC5040a4;
        int i11;
        C3356a2 c3356a22;
        InterfaceC5040a interfaceC5040a5;
        c5155q.m8509a0(1855766287);
        int i12 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8524i(c3389h0) ? 32 : 16) | (c5155q.m8520g(c9936m2) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            interfaceC5040a3 = interfaceC5040a;
            i12 |= c5155q.m8524i(interfaceC5040a3) ? 2048 : 1024;
        } else {
            interfaceC5040a3 = interfaceC5040a;
        }
        int i13 = i9 & 16;
        if (i13 != 0) {
            i10 = i12 | 24576;
        } else {
            i10 = i12 | ((32768 & i8) == 0 ? c5155q.m8520g(c3356a2) : c5155q.m8524i(c3356a2) ? 16384 : 8192);
        }
        int i14 = i9 & 32;
        if (i14 != 0) {
            i11 = i10 | 196608;
            interfaceC5040a4 = interfaceC5040a2;
        } else {
            interfaceC5040a4 = interfaceC5040a2;
            i11 = i10 | (c5155q.m8524i(interfaceC5040a4) ? 131072 : 65536);
        }
        if ((74899 & i11) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c3356a22 = c3356a2;
            interfaceC5040a5 = interfaceC5040a4;
        } else {
            C3356a2 c3356a23 = i13 != 0 ? null : c3356a2;
            InterfaceC5040a interfaceC5040a6 = i14 != 0 ? null : interfaceC5040a4;
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C9132P2 m15345m = c9181u7.f38640b.m15345m(c3389h0.f12232a);
            if (m15345m == null) {
                String m15198a = c9181u7.f38639a.m15198a();
                int m15186q = AbstractC9053G4.m15186q(c3389h0.f12232a, 1);
                String str = c3389h0.f12237f;
                if (str == null) {
                    str = "";
                }
                m15345m = new C9132P2(c3389h0.f12232a, 0, c3389h0.f12233b, m15198a, "TV", 0, 0, 1, 0, false, m15186q, str, null, null, null, null, null, null, false, false, null, 16773120);
            }
            String upperCase = c3389h0.f12239h.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            String m515p = AbstractC0203L.m515p(new StringBuilder("Episode "), c3389h0.f12234c, " · ", upperCase);
            c5155q.m8506Y(979995173);
            C6928a m12224b = c3356a23 != null ? AbstractC6929b.m12224b(-813339247, new C3850Y0((Object) c3356a23, (Object) context, (Object) c9936m2, interfaceC5040a6, 18), c5155q) : null;
            c5155q.m8536q(false);
            AbstractC9802X7.m16003p(m15345m, m515p, interfaceC5040a3, null, c9936m2, m12224b, c5155q, ((i11 >> 3) & 896) | ((i11 << 6) & 57344), 8);
            c3356a22 = c3356a23;
            interfaceC5040a5 = interfaceC5040a6;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3940q2(c9181u7, c3389h0, c9936m2, interfaceC5040a, c3356a22, interfaceC5040a5, i8, i9);
        }
    }

    /* renamed from: f */
    public static final void m11501f(C9181U7 c9181u7, C5155q c5155q, int i8) {
        c5155q.m8509a0(-2013643197);
        int i9 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8504W(1919140014, c9181u7.f38639a);
            m11498c(c9181u7, c5155q, i9 & 14);
            c5155q.m8536q(false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 10);
        }
    }

    /* renamed from: g */
    public static final void m11502g(InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        InterfaceC5040a interfaceC5040a2;
        C5155q c5155q2;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(-1990265542);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5040a2 = interfaceC5040a;
            c5155q2 = c5155q;
        } else {
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C0853p.f3042i, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10237e2, c5155q);
            interfaceC5040a2 = interfaceC5040a;
            c5155q2 = c5155q;
            AbstractC4582z.m7608g(interfaceC5040a2, null, false, AbstractC7284o.f29689a, AbstractC6929b.m12224b(386715001, new C3963v0(9, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(-1586450377, new C7308w(m8606z, m8606z2, 0), c5155q), c5155q2, 1600518, 38);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6364O(i8, 6, interfaceC5040a2);
        }
    }

    /* renamed from: h */
    public static final void m11503h(C9181U7 c9181u7, String str, C5155q c5155q, int i8) {
        int i9 = 1;
        AbstractC5444k.m9028h(c9181u7, "session");
        AbstractC5444k.m9028h(str, "id");
        c5155q.m8509a0(625096007);
        if ((((c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8520g(str) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC9300h2.f39203a.mo8381a(c9181u7.f38639a), AbstractC3682f.f13371a.mo8381a(AbstractC3682f.m6852e(c5155q))}, AbstractC6929b.m12224b(-185742841, new C3979y1(str, 25, c9181u7), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9999t2(c9181u7, str, i8, i9);
        }
    }

    /* renamed from: i */
    public static final void m11504i(C9181U7 c9181u7, C9056G7 c9056g7, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        C9056G7 c9056g72;
        boolean z8;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(c9056g7, "route");
        c5155q2.m8509a0(1900546584);
        int i9 = i8 | (c5155q2.m8520g(c9181u7) ? 4 : 2) | (c5155q2.m8520g(c9056g7) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q2.m8506Y(5004770);
            int i10 = i9 & 112;
            boolean z9 = i10 == 32;
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z9 || m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1224400529);
            boolean m8524i = (i10 == 32) | c5155q2.m8524i(context);
            int i11 = i9 & 14;
            boolean m8520g = m8524i | (i11 == 4) | c5155q2.m8520g(interfaceC5122Z2);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                C9762T3 c9762t3 = new C9762T3(c9181u7, c9056g7, context, interfaceC5122Z, null);
                c9056g72 = c9056g7;
                c5155q2.m8525i0(c9762t3);
                m8497O2 = c9762t3;
            } else {
                c9056g72 = c9056g7;
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q2, c9056g72);
            if (AbstractC5444k.m9023c((Boolean) interfaceC5122Z.getValue(), Boolean.TRUE)) {
                c5155q2.m8506Y(-1382751062);
                c5155q2.m8504W(1064191622, c9056g72);
                AbstractC6689e.m11975s(c9181u7, c9056g72.f37908a, 1, true, c5155q, i11 | 3456, 0);
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
                c5155q2.m8536q(false);
            } else {
                if (AbstractC5444k.m9023c((Boolean) interfaceC5122Z.getValue(), Boolean.FALSE)) {
                    c5155q2.m8506Y(1064195090);
                    AbstractC4237E3.m7395b("This saved chapter is missing from this device.", null, ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131066);
                    c5155q2 = c5155q;
                    z8 = false;
                } else {
                    z8 = false;
                    c5155q2.m8506Y(-1369604086);
                }
                c5155q2.m8536q(z8);
            }
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c9181u7, c9056g7, i8, 20);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:291:0x01e6, code lost:
    
        if (r2 != null) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0167  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11505j(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str, String str2) {
        String str3;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C3679c c3679c;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        C2254S9 c2254s9;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        InterfaceC5122Z interfaceC5122Z9;
        C10257p c10257p;
        InterfaceC7738q m10176b;
        InterfaceC7738q m10214e;
        C3679c c3679c2;
        int i9;
        C10207e c10207e;
        C2254S9 c2254s92;
        AbstractC5148m0 abstractC5148m0;
        InterfaceC5122Z interfaceC5122Z10;
        InterfaceC5122Z interfaceC5122Z11;
        int i10;
        float f8;
        InterfaceC5122Z interfaceC5122Z12;
        InterfaceC7738q m10214e2;
        InterfaceC7738q m10214e3;
        InterfaceC7738q mo536a;
        InterfaceC7738q mo536a2;
        InterfaceC7738q mo536a3;
        InterfaceC5122Z interfaceC5122Z13;
        InterfaceC5122Z interfaceC5122Z14;
        InterfaceC5122Z interfaceC5122Z15;
        C10207e c10207e2;
        InterfaceC5122Z interfaceC5122Z16;
        C2254S9 c2254s93;
        C10257p c10257p2;
        InterfaceC5122Z interfaceC5122Z17;
        C7735n c7735n;
        C7735n c7735n2;
        int i11;
        Object obj;
        C2240R9 c2240r9;
        int i12;
        C10207e c10207e3;
        InterfaceC5122Z interfaceC5122Z18;
        Context context;
        String m8444o;
        InterfaceC5122Z interfaceC5122Z19;
        InterfaceC5122Z interfaceC5122Z20;
        InterfaceC7738q m10214e4;
        InterfaceC7738q mo536a4;
        InterfaceC7738q mo536a5;
        InterfaceC7738q mo536a6;
        AbstractC5444k.m9028h(str, "initialQuery");
        AbstractC5444k.m9028h(str2, "initialEpisode");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(interfaceC5042c, "onAttach");
        c5155q.m8509a0(1602737927);
        int i13 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024);
        if ((i13 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC3489c.m6447a(false, interfaceC5040a, c5155q, (i13 >> 3) & 112, 1);
            C2254S9 c2254s94 = AbstractC10102f.f43271c;
            if (c2254s94 == null) {
                AbstractC5444k.m9032l("openSubtitles");
                throw null;
            }
            C3679c c3679c3 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            Context applicationContext = ((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b)).getApplicationContext();
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8497O == obj2) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e4 = ((C5171y) m8497O).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj2) {
                m8497O2 = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p3 = (C10257p) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj2) {
                m507h = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p4 = (C10257p) m507h;
            c5155q.m8536q(false);
            C12460x c12460x = C12460x.f52493a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C12460x.f52500h, c5155q);
            c5155q.m8506Y(5004770);
            int i14 = i13 & 14;
            boolean z8 = i14 == 4;
            Object m8497O3 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (z8 || m8497O3 == obj2) {
                m8497O3 = AbstractC5157r.m8564S(str, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z21 = (InterfaceC5122Z) m8497O3;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj2) {
                m507h2 = AbstractC5157r.m8564S("", c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            int i15 = i13 & 112;
            boolean z9 = i15 == 32;
            Object m8497O4 = c5155q.m8497O();
            if (z9 || m8497O4 == obj2) {
                AbstractC5444k.m9028h(str2, "value");
                Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(str2).toString());
                if (m12381w0 != null) {
                    double doubleValue = m12381w0.doubleValue();
                    if (doubleValue < 1.0d || doubleValue % 1.0d != 0.0d || doubleValue > 9999.0d) {
                        m12381w0 = null;
                    }
                    if (m12381w0 != null) {
                        str3 = Integer.valueOf((int) m12381w0.doubleValue()).toString();
                        if (str3 == null) {
                            str3 = "";
                        }
                        m8497O4 = AbstractC5157r.m8564S(str3, c5112u);
                        c5155q.m8525i0(m8497O4);
                    }
                }
                str3 = null;
                if (str3 == null) {
                }
                m8497O4 = AbstractC5157r.m8564S(str3, c5112u);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z23 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            C2880c2 c2880c2 = C2880c2.f10210a;
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10156P0, c5155q);
            Object obj3 = (String) m8606z2.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(obj3);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g || m8497O5 == obj2) {
                String str4 = (String) m8606z2.getValue();
                if (AbstractC7049p.m12354c1(str4)) {
                    String language = Locale.getDefault().getLanguage();
                    AbstractC5444k.m9027g(language, "getLanguage(...)");
                    String lowerCase = AbstractC7049p.m12333E1(language).toString().toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    if (!AbstractC8939a.m14907a("[a-z]{2,3}").m12325e(lowerCase)) {
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        str4 = lowerCase.equals("en") ? "en" : lowerCase.concat(",en");
                    }
                    str4 = "en";
                }
                m8497O5 = AbstractC5157r.m8564S(str4, c5112u);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z24 = (InterfaceC5122Z) m8497O5;
            Object m413y = AbstractC0165m.m413y(1849434622, c5155q);
            if (m413y == obj2) {
                m413y = AbstractC5157r.m8564S(C1157z.f3959m, C5112U.f20651r);
                c5155q.m8525i0(m413y);
            }
            InterfaceC5122Z interfaceC5122Z25 = (InterfaceC5122Z) m413y;
            Object m413y2 = AbstractC0165m.m413y(1849434622, c5155q);
            if (m413y2 == obj2) {
                m413y2 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m413y2);
            }
            InterfaceC5122Z interfaceC5122Z26 = (InterfaceC5122Z) m413y2;
            Object m413y3 = AbstractC0165m.m413y(1849434622, c5155q);
            if (m413y3 == obj2) {
                m413y3 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m413y3);
            }
            InterfaceC5122Z interfaceC5122Z27 = (InterfaceC5122Z) m413y3;
            Object m413y4 = AbstractC0165m.m413y(1849434622, c5155q);
            if (m413y4 == obj2) {
                m413y4 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m413y4);
            }
            InterfaceC5122Z interfaceC5122Z28 = (InterfaceC5122Z) m413y4;
            c5155q.m8539t();
            c5155q.m8506Y(-1633490746);
            boolean z10 = (i15 == 32) | (i14 == 4);
            Object m8497O6 = c5155q.m8497O();
            if (z10 || m8497O6 == obj2) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z29 = (InterfaceC5122Z) m8497O6;
            c5155q.m8539t();
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O7 = c5155q.m8497O();
            if (m8497O7 == obj2) {
                m8497O7 = new C8273x2(c10257p3, null);
                c5155q.m8525i0(m8497O7);
            }
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q, c0900b);
            Boolean bool = (Boolean) m8606z.getValue();
            bool.getClass();
            c5155q.m8506Y(-1224400529);
            boolean m8520g2 = c5155q.m8520g(m8606z) | c5155q.m8520g(interfaceC5122Z29) | c5155q.m8520g(interfaceC5122Z24) | c5155q.m8520g(interfaceC5122Z21) | c5155q.m8520g(interfaceC5122Z23) | c5155q.m8524i(c2254s94) | c5155q.m8520g(c3679c3);
            Object m8497O8 = c5155q.m8497O();
            if (m8520g2 || m8497O8 == obj2) {
                m8497O8 = new C8283y2(m8606z, interfaceC5122Z29, interfaceC5122Z26, c3679c3, interfaceC5122Z24, interfaceC5122Z21, interfaceC5122Z23, interfaceC5122Z27, c2254s94, interfaceC5122Z22, interfaceC5122Z25, interfaceC5122Z28, c10257p4, null);
                interfaceC5122Z = m8606z;
                interfaceC5122Z2 = interfaceC5122Z26;
                c3679c = c3679c3;
                interfaceC5122Z3 = interfaceC5122Z24;
                interfaceC5122Z4 = interfaceC5122Z21;
                interfaceC5122Z5 = interfaceC5122Z23;
                interfaceC5122Z6 = interfaceC5122Z27;
                c2254s9 = c2254s94;
                interfaceC5122Z7 = interfaceC5122Z22;
                interfaceC5122Z8 = interfaceC5122Z25;
                interfaceC5122Z9 = interfaceC5122Z28;
                c10257p = c10257p4;
                c5155q.m8525i0(m8497O8);
            } else {
                interfaceC5122Z5 = interfaceC5122Z23;
                c3679c = c3679c3;
                interfaceC5122Z = m8606z;
                interfaceC5122Z2 = interfaceC5122Z26;
                interfaceC5122Z6 = interfaceC5122Z27;
                interfaceC5122Z7 = interfaceC5122Z22;
                interfaceC5122Z8 = interfaceC5122Z25;
                interfaceC5122Z9 = interfaceC5122Z28;
                c10257p = c10257p4;
                interfaceC5122Z3 = interfaceC5122Z24;
                c2254s9 = c2254s94;
                interfaceC5122Z4 = interfaceC5122Z21;
            }
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O8, c5155q, bool);
            C7735n c7735n3 = C7735n.f31624m;
            InterfaceC7738q m10213d = AbstractC6079e.m10213d(c7735n3);
            int i16 = C10548x.f44722j;
            m10176b = AbstractC6065a.m10176b(m10213d, C10548x.m17061c(0.72f, AbstractC10513V.m16909s()), AbstractC10513V.f44630a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int m8555J = AbstractC5157r.m8555J(c5155q);
            InterfaceC5142j0 m8483A = c5155q.m8483A();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a m3068a = C1390k.m3068a();
            if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q.m8513c0();
            if (c5155q.m8486D()) {
                c5155q.m8532m(m3068a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A);
            C1386i m3069b = C1390k.m3069b();
            if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J))) {
                AbstractC10303E.m16437A(m8555J, c5155q, m8555J, m3069b);
            }
            AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c);
            float f9 = 20;
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6079e.m10214e(AbstractC6079e.m10227r(AbstractC6079e.m10212c(c7735n3, 0.94f), 0.0f, 620, 1), 0.94f), AbstractC10513V.m16895e(4279966495L), AbstractC1523g.m3266b(f9));
            c5155q.m8506Y(1849434622);
            Object m8497O9 = c5155q.m8497O();
            if (m8497O9 == obj2) {
                m8497O9 = new C8103g2(5);
                c5155q.m8525i0(m8497O9);
            }
            c5155q.m8539t();
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC0220b.m549k(AbstractC8970b.m15015T(AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10176b2, (InterfaceC5042c) m8497O9)), AbstractC8970b.m15009J(c5155q))), f9);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int m8555J2 = AbstractC5157r.m8555J(c5155q);
            InterfaceC5142j0 m8483A2 = c5155q.m8483A();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC5040a m3068a2 = C1390k.m3068a();
            if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q.m8513c0();
            if (c5155q.m8486D()) {
                c5155q.m8532m(m3068a2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A2);
            C1386i m3069b2 = C1390k.m3069b();
            if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J2))) {
                AbstractC10303E.m16437A(m8555J2, c5155q, m8555J2, m3069b2);
            }
            AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c2);
            c5155q.m8506Y(441839003);
            m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0224d m570a = AbstractC0240l.m570a();
            C7729h c7729h = C7723b.f31609w;
            C0265x0 m589b = AbstractC0261v0.m589b(m570a, c7729h, c5155q, 54);
            int m8555J3 = AbstractC5157r.m8555J(c5155q);
            InterfaceC5142j0 m8483A3 = c5155q.m8483A();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10214e);
            InterfaceC5040a m3068a3 = C1390k.m3068a();
            if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                AbstractC5157r.m8558M();
                throw null;
            }
            c5155q.m8513c0();
            if (c5155q.m8486D()) {
                c5155q.m8532m(m3068a3);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A3);
            C1386i m3069b3 = C1390k.m3069b();
            if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J3))) {
                AbstractC10303E.m16437A(m8555J3, c5155q, m8555J3, m3069b3);
            }
            AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c3);
            long m16911u = AbstractC10513V.m16911u();
            C4871t c4871t = C4871t.f19467n;
            C4871t c4871t2 = C4871t.f19475v;
            AbstractC5148m0 abstractC5148m02 = AbstractC4277M3.f16205a;
            InterfaceC5122Z interfaceC5122Z30 = interfaceC5122Z3;
            InterfaceC5122Z interfaceC5122Z31 = interfaceC5122Z5;
            AbstractC4237E3.m7395b("OpenSubtitles", null, m16911u, 0L, c4871t2, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m02)).f16146g, c5155q, 196998, 0, 65498);
            C3679c c3679c4 = c3679c;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            InterfaceC5122Z interfaceC5122Z32 = interfaceC5122Z4;
            C2254S9 c2254s95 = c2254s9;
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6093a.m10257b(c7735n3, c10257p3), m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q, 0, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(-683866428, new C3846X0(m6858c, 7), c5155q), c5155q, ((i13 >> 6) & 14) | 196608, 20);
            c5155q.m8538s();
            AbstractC4237E3.m7395b("Uses the free OpenSubtitles REST API. No paid AI translation or transcription services are used.", null, C10548x.m17061c(0.68f, AbstractC10513V.m16911u()), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m02)).m7414b(), c5155q, 390, 0, 65530);
            float f10 = 16;
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n3, f10));
            c5155q.m8506Y(1122664347);
            if (AbstractC7049p.m12354c1("")) {
                AbstractC4237E3.m7395b("Online search is not configured in this build. Add a free OpenSubtitles API consumer key as the openSubtitlesApiKey Gradle property or OPEN_SUBTITLES_API_KEY environment variable. Manual file import still works.", null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16790w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m02)).m7413a(), c5155q, 6, 0, 65530);
                c5155q.m8539t();
                c5155q.m8539t();
            } else {
                c5155q.m8539t();
                c5155q.m8506Y(1122679800);
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c5155q.m8539t();
                    boolean m6847i = c3679c4.m6847i();
                    C0269z0 c0269z0 = C0269z0.f889a;
                    C7729h c7729h2 = C7723b.f31608v;
                    if (m6847i) {
                        c5155q.m8506Y(443788592);
                        String str5 = (String) interfaceC5122Z32.getValue();
                        c5155q.m8506Y(5004770);
                        boolean m8520g3 = c5155q.m8520g(interfaceC5122Z32);
                        Object m8497O10 = c5155q.m8497O();
                        if (m8520g3 || m8497O10 == obj2) {
                            m8497O10 = new C8083e2(4, interfaceC5122Z32);
                            c5155q.m8525i0(m8497O10);
                        }
                        InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O10;
                        c5155q.m8539t();
                        c5155q.m8506Y(-1224400529);
                        f8 = f10;
                        boolean m8524i = c5155q.m8524i(c10207e4) | c5155q.m8520g(interfaceC5122Z30) | c5155q.m8520g(interfaceC5122Z32) | c5155q.m8520g(interfaceC5122Z31) | c5155q.m8524i(c2254s95) | c5155q.m8520g(c3679c4);
                        Object m8497O11 = c5155q.m8497O();
                        if (m8524i || m8497O11 == obj2) {
                            interfaceC5122Z19 = interfaceC5122Z31;
                            InterfaceC5122Z interfaceC5122Z33 = interfaceC5122Z7;
                            m8497O11 = new C8263w2(c10207e4, c3679c4, interfaceC5122Z2, interfaceC5122Z30, interfaceC5122Z32, interfaceC5122Z19, interfaceC5122Z6, c2254s95, interfaceC5122Z33, interfaceC5122Z8, interfaceC5122Z9, c10257p);
                            c10207e = c10207e4;
                            interfaceC5122Z20 = interfaceC5122Z30;
                            interfaceC5122Z10 = interfaceC5122Z32;
                            c2254s92 = c2254s95;
                            interfaceC5122Z11 = interfaceC5122Z33;
                            c5155q.m8525i0(m8497O11);
                        } else {
                            c10207e = c10207e4;
                            interfaceC5122Z20 = interfaceC5122Z30;
                            interfaceC5122Z10 = interfaceC5122Z32;
                            interfaceC5122Z19 = interfaceC5122Z31;
                            c2254s92 = c2254s95;
                            interfaceC5122Z11 = interfaceC5122Z7;
                        }
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O11;
                        c5155q.m8539t();
                        c3679c2 = c3679c4;
                        i9 = i13;
                        abstractC5148m0 = abstractC5148m02;
                        i10 = 10;
                        interfaceC5122Z12 = interfaceC5122Z19;
                        AbstractC3673N.m6832a(str5, interfaceC5042c2, "Anime or movie title", null, null, 3, interfaceC5040a2, null, null, null, null, false, false, null, 0.0f, null, c5155q, 196992, 0, 65432);
                        float f11 = 10;
                        AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n3, f11));
                        m10214e4 = AbstractC6079e.m10214e(c7735n3, 1.0f);
                        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f11), c7729h2, c5155q, 6);
                        int m8555J4 = AbstractC5157r.m8555J(c5155q);
                        InterfaceC5142j0 m8483A4 = c5155q.m8483A();
                        InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10214e4);
                        InterfaceC5040a m3068a4 = C1390k.m3068a();
                        if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                            AbstractC5157r.m8558M();
                            throw null;
                        }
                        c5155q.m8513c0();
                        if (c5155q.m8486D()) {
                            c5155q.m8532m(m3068a4);
                        } else {
                            c5155q.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m589b2);
                        AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A4);
                        C1386i m3069b4 = C1390k.m3069b();
                        if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J4))) {
                            AbstractC10303E.m16437A(m8555J4, c5155q, m8555J4, m3069b4);
                        }
                        AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c4);
                        String str6 = (String) interfaceC5122Z11.getValue();
                        EnumC3674O enumC3674O = EnumC3674O.f13352p;
                        mo536a4 = c0269z0.mo536a(c7735n3, 0.25f, true);
                        c5155q.m8506Y(5004770);
                        Object m8497O12 = c5155q.m8497O();
                        if (m8497O12 == obj2) {
                            m8497O12 = new C8083e2(5, interfaceC5122Z11);
                            c5155q.m8525i0(m8497O12);
                        }
                        c5155q.m8539t();
                        AbstractC3673N.m6832a(str6, (InterfaceC5042c) m8497O12, "Season", mo536a4, enumC3674O, 0, null, null, null, null, null, false, false, null, 0.0f, null, c5155q, 25008, 0, 65504);
                        String str7 = (String) interfaceC5122Z12.getValue();
                        mo536a5 = c0269z0.mo536a(c7735n3, 0.25f, true);
                        c5155q.m8506Y(5004770);
                        boolean m8520g4 = c5155q.m8520g(interfaceC5122Z12);
                        Object m8497O13 = c5155q.m8497O();
                        if (m8520g4 || m8497O13 == obj2) {
                            m8497O13 = new C8083e2(6, interfaceC5122Z12);
                            c5155q.m8525i0(m8497O13);
                        }
                        c5155q.m8539t();
                        AbstractC3673N.m6832a(str7, (InterfaceC5042c) m8497O13, "Episode", mo536a5, enumC3674O, 0, null, null, null, null, null, false, false, null, 0.0f, null, c5155q, 24960, 0, 65504);
                        String str8 = (String) interfaceC5122Z20.getValue();
                        c5155q.m8506Y(5004770);
                        InterfaceC5122Z interfaceC5122Z34 = interfaceC5122Z20;
                        boolean m8520g5 = c5155q.m8520g(interfaceC5122Z34);
                        Object m8497O14 = c5155q.m8497O();
                        if (m8520g5 || m8497O14 == obj2) {
                            m8497O14 = new C8083e2(7, interfaceC5122Z34);
                            c5155q.m8525i0(m8497O14);
                        }
                        c5155q.m8539t();
                        mo536a6 = c0269z0.mo536a(c7735n3, 0.5f, true);
                        AbstractC3673N.m6832a(str8, (InterfaceC5042c) m8497O14, "Languages: en, es, fr", mo536a6, null, 0, null, null, null, null, null, false, false, null, 0.0f, null, c5155q, 384, 0, 65520);
                        c5155q.m8538s();
                        c5155q.m8539t();
                        interfaceC5122Z13 = interfaceC5122Z34;
                    } else {
                        c3679c2 = c3679c4;
                        i9 = i13;
                        c10207e = c10207e4;
                        c2254s92 = c2254s95;
                        abstractC5148m0 = abstractC5148m02;
                        interfaceC5122Z10 = interfaceC5122Z32;
                        interfaceC5122Z11 = interfaceC5122Z7;
                        i10 = 10;
                        f8 = f10;
                        interfaceC5122Z12 = interfaceC5122Z31;
                        c5155q.m8506Y(445830035);
                        String str9 = (String) interfaceC5122Z10.getValue();
                        m10214e2 = AbstractC6079e.m10214e(c7735n3, 1.0f);
                        c5155q.m8506Y(5004770);
                        boolean m8520g6 = c5155q.m8520g(interfaceC5122Z10);
                        Object m8497O15 = c5155q.m8497O();
                        if (m8520g6 || m8497O15 == obj2) {
                            m8497O15 = new C8083e2(8, interfaceC5122Z10);
                            c5155q.m8525i0(m8497O15);
                        }
                        c5155q.m8539t();
                        AbstractC4288P1.m7427a(str9, (InterfaceC5042c) m8497O15, m10214e2, false, null, AbstractC8210r.f35159a, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q, 1573248, 12582912, 8257464);
                        m10214e3 = AbstractC6079e.m10214e(c7735n3, 1.0f);
                        C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), c7729h2, c5155q, 6);
                        int m8555J5 = AbstractC5157r.m8555J(c5155q);
                        InterfaceC5142j0 m8483A5 = c5155q.m8483A();
                        InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, m10214e3);
                        InterfaceC5040a m3068a5 = C1390k.m3068a();
                        if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                            AbstractC5157r.m8558M();
                            throw null;
                        }
                        c5155q.m8513c0();
                        if (c5155q.m8486D()) {
                            c5155q.m8532m(m3068a5);
                        } else {
                            c5155q.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m589b3);
                        AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A5);
                        C1386i m3069b5 = C1390k.m3069b();
                        if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J5))) {
                            AbstractC10303E.m16437A(m8555J5, c5155q, m8555J5, m3069b5);
                        }
                        AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c5);
                        String str10 = (String) interfaceC5122Z11.getValue();
                        mo536a = c0269z0.mo536a(c7735n3, 0.25f, true);
                        c5155q.m8506Y(5004770);
                        Object m8497O16 = c5155q.m8497O();
                        if (m8497O16 == obj2) {
                            m8497O16 = new C8083e2(1, interfaceC5122Z11);
                            c5155q.m8525i0(m8497O16);
                        }
                        c5155q.m8539t();
                        AbstractC4288P1.m7427a(str10, (InterfaceC5042c) m8497O16, mo536a, false, null, AbstractC8210r.f35160b, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q, 1572912, 12582912, 8257464);
                        String str11 = (String) interfaceC5122Z12.getValue();
                        mo536a2 = c0269z0.mo536a(c7735n3, 0.25f, true);
                        c5155q.m8506Y(5004770);
                        boolean m8520g7 = c5155q.m8520g(interfaceC5122Z12);
                        Object m8497O17 = c5155q.m8497O();
                        if (m8520g7 || m8497O17 == obj2) {
                            m8497O17 = new C8083e2(2, interfaceC5122Z12);
                            c5155q.m8525i0(m8497O17);
                        }
                        c5155q.m8539t();
                        AbstractC4288P1.m7427a(str11, (InterfaceC5042c) m8497O17, mo536a2, false, null, AbstractC8210r.f35161c, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q, 1572864, 12582912, 8257464);
                        String str12 = (String) interfaceC5122Z30.getValue();
                        mo536a3 = c0269z0.mo536a(c7735n3, 0.5f, true);
                        c5155q.m8506Y(5004770);
                        interfaceC5122Z13 = interfaceC5122Z30;
                        boolean m8520g8 = c5155q.m8520g(interfaceC5122Z13);
                        Object m8497O18 = c5155q.m8497O();
                        if (m8520g8 || m8497O18 == obj2) {
                            m8497O18 = new C8083e2(3, interfaceC5122Z13);
                            c5155q.m8525i0(m8497O18);
                        }
                        c5155q.m8539t();
                        AbstractC4288P1.m7427a(str12, (InterfaceC5042c) m8497O18, mo536a3, false, null, AbstractC8210r.f35162d, null, null, null, AbstractC8210r.f35163e, false, null, null, null, true, 0, 0, null, null, c5155q, 1572864, 12583296, 8253368);
                        c5155q.m8538s();
                        c5155q.m8539t();
                    }
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
                    C4228D m6860b = m6858c2.m6860b(AbstractC4233E.m7386a(c5155q));
                    float f12 = i10;
                    InterfaceC5122Z interfaceC5122Z35 = interfaceC5122Z11;
                    InterfaceC5122Z interfaceC5122Z36 = interfaceC5122Z10;
                    InterfaceC5122Z interfaceC5122Z37 = interfaceC5122Z12;
                    C3679c c3679c5 = c3679c2;
                    int i17 = i9;
                    C10207e c10207e5 = c10207e;
                    InterfaceC5122Z interfaceC5122Z38 = interfaceC5122Z13;
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6075a.m10201l(c7735n3, 0.0f, f12, 0.0f, 0.0f, 13), m6858c2, AbstractC1523g.m3266b(f9), 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g9 = c5155q.m8520g(interfaceC5122Z36) | c5155q.m8520g(interfaceC5122Z38) | c5155q.m8524i(c10207e5) | c5155q.m8520g(interfaceC5122Z37) | c5155q.m8524i(c2254s92) | c5155q.m8520g(c3679c5);
                    Object m8497O19 = c5155q.m8497O();
                    if (m8520g9 || m8497O19 == obj2) {
                        C2254S9 c2254s96 = c2254s92;
                        interfaceC5122Z14 = interfaceC5122Z37;
                        C10257p c10257p5 = c10257p;
                        InterfaceC5122Z interfaceC5122Z39 = interfaceC5122Z2;
                        interfaceC5122Z15 = interfaceC5122Z9;
                        m8497O19 = new C8263w2(c10207e5, interfaceC5122Z36, interfaceC5122Z38, c3679c5, interfaceC5122Z39, interfaceC5122Z14, interfaceC5122Z6, c2254s96, interfaceC5122Z35, interfaceC5122Z8, interfaceC5122Z15, c10257p5);
                        c10207e2 = c10207e5;
                        interfaceC5122Z16 = interfaceC5122Z39;
                        c2254s93 = c2254s96;
                        c10257p2 = c10257p5;
                        interfaceC5122Z17 = interfaceC5122Z36;
                        c5155q.m8525i0(m8497O19);
                    } else {
                        c2254s93 = c2254s92;
                        c10207e2 = c10207e5;
                        interfaceC5122Z17 = interfaceC5122Z36;
                        interfaceC5122Z14 = interfaceC5122Z37;
                        c10257p2 = c10257p;
                        interfaceC5122Z16 = interfaceC5122Z2;
                        interfaceC5122Z15 = interfaceC5122Z9;
                    }
                    c5155q.m8539t();
                    int i18 = i17;
                    Object obj4 = obj2;
                    Context context2 = applicationContext;
                    int i19 = 2048;
                    AbstractC4362g2.m7466a((InterfaceC5040a) m8497O19, m6856a, false, null, m6860b, null, null, null, AbstractC6929b.m12224b(-1262565645, new C7206H0(1, interfaceC5122Z16), c5155q), c5155q, 805306368, 492);
                    C5155q c5155q2 = c5155q;
                    c5155q2.m8506Y(1122848452);
                    if (((List) interfaceC5122Z8.getValue()).isEmpty() && ((String) interfaceC5122Z16.getValue()) == null && ((String) interfaceC5122Z6.getValue()) == null) {
                        if (((Boolean) interfaceC5122Z15.getValue()).booleanValue()) {
                            String str13 = (String) interfaceC5122Z17.getValue();
                            String str14 = (String) interfaceC5122Z14.getValue();
                            if (AbstractC7049p.m12354c1(str14)) {
                                str14 = null;
                            }
                            String concat = str14 != null ? " episode ".concat(str14) : null;
                            if (concat == null) {
                                concat = "";
                            }
                            m8444o = AbstractC5147m.m8444o("No subtitles found for ", str13, concat, ". You can adjust the title, season, episode, or languages and search again.");
                        } else {
                            String str15 = (String) interfaceC5122Z14.getValue();
                            if (AbstractC7049p.m12354c1(str15)) {
                                str15 = null;
                            }
                            String concat2 = str15 != null ? " episode ".concat(str15) : null;
                            if (concat2 == null) {
                                concat2 = "";
                            }
                            m8444o = AbstractC5147m.m8444o("This opens with an automatic search for ", str, concat2, ".");
                        }
                        c7735n = c7735n3;
                        AbstractC4237E3.m7395b(m8444o, AbstractC6075a.m10201l(c7735n3, 0.0f, 14, 0.0f, 0.0f, 13), C10548x.m17061c(0.62f, AbstractC10513V.m16911u()), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(abstractC5148m0)).m7414b(), c5155q, 432, 0, 65528);
                        c5155q2 = c5155q;
                    } else {
                        c7735n = c7735n3;
                    }
                    c5155q2.m8539t();
                    c5155q2.m8506Y(1122876230);
                    int i20 = 0;
                    for (Object obj5 : AbstractC1147p.m2326l1((List) interfaceC5122Z8.getValue(), 20)) {
                        int i21 = i20 + 1;
                        if (i20 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C2240R9 c2240r92 = (C2240R9) obj5;
                        c5155q2.m8506Y(-1224400529);
                        boolean m8524i2 = c5155q2.m8524i(c10207e2) | c5155q2.m8524i(context2) | c5155q2.m8524i(c2254s93) | c5155q2.m8520g(c2240r92) | ((i18 & 7168) == i19);
                        Object m8497O20 = c5155q2.m8497O();
                        if (m8524i2 || m8497O20 == obj4) {
                            InterfaceC5122Z interfaceC5122Z40 = interfaceC5122Z16;
                            i11 = i18;
                            obj = obj4;
                            c2240r9 = c2240r92;
                            i12 = 0;
                            Object c5979d0 = new C5979d0(c10207e2, interfaceC5122Z40, interfaceC5042c, interfaceC5122Z6, context2, c2254s93, c2240r9);
                            c10207e3 = c10207e2;
                            interfaceC5122Z18 = interfaceC5122Z40;
                            context = context2;
                            c5155q2.m8525i0(c5979d0);
                            m8497O20 = c5979d0;
                        } else {
                            c10207e3 = c10207e2;
                            interfaceC5122Z18 = interfaceC5122Z16;
                            i11 = i18;
                            context = context2;
                            obj = obj4;
                            c2240r9 = c2240r92;
                            i12 = 0;
                        }
                        InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O20;
                        c5155q2.m8539t();
                        C7735n c7735n4 = c7735n;
                        m11508m(c2240r9, interfaceC5040a3, i20 == 0 ? AbstractC6093a.m10257b(c7735n4, c10257p2) : c7735n4, c5155q2, i12);
                        c7735n = c7735n4;
                        i20 = i21;
                        context2 = context;
                        i18 = i11;
                        c10207e2 = c10207e3;
                        interfaceC5122Z16 = interfaceC5122Z18;
                        obj4 = obj;
                        i19 = 2048;
                    }
                    C7735n c7735n5 = c7735n;
                    c5155q2.m8539t();
                    String str16 = (String) interfaceC5122Z16.getValue();
                    c5155q2.m8506Y(1122922211);
                    if (str16 == null) {
                        c7735n2 = c7735n5;
                    } else {
                        c7735n2 = c7735n5;
                        InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, f8, 0.0f, 0.0f, 13);
                        C0265x0 m589b4 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f12), c7729h, c5155q2, 54);
                        int m8555J6 = AbstractC5157r.m8555J(c5155q2);
                        InterfaceC5142j0 m8483A6 = c5155q2.m8483A();
                        InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, m10201l);
                        InterfaceC1392l.f4899d.getClass();
                        InterfaceC5040a m3068a6 = C1390k.m3068a();
                        if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
                            AbstractC5157r.m8558M();
                            throw null;
                        }
                        c5155q2.m8513c0();
                        if (c5155q2.m8486D()) {
                            c5155q2.m8532m(m3068a6);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q2, m589b4);
                        AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q2, m8483A6);
                        C1386i m3069b6 = C1390k.m3069b();
                        if (c5155q2.m8486D() || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(m8555J6))) {
                            AbstractC10303E.m16437A(m8555J6, c5155q2, m8555J6, m3069b6);
                        }
                        AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q2, m13360c6);
                        AbstractC4352e2.m7457b(0.0f, 0, 0, 31, 0L, 0L, c5155q, null);
                        int i22 = C10548x.f44722j;
                        AbstractC4237E3.m7395b(str16, null, AbstractC10513V.m16911u(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 384, 0, 131066);
                        c5155q2 = c5155q;
                        c5155q2.m8538s();
                    }
                    c5155q2.m8539t();
                    String str17 = (String) interfaceC5122Z6.getValue();
                    c5155q2.m8506Y(1122935266);
                    if (str17 != null) {
                        AbstractC4237E3.m7395b(str17, AbstractC6075a.m10201l(c7735n2, 0.0f, 12, 0.0f, 0.0f, 13), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16790w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).m7413a(), c5155q, 48, 0, 65528);
                    }
                    c5155q.m8539t();
                    c5155q.m8539t();
                } else {
                    AbstractC4237E3.m7395b("Sign in once under Settings → Playback → OpenSubtitles. Your saved account will renew the API session automatically.", null, C10548x.m17061c(0.82f, AbstractC10513V.m16911u()), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m02)).m7413a(), c5155q, 390, 0, 65530);
                    c5155q.m8539t();
                    c5155q.m8539t();
                }
            }
            c5155q.m8538s();
            c5155q.m8538s();
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.m8481f(new C3519j(str, str2, interfaceC5040a, interfaceC5042c, i8));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05cd  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11506k(C9181U7 c9181u7, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        Object obj;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        boolean m8520g;
        Object m8497O;
        String str;
        Object obj2;
        boolean z8;
        C5155q c5155q2;
        InterfaceC5122Z interfaceC5122Z8;
        C9181U7 c9181u72;
        InterfaceC5122Z interfaceC5122Z9;
        c5155q.m8509a0(-1578053468);
        int i9 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9402s0 c9402s0 = (C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c);
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Object m8497O2 = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8497O2 == obj3) {
                m8497O2 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O2).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8497O3 == obj3) {
                m8497O3 = AbstractC5157r.m8564S(C1157z.f3959m, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) m8497O3;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj3) {
                m507h = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m507h);
            }
            C5130d0 c5130d0 = (C5130d0) m507h;
            c5155q.m8536q(false);
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj3) {
                m8497O4 = new C9405s3(28);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O4, c5155q, 3072, 6);
            Object[] objArr2 = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == obj3) {
                m8497O5 = new C9405s3(29);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O5, c5155q, 3072, 6);
            Object[] objArr3 = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == obj3) {
                m8497O6 = new C9649G6(0);
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr3, null, (InterfaceC5040a) m8497O6, c5155q, 3072, 6);
            c5155q.m8506Y(1849434622);
            Object m8497O7 = c5155q.m8497O();
            if (m8497O7 == obj3) {
                m8497O7 = AbstractC5157r.m8564S("", c5112u);
                c5155q.m8525i0(m8497O7);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m8497O7;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj3) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == obj3) {
                m507h3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h3);
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m507h3;
            Object m507h4 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h4 == obj3) {
                m507h4 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h4);
            }
            InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m507h4;
            c5155q.m8536q(false);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d0, c5155q, 5004770);
            Object m8497O8 = c5155q.m8497O();
            if (m8497O8 == obj3) {
                m8497O8 = new C9658H6(interfaceC5122Z10, null);
                c5155q.m8525i0(m8497O8);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O8, c5155q, m7229o);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 10, 1);
            float f8 = 8;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f8), C7723b.f31611y, c5155q, 6);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            Object obj4 = obj3;
            C10207e c10207e2 = c10207e;
            InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z17;
            AbstractC4237E3.m7395b("Media servers", null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41705d, c5155q, 6, 1572864, 65530);
            C5155q c5155q3 = c5155q;
            c5155q3.m8506Y(817885550);
            for (C9167T2 c9167t2 : (List) interfaceC5122Z10.getValue()) {
                String str2 = c9167t2.f38557d;
                c5155q3.m8506Y(-1746271574);
                boolean m8520g2 = c5155q3.m8520g(c9402s0) | ((i9 & 14) == 4) | c5155q3.m8520g(c9167t2);
                Object m8497O9 = c5155q3.m8497O();
                Object obj5 = obj4;
                if (m8520g2 || m8497O9 == obj5) {
                    c9181u72 = c9181u7;
                    m8497O9 = new C7854G(c9402s0, c9181u72, c9167t2, 14);
                    c5155q3.m8525i0(m8497O9);
                } else {
                    c9181u72 = c9181u7;
                }
                c5155q3.m8536q(false);
                AbstractC9778V1.m15952n(str2, null, (InterfaceC5040a) m8497O9, null, false, c9402s0.m15638h(c9181u72.f38639a), c5155q, 24624, 8);
                c5155q.m8506Y(-1633490746);
                boolean m8520g3 = c5155q.m8520g(c9167t2);
                Object m8497O10 = c5155q.m8497O();
                if (m8520g3 || m8497O10 == obj5) {
                    interfaceC5122Z9 = interfaceC5122Z18;
                    m8497O10 = new C9804Y0(c9167t2, 12, interfaceC5122Z9);
                    c5155q.m8525i0(m8497O10);
                } else {
                    interfaceC5122Z9 = interfaceC5122Z18;
                }
                c5155q.m8536q(false);
                interfaceC5122Z18 = interfaceC5122Z9;
                AbstractC4362g2.m7470e((InterfaceC5040a) m8497O10, null, false, null, null, null, AbstractC6929b.m12224b(1400240158, new C3933p0(19, c9167t2), c5155q), c5155q, 805306368, 510);
                c5155q3 = c5155q;
                obj4 = obj5;
            }
            Object obj6 = obj4;
            c5155q3.m8536q(false);
            if (((Boolean) interfaceC5122Z11.getValue()).booleanValue()) {
                c5155q3.m8506Y(-414827142);
                C0230g m577h = AbstractC0240l.m577h(6);
                c5155q3.m8506Y(-1633490746);
                boolean m8520g4 = c5155q3.m8520g(interfaceC5122Z12);
                Object m8497O11 = c5155q3.m8497O();
                if (m8520g4 || m8497O11 == obj6) {
                    interfaceC5122Z = interfaceC5122Z15;
                    m8497O11 = new C3874d1(interfaceC5122Z12, interfaceC5122Z, 24);
                    c5155q3.m8525i0(m8497O11);
                } else {
                    interfaceC5122Z = interfaceC5122Z15;
                }
                c5155q3.m8536q(false);
                InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z;
                interfaceC5122Z2 = interfaceC5122Z18;
                AbstractC12295c.m19527d(null, null, null, false, m577h, null, null, false, (InterfaceC5042c) m8497O11, c5155q, 24576, 239);
                String str3 = (String) interfaceC5122Z13.getValue();
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                boolean z9 = !((Boolean) interfaceC5122Z19.getValue()).booleanValue();
                c5155q.m8506Y(5004770);
                boolean m8520g5 = c5155q.m8520g(interfaceC5122Z13);
                Object m8497O12 = c5155q.m8497O();
                if (m8520g5 || m8497O12 == obj6) {
                    m8497O12 = new C9990s2(14, interfaceC5122Z13);
                    c5155q.m8525i0(m8497O12);
                }
                c5155q.m8536q(false);
                AbstractC4288P1.m7427a(str3, (InterfaceC5042c) m8497O12, m10214e, z9, null, AbstractC9873f2.f42047a, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q, 1573248, 12582912, 8257456);
                String str4 = (String) interfaceC5122Z14.getValue();
                InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n, 1.0f);
                boolean z10 = !((Boolean) interfaceC5122Z19.getValue()).booleanValue();
                C5208v c5208v = new C5208v();
                c5155q.m8506Y(5004770);
                Object m8497O13 = c5155q.m8497O();
                if (m8497O13 == obj6) {
                    interfaceC5122Z3 = interfaceC5122Z14;
                    m8497O13 = new C9990s2(15, interfaceC5122Z3);
                    c5155q.m8525i0(m8497O13);
                } else {
                    interfaceC5122Z3 = interfaceC5122Z14;
                }
                c5155q.m8536q(false);
                InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z3;
                AbstractC4288P1.m7427a(str4, (InterfaceC5042c) m8497O13, m10214e2, z10, null, AbstractC9873f2.f42048b, null, null, null, null, false, c5208v, null, null, true, 0, 0, null, null, c5155q, 1573296, 12582912, 8241072);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31608v, c5155q, 6);
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                String str5 = ((Boolean) interfaceC5122Z19.getValue()).booleanValue() ? "Connecting…" : "Connect";
                c5155q.m8506Y(-1224400529);
                boolean m8524i = c5155q.m8524i(c10207e2) | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(interfaceC5122Z11);
                Object m8497O14 = c5155q.m8497O();
                if (m8524i) {
                    obj = obj6;
                } else {
                    obj = obj6;
                    if (m8497O14 != obj) {
                        interfaceC5122Z7 = interfaceC5122Z11;
                        interfaceC5122Z5 = interfaceC5122Z13;
                        c10207e2 = c10207e2;
                        interfaceC5122Z6 = interfaceC5122Z20;
                        interfaceC5122Z4 = interfaceC5122Z16;
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O14;
                        c5155q.m8536q(false);
                        AbstractC9778V1.m15952n(str5, null, interfaceC5040a, null, false, (!((Boolean) interfaceC5122Z19.getValue()).booleanValue() || AbstractC7049p.m12354c1((String) interfaceC5122Z5.getValue()) || AbstractC7049p.m12354c1((String) interfaceC5122Z6.getValue())) ? false : true, c5155q, 48, 24);
                        c5155q.m8506Y(-1746271574);
                        m8520g = c5155q.m8520g(interfaceC5122Z7);
                        m8497O = c5155q.m8497O();
                        if (!m8520g || m8497O == obj) {
                            m8497O = new C5276J1(interfaceC5122Z7, interfaceC5122Z6, interfaceC5122Z4, 3);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC9778V1.m15952n("Cancel", null, (InterfaceC5040a) m8497O, null, false, !((Boolean) interfaceC5122Z19.getValue()).booleanValue(), c5155q, 24630, 8);
                        c5155q.m8536q(true);
                        str = (String) interfaceC5122Z4.getValue();
                        if (str != null) {
                            obj2 = obj;
                            c5155q2 = c5155q;
                            z8 = false;
                        } else {
                            obj2 = obj;
                            z8 = false;
                            AbstractC4237E3.m7395b(str, null, c9180u6.f38622c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                            c5155q2 = c5155q;
                        }
                        c5155q2.m8536q(z8);
                    }
                }
                C3826S0 c3826s0 = new C3826S0(c10207e2, interfaceC5122Z19, interfaceC5122Z16, interfaceC5122Z12, interfaceC5122Z13, interfaceC5122Z20, interfaceC5122Z11, c5130d0);
                c10207e2 = c10207e2;
                interfaceC5122Z4 = interfaceC5122Z16;
                interfaceC5122Z5 = interfaceC5122Z13;
                interfaceC5122Z6 = interfaceC5122Z20;
                interfaceC5122Z7 = interfaceC5122Z11;
                c5155q.m8525i0(c3826s0);
                m8497O14 = c3826s0;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O14;
                c5155q.m8536q(false);
                AbstractC9778V1.m15952n(str5, null, interfaceC5040a2, null, false, (!((Boolean) interfaceC5122Z19.getValue()).booleanValue() || AbstractC7049p.m12354c1((String) interfaceC5122Z5.getValue()) || AbstractC7049p.m12354c1((String) interfaceC5122Z6.getValue())) ? false : true, c5155q, 48, 24);
                c5155q.m8506Y(-1746271574);
                m8520g = c5155q.m8520g(interfaceC5122Z7);
                m8497O = c5155q.m8497O();
                if (!m8520g) {
                }
                m8497O = new C5276J1(interfaceC5122Z7, interfaceC5122Z6, interfaceC5122Z4, 3);
                c5155q.m8525i0(m8497O);
                c5155q.m8536q(false);
                AbstractC9778V1.m15952n("Cancel", null, (InterfaceC5040a) m8497O, null, false, !((Boolean) interfaceC5122Z19.getValue()).booleanValue(), c5155q, 24630, 8);
                c5155q.m8536q(true);
                str = (String) interfaceC5122Z4.getValue();
                if (str != null) {
                }
                c5155q2.m8536q(z8);
            } else {
                c5155q3.m8506Y(817897806);
                c5155q3.m8506Y(-1633490746);
                boolean m8520g6 = c5155q3.m8520g(interfaceC5122Z11);
                Object m8497O15 = c5155q3.m8497O();
                if (m8520g6 || m8497O15 == obj6) {
                    m8497O15 = new C6022z(interfaceC5122Z11, interfaceC5122Z16, 20);
                    c5155q3.m8525i0(m8497O15);
                }
                c5155q3.m8536q(false);
                AbstractC9778V1.m15952n("Connect server", null, (InterfaceC5040a) m8497O15, null, false, false, c5155q, 24630, 40);
                c5155q.m8536q(false);
                c5155q2 = c5155q;
                obj2 = obj6;
                interfaceC5122Z2 = interfaceC5122Z18;
                z8 = false;
            }
            c5155q2.m8536q(true);
            C9167T2 c9167t22 = (C9167T2) interfaceC5122Z2.getValue();
            if (c9167t22 != null) {
                c5155q2.m8506Y(5004770);
                Object m8497O16 = c5155q2.m8497O();
                if (m8497O16 == obj2) {
                    interfaceC5122Z8 = interfaceC5122Z2;
                    m8497O16 = new C9718O3(26, interfaceC5122Z8);
                    c5155q2.m8525i0(m8497O16);
                } else {
                    interfaceC5122Z8 = interfaceC5122Z2;
                }
                c5155q2.m8536q(z8);
                InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z8;
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O16, AbstractC6929b.m12224b(384595157, new C3850Y0(c10207e2, c9167t22, interfaceC5122Z21, c5130d0, 20), c5155q2), null, AbstractC6929b.m12224b(990369939, new C3021Q(22, interfaceC5122Z21), c5155q2), AbstractC6929b.m12224b(1596144721, new C3964v1(18, c9167t22), c5155q2), null, null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 199734, 16340);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 12);
        }
    }

    /* renamed from: l */
    public static final void m11507l(C9181U7 c9181u7, C9047F7 c9047f7, C5155q c5155q, int i8) {
        char c6;
        Object c9685k6;
        Object[] objArr;
        C5155q c5155q2;
        C5130d0 c5130d0;
        int i9;
        C9180U6 c9180u6;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        C9181U7 c9181u72;
        C9047F7 c9047f72;
        AbstractC5444k.m9028h(c9047f7, "route");
        c5155q.m8509a0(2110498142);
        int i10 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2) | (c5155q.m8520g(c9047f7) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            c9047f72 = c9047f7;
        } else {
            C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Object[] objArr2 = {c9047f7};
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                c6 = 2;
                m8497O = new C9405s3(27);
                c5155q.m8525i0(m8497O);
            } else {
                c6 = 2;
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O, c5155q, 3072, 6);
            Object obj2 = (String) interfaceC5122Z4.getValue();
            c5155q.m8506Y(-1633490746);
            int i11 = i10 & 112;
            boolean m8520g = c5155q.m8520g(obj2) | (i11 == 32);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8520g || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(C1157z.f3959m, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            Object obj3 = (String) interfaceC5122Z4.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = (i11 == 32) | c5155q.m8520g(obj3);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8564S(0, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            Object obj4 = (String) interfaceC5122Z4.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = (i11 == 32) | c5155q.m8520g(obj4);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g3 || m8497O4 == obj) {
                m8497O4 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O4);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O4;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m507h);
            }
            C5130d0 c5130d03 = (C5130d0) m507h;
            c5155q.m8536q(false);
            Object obj5 = (String) interfaceC5122Z4.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g4 = c5155q.m8520g(obj5) | (i11 == 32);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g4 || m8497O5 == obj) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            Object obj6 = (String) interfaceC5122Z4.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g5 = c5155q.m8520g(obj6) | (i11 == 32);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g5 || m8497O6 == obj) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            String str = (String) interfaceC5122Z4.getValue();
            Integer valueOf = Integer.valueOf(c5130d02.m8389f());
            Integer valueOf2 = Integer.valueOf(c5130d03.m8389f());
            Object[] objArr3 = new Object[4];
            objArr3[0] = c9047f7;
            objArr3[1] = str;
            objArr3[c6] = valueOf;
            objArr3[3] = valueOf2;
            c5155q.m8506Y(-1224400529);
            int i12 = i10 & 14;
            boolean m8520g6 = c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z7) | c5155q.m8520g(interfaceC5122Z8) | (i11 == 32) | c5155q.m8520g(c5130d02) | (i12 == 4) | c5155q.m8520g(interfaceC5122Z5) | c5155q.m8520g(interfaceC5122Z6);
            Object m8497O7 = c5155q.m8497O();
            if (m8520g6 || m8497O7 == obj) {
                objArr = objArr3;
                c5155q2 = c5155q;
                c5130d0 = c5130d02;
                i9 = i11;
                c9180u6 = c9180u62;
                c9685k6 = new C9685K6(c9047f7, c9181u7, interfaceC5122Z4, interfaceC5122Z7, interfaceC5122Z8, c5130d0, interfaceC5122Z5, interfaceC5122Z6, null);
                interfaceC5122Z7 = interfaceC5122Z7;
                interfaceC5122Z = interfaceC5122Z5;
                interfaceC5122Z2 = interfaceC5122Z6;
                interfaceC5122Z3 = interfaceC5122Z8;
                c5155q2.m8525i0(c9685k6);
            } else {
                objArr = objArr3;
                c9685k6 = m8497O7;
                c5155q2 = c5155q;
                interfaceC5122Z = interfaceC5122Z5;
                interfaceC5122Z3 = interfaceC5122Z8;
                c5130d0 = c5130d02;
                i9 = i11;
                interfaceC5122Z2 = interfaceC5122Z6;
                c9180u6 = c9180u62;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) c9685k6, c5155q2);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q2).f675k);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 24, 7);
            C0230g m577h = AbstractC0240l.m577h(6);
            c5155q2.m8506Y(-1224400529);
            boolean m8520g7 = (i12 == 4) | (i9 == 32) | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(interfaceC5122Z3) | c5155q2.m8520g(interfaceC5122Z7) | c5155q2.m8520g(c9180u6) | c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8520g(c5130d0);
            Object m8497O8 = c5155q2.m8497O();
            if (m8520g7 || m8497O8 == obj) {
                Object c7187b = new C7187B(c9181u7, c9047f7, interfaceC5122Z4, interfaceC5122Z, c9180u6, c5130d0, interfaceC5122Z2, interfaceC5122Z3, c5130d03, interfaceC5122Z7);
                c9181u72 = c9181u7;
                c9047f72 = c9047f7;
                c5155q2.m8525i0(c7187b);
                m8497O8 = c7187b;
            } else {
                c9181u72 = c9181u7;
                c9047f72 = c9047f7;
            }
            c5155q2.m8536q(false);
            AbstractC12295c.m19526c(m493a, null, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O8, c5155q2, 24960, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c9181u72, c9047f72, i8, 24);
        }
    }

    /* renamed from: m */
    public static final void m11508m(C2240R9 c2240r9, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1622957402);
        if (((i8 | (c5155q2.m8520g(c2240r9) ? 4 : 2) | (c5155q2.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q2.m8520g(interfaceC7738q) ? 256 : 128)) & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C1326d m7859A = AbstractC4759u.m7859A();
            if (c2240r9.f8125g) {
                m7859A.add("trusted");
            }
            if (c2240r9.f8124f) {
                m7859A.add("CC");
            }
            if (c2240r9.f8126h) {
                m7859A.add("AI");
            }
            if (c2240r9.f8127i) {
                m7859A.add("machine");
            }
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), " · ", null, null, 0, null, null, 62);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            float f8 = 12;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6075a.m10201l(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), 0.0f, 10, 0.0f, 0.0f, 13), m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q2, 0, 4);
            long j8 = C10548x.f44717e;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(AbstractC6065a.m10176b(m6856a, m6858c.m6859a(C10548x.m17061c(0.07f, j8)), AbstractC1523g.m3266b(f8)), false, null, null, interfaceC5040a, 7), 14);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            long m6864f = m6858c.m6864f(j8);
            C4871t c4871t = C4871t.f19474u;
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16149j;
            String str = c2240r9.f8121c;
            AbstractC4237E3.m7395b(str, null, m6864f, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196608, 0, 65498);
            StringBuilder sb = new StringBuilder();
            String upperCase = c2240r9.f8120b.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            sb.append(upperCase);
            sb.append(" · ");
            sb.append(c2240r9.f8123e);
            sb.append(" downloads");
            if (!AbstractC7049p.m12354c1(m2306R0)) {
                sb.append(" · ".concat(m2306R0));
            }
            AbstractC4237E3.m7395b(sb.toString(), null, m6858c.m6864f(C10548x.m17061c(0.65f, j8)), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 0, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8506Y(1898427569);
            String str2 = c2240r9.f8122d;
            if (!AbstractC7049p.m12354c1(str2) && !str2.equals(str)) {
                AbstractC4237E3.m7395b(str2, null, m6858c.m6864f(C10548x.m17061c(0.48f, j8)), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, c5155q, 0, 0, 65530);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(c2240r9, interfaceC5040a, interfaceC7738q, i8, 25);
        }
    }

    /* renamed from: n */
    public static final void m11509n(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, String str, InterfaceC5042c interfaceC5042c) {
        AbstractC7635F.m13243x(c10207e, null, null, new C9727P3(interfaceC5042c, str, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, null), 3);
    }

    /* renamed from: o */
    public static final boolean m11510o(InterfaceC5122Z interfaceC5122Z, String str) {
        Set set = (Set) interfaceC5122Z.getValue();
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (AbstractC0855q.m1921b((String) it.next()).equals(AbstractC0855q.m1921b(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:3|(13:5|6|(1:(1:(5:10|11|12|13|14)(2:19|20))(4:21|22|23|24))(2:50|(1:52)(29:53|(1:55)|(1:57)(1:110)|(1:59)|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|(1:86)(1:85)))|25|26|27|(1:29)|30|(1:32)(1:41)|33|(2:37|(1:40)(3:39|11|12))|13|14))|111|6|(0)(0)|25|26|27|(0)|30|(0)(0)|33|(3:35|37|(0)(0))|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fd, code lost:
    
        r2 = r13;
        r13 = r1;
        r1 = r14;
        r14 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11511p(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C2254S9 c2254s9, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C10257p c10257p, AbstractC3097c abstractC3097c) {
        C7817C2 c7817c2;
        EnumC2975a enumC2975a;
        int i8;
        C3679c c3679c2;
        InterfaceC5122Z interfaceC5122Z9;
        InterfaceC5122Z interfaceC5122Z10;
        InterfaceC5122Z interfaceC5122Z11;
        InterfaceC5122Z interfaceC5122Z12;
        C10257p c10257p2;
        C12460x c12460x;
        C2409e3 c2409e3;
        InterfaceC5122Z interfaceC5122Z13;
        InterfaceC5122Z interfaceC5122Z14;
        InterfaceC5122Z interfaceC5122Z15;
        InterfaceC5122Z interfaceC5122Z16;
        Object m7903z;
        Throwable m1988a;
        Object obj;
        C10257p c10257p3;
        InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z5;
        if (abstractC3097c instanceof C7817C2) {
            c7817c2 = (C7817C2) abstractC3097c;
            int i9 = c7817c2.f32030y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7817c2.f32030y = i9 - Integer.MIN_VALUE;
                Object obj2 = c7817c2.f32029x;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c7817c2.f32030y;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (((String) interfaceC5122Z17.getValue()) != null) {
                        return c0900b;
                    }
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C2880c2.m5192u0((String) interfaceC5122Z2.getValue());
                    String str = (String) interfaceC5122Z3.getValue();
                    String str2 = (String) interfaceC5122Z4.getValue();
                    if (AbstractC7049p.m12354c1(str2)) {
                        str2 = null;
                    }
                    String concat = str2 != null ? " · episode ".concat(str2) : null;
                    if (concat == null) {
                        concat = "";
                    }
                    interfaceC5122Z17.setValue("Searching " + str + concat + "…");
                    interfaceC5122Z18.setValue(null);
                    try {
                        c12460x = C12460x.f52493a;
                        interfaceC5122Z9 = interfaceC5122Z2;
                        try {
                            c2409e3 = new C2409e3(c2254s9, interfaceC5122Z3, interfaceC5122Z9, interfaceC5122Z6, interfaceC5122Z4, 6);
                            c3679c2 = c3679c;
                        } catch (Throwable th) {
                            th = th;
                            c3679c2 = c3679c;
                            interfaceC5122Z11 = interfaceC5122Z7;
                            interfaceC5122Z12 = interfaceC5122Z8;
                            c10257p2 = c10257p;
                            interfaceC5122Z10 = interfaceC5122Z4;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c3679c2 = c3679c;
                    }
                    try {
                        c7817c2.f32021p = c3679c2;
                        c7817c2.f32022q = interfaceC5122Z17;
                        interfaceC5122Z9 = interfaceC5122Z2;
                        try {
                            c7817c2.f32023r = interfaceC5122Z9;
                            interfaceC5122Z10 = interfaceC5122Z4;
                            try {
                                c7817c2.f32024s = interfaceC5122Z10;
                                c7817c2.f32025t = interfaceC5122Z18;
                                interfaceC5122Z11 = interfaceC5122Z7;
                                try {
                                    c7817c2.f32026u = interfaceC5122Z11;
                                    interfaceC5122Z12 = interfaceC5122Z8;
                                    try {
                                        c7817c2.f32027v = interfaceC5122Z12;
                                        c10257p2 = c10257p;
                                        try {
                                            c7817c2.f32028w = c10257p2;
                                            c7817c2.f32030y = 1;
                                            obj2 = c12460x.m19698e(c2409e3, c7817c2);
                                            if (obj2 == enumC2975a) {
                                                return enumC2975a;
                                            }
                                            interfaceC5122Z13 = interfaceC5122Z17;
                                            interfaceC5122Z14 = interfaceC5122Z11;
                                            interfaceC5122Z15 = interfaceC5122Z9;
                                            interfaceC5122Z16 = interfaceC5122Z18;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            m7903z = AbstractC4759u.m7903z(th);
                                            InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z9;
                                            interfaceC5122Z13 = interfaceC5122Z17;
                                            interfaceC5122Z14 = interfaceC5122Z11;
                                            interfaceC5122Z15 = interfaceC5122Z19;
                                            interfaceC5122Z16 = interfaceC5122Z18;
                                            if (!(m7903z instanceof C0913l)) {
                                            }
                                            m1988a = C0914m.m1988a(m7903z);
                                            if (m1988a == null) {
                                            }
                                            interfaceC5122Z13.setValue(obj);
                                            if (c3679c2.m6847i()) {
                                            }
                                            return c0900b;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        c10257p2 = c10257p;
                                        m7903z = AbstractC4759u.m7903z(th);
                                        InterfaceC5122Z interfaceC5122Z192 = interfaceC5122Z9;
                                        interfaceC5122Z13 = interfaceC5122Z17;
                                        interfaceC5122Z14 = interfaceC5122Z11;
                                        interfaceC5122Z15 = interfaceC5122Z192;
                                        interfaceC5122Z16 = interfaceC5122Z18;
                                        if (!(m7903z instanceof C0913l)) {
                                        }
                                        m1988a = C0914m.m1988a(m7903z);
                                        if (m1988a == null) {
                                        }
                                        interfaceC5122Z13.setValue(obj);
                                        if (c3679c2.m6847i()) {
                                        }
                                        return c0900b;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    interfaceC5122Z12 = interfaceC5122Z8;
                                    c10257p2 = c10257p;
                                    m7903z = AbstractC4759u.m7903z(th);
                                    InterfaceC5122Z interfaceC5122Z1922 = interfaceC5122Z9;
                                    interfaceC5122Z13 = interfaceC5122Z17;
                                    interfaceC5122Z14 = interfaceC5122Z11;
                                    interfaceC5122Z15 = interfaceC5122Z1922;
                                    interfaceC5122Z16 = interfaceC5122Z18;
                                    if (!(m7903z instanceof C0913l)) {
                                    }
                                    m1988a = C0914m.m1988a(m7903z);
                                    if (m1988a == null) {
                                    }
                                    interfaceC5122Z13.setValue(obj);
                                    if (c3679c2.m6847i()) {
                                    }
                                    return c0900b;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                interfaceC5122Z11 = interfaceC5122Z7;
                                interfaceC5122Z12 = interfaceC5122Z8;
                                c10257p2 = c10257p;
                                m7903z = AbstractC4759u.m7903z(th);
                                InterfaceC5122Z interfaceC5122Z19222 = interfaceC5122Z9;
                                interfaceC5122Z13 = interfaceC5122Z17;
                                interfaceC5122Z14 = interfaceC5122Z11;
                                interfaceC5122Z15 = interfaceC5122Z19222;
                                interfaceC5122Z16 = interfaceC5122Z18;
                                if (!(m7903z instanceof C0913l)) {
                                }
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a == null) {
                                }
                                interfaceC5122Z13.setValue(obj);
                                if (c3679c2.m6847i()) {
                                }
                                return c0900b;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            interfaceC5122Z10 = interfaceC5122Z4;
                            interfaceC5122Z11 = interfaceC5122Z7;
                            interfaceC5122Z12 = interfaceC5122Z8;
                            c10257p2 = c10257p;
                            m7903z = AbstractC4759u.m7903z(th);
                            InterfaceC5122Z interfaceC5122Z192222 = interfaceC5122Z9;
                            interfaceC5122Z13 = interfaceC5122Z17;
                            interfaceC5122Z14 = interfaceC5122Z11;
                            interfaceC5122Z15 = interfaceC5122Z192222;
                            interfaceC5122Z16 = interfaceC5122Z18;
                            if (!(m7903z instanceof C0913l)) {
                            }
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a == null) {
                            }
                            interfaceC5122Z13.setValue(obj);
                            if (c3679c2.m6847i()) {
                            }
                            return c0900b;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        interfaceC5122Z9 = interfaceC5122Z2;
                        interfaceC5122Z10 = interfaceC5122Z4;
                        interfaceC5122Z11 = interfaceC5122Z7;
                        interfaceC5122Z12 = interfaceC5122Z8;
                        c10257p2 = c10257p;
                        m7903z = AbstractC4759u.m7903z(th);
                        InterfaceC5122Z interfaceC5122Z1922222 = interfaceC5122Z9;
                        interfaceC5122Z13 = interfaceC5122Z17;
                        interfaceC5122Z14 = interfaceC5122Z11;
                        interfaceC5122Z15 = interfaceC5122Z1922222;
                        interfaceC5122Z16 = interfaceC5122Z18;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        interfaceC5122Z13.setValue(obj);
                        if (c3679c2.m6847i()) {
                        }
                        return c0900b;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c10257p3 = (C10257p) c7817c2.f32021p;
                        AbstractC4759u.m7881Y(obj2);
                        try {
                            c10257p3.m16366b();
                        } catch (Throwable th9) {
                            AbstractC4759u.m7903z(th9);
                        }
                        return c0900b;
                    }
                    C10257p c10257p4 = c7817c2.f32028w;
                    InterfaceC5122Z interfaceC5122Z20 = c7817c2.f32027v;
                    InterfaceC5122Z interfaceC5122Z21 = c7817c2.f32026u;
                    interfaceC5122Z16 = c7817c2.f32025t;
                    interfaceC5122Z10 = c7817c2.f32024s;
                    interfaceC5122Z15 = c7817c2.f32023r;
                    interfaceC5122Z13 = c7817c2.f32022q;
                    C3679c c3679c3 = (C3679c) c7817c2.f32021p;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                        c10257p2 = c10257p4;
                        interfaceC5122Z14 = interfaceC5122Z21;
                        c3679c2 = c3679c3;
                        interfaceC5122Z12 = interfaceC5122Z20;
                    } catch (Throwable th10) {
                        th = th10;
                        c10257p2 = c10257p4;
                        interfaceC5122Z17 = interfaceC5122Z13;
                        interfaceC5122Z9 = interfaceC5122Z15;
                        interfaceC5122Z11 = interfaceC5122Z21;
                        c3679c2 = c3679c3;
                        interfaceC5122Z12 = interfaceC5122Z20;
                        interfaceC5122Z18 = interfaceC5122Z16;
                        m7903z = AbstractC4759u.m7903z(th);
                        InterfaceC5122Z interfaceC5122Z19222222 = interfaceC5122Z9;
                        interfaceC5122Z13 = interfaceC5122Z17;
                        interfaceC5122Z14 = interfaceC5122Z11;
                        interfaceC5122Z15 = interfaceC5122Z19222222;
                        interfaceC5122Z16 = interfaceC5122Z18;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        interfaceC5122Z13.setValue(obj);
                        if (c3679c2.m6847i()) {
                        }
                        return c0900b;
                    }
                }
                m7903z = (List) obj2;
                if (!(m7903z instanceof C0913l)) {
                    interfaceC5122Z14.setValue((List) m7903z);
                    interfaceC5122Z12.setValue(Boolean.TRUE);
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    obj = null;
                    interfaceC5122Z16.setValue(AbstractC3656a.m6793R(m1988a, EnumC3170a.f11407Z, new Object[0], AbstractC1125G.m2226e0(new C0911j("languages", (String) interfaceC5122Z15.getValue()), new C0911j("hasEpisode", Boolean.valueOf(!AbstractC7049p.m12354c1((String) interfaceC5122Z10.getValue()))))).m5556e(null));
                } else {
                    obj = null;
                }
                interfaceC5122Z13.setValue(obj);
                if (c3679c2.m6847i() && !((List) interfaceC5122Z14.getValue()).isEmpty()) {
                    c7817c2.f32021p = c10257p2;
                    c7817c2.f32022q = null;
                    c7817c2.f32023r = null;
                    c7817c2.f32024s = null;
                    c7817c2.f32025t = null;
                    c7817c2.f32026u = null;
                    c7817c2.f32027v = null;
                    c7817c2.f32028w = null;
                    c7817c2.f32030y = 2;
                    if (AbstractC7635F.m13231l(64L, c7817c2) != enumC2975a) {
                        return enumC2975a;
                    }
                    c10257p3 = c10257p2;
                    c10257p3.m16366b();
                }
                return c0900b;
            }
        }
        c7817c2 = new C7817C2(abstractC3097c);
        Object obj22 = c7817c2.f32029x;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c7817c2.f32030y;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        m7903z = (List) obj22;
        if (!(m7903z instanceof C0913l)) {
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        interfaceC5122Z13.setValue(obj);
        if (c3679c2.m6847i()) {
            c7817c2.f32021p = c10257p2;
            c7817c2.f32022q = null;
            c7817c2.f32023r = null;
            c7817c2.f32024s = null;
            c7817c2.f32025t = null;
            c7817c2.f32026u = null;
            c7817c2.f32027v = null;
            c7817c2.f32028w = null;
            c7817c2.f32030y = 2;
            if (AbstractC7635F.m13231l(64L, c7817c2) != enumC2975a) {
            }
        }
        return c0900b2;
    }

    /* renamed from: q */
    public static final String m11512q(String str) {
        if (str.length() <= 64) {
            return str;
        }
        String substring = str.substring(0, 64);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring.concat("...");
    }

    /* renamed from: r */
    public static final boolean m11513r(C3389h0 c3389h0, EnumC9062H4 enumC9062H4) {
        int i8;
        AbstractC5444k.m9028h(c3389h0, "<this>");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        Integer num = c3389h0.f12240i;
        if (num != null) {
            i8 = num.intValue();
        } else {
            C12263z1 c12263z1 = C12263z1.f51811a;
            String lowerCase = c3389h0.f12238g.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            i8 = (C12263z1.m19476d(lowerCase) ? EnumC9062H4.f37942w : EnumC9062H4.f37937r).f37946m;
        }
        return i8 == enumC9062H4.f37946m;
    }

    /* renamed from: s */
    public static boolean m11514s(C10112d[] c10112dArr, C10112d[] c10112dArr2) {
        if (c10112dArr == null || c10112dArr2 == null || c10112dArr.length != c10112dArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 < c10112dArr.length; i8++) {
            C10112d c10112d = c10112dArr[i8];
            char c6 = c10112d.f43295a;
            C10112d c10112d2 = c10112dArr2[i8];
            if (c6 != c10112d2.f43295a || c10112d.f43296b.length != c10112d2.f43296b.length) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: t */
    public static final void m11515t(int i8, String str) {
        if (str.charAt(i8) == '-') {
            return;
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Expected '-' (hyphen) at index ", i8, ", but was '");
        m16470x.append(str.charAt(i8));
        m16470x.append('\'');
        throw new IllegalArgumentException(m16470x.toString().toString());
    }

    /* renamed from: u */
    public static Parcelable m11516u(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcelable parcelable2 = (Parcelable) m11489H(parcelable);
        Parcel obtain = Parcel.obtain();
        try {
            parcelable2.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            return (Parcelable) m11489H((Parcelable) creator.createFromParcel(obtain));
        } finally {
            obtain.recycle();
        }
    }

    /* renamed from: v */
    public static ArrayList m11517v(List list, Parcelable.Creator creator) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            arrayList.add(m11516u((Parcelable) list.get(i8), creator));
        }
        return arrayList;
    }

    /* renamed from: w */
    public static float[] m11518w(float[] fArr, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i8, length);
        float[] fArr2 = new float[i8];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098 A[Catch: NumberFormatException -> 0x00ac, LOOP:3: B:25:0x006a->B:35:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00ac, blocks: (B:22:0x0056, B:25:0x006a, B:27:0x0070, B:31:0x007c, B:35:0x0098, B:39:0x009e, B:44:0x00b3, B:56:0x00b6), top: B:21:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[Catch: NumberFormatException -> 0x00ac, TryCatch #0 {NumberFormatException -> 0x00ac, blocks: (B:22:0x0056, B:25:0x006a, B:27:0x0070, B:31:0x007c, B:35:0x0098, B:39:0x009e, B:44:0x00b3, B:56:0x00b6), top: B:21:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3 A[Catch: NumberFormatException -> 0x00ac, TryCatch #0 {NumberFormatException -> 0x00ac, blocks: (B:22:0x0056, B:25:0x006a, B:27:0x0070, B:31:0x007c, B:35:0x0098, B:39:0x009e, B:44:0x00b3, B:56:0x00b6), top: B:21:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9 A[SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10112d[] m11519x(String str) {
        int i8;
        String trim;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i10 < str.length()) {
            while (i10 < str.length()) {
                char charAt = str.charAt(i10);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i10++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i11, i10).trim();
                    if (!trim.isEmpty()) {
                        if (trim.charAt(i9) == 'z' || trim.charAt(i9) == 'Z') {
                            fArr = new float[i9];
                        } else {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i12 = 1;
                                int i13 = 0;
                                while (i12 < length) {
                                    boolean z8 = false;
                                    boolean z9 = false;
                                    boolean z10 = false;
                                    boolean z11 = false;
                                    for (int i14 = i12; i14 < trim.length(); i14++) {
                                        char charAt2 = trim.charAt(i14);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i14 != i12 && !z8) {
                                                            z8 = false;
                                                            z10 = true;
                                                            z11 = true;
                                                            break;
                                                        }
                                                        z8 = false;
                                                        break;
                                                    case '.':
                                                        if (!z9) {
                                                            z8 = false;
                                                            z9 = true;
                                                            break;
                                                        }
                                                        z8 = false;
                                                        z10 = true;
                                                        z11 = true;
                                                        break;
                                                    default:
                                                        z8 = false;
                                                        break;
                                                }
                                            } else {
                                                z8 = true;
                                            }
                                            if (!z10) {
                                                if (i12 < i14) {
                                                    fArr2[i13] = Float.parseFloat(trim.substring(i12, i14));
                                                    i13++;
                                                }
                                                i12 = !z11 ? i14 : i14 + 1;
                                            }
                                        }
                                        z8 = false;
                                        z10 = true;
                                        if (!z10) {
                                        }
                                    }
                                    if (i12 < i14) {
                                    }
                                    if (!z11) {
                                    }
                                }
                                fArr = m11518w(fArr2, i13);
                                i9 = 0;
                            } catch (NumberFormatException e3) {
                                throw new RuntimeException(AbstractC5147m.m8443n("error in parsing \"", trim, "\""), e3);
                            }
                        }
                        arrayList.add(new C10112d(trim.charAt(i9), fArr));
                    }
                    i11 = i10;
                    i10++;
                    i9 = 0;
                }
                i10++;
            }
            trim = str.substring(i11, i10).trim();
            if (!trim.isEmpty()) {
            }
            i11 = i10;
            i10++;
            i9 = 0;
        }
        if (i10 - i11 != 1 || i11 >= str.length()) {
            i8 = 0;
        } else {
            i8 = 0;
            arrayList.add(new C10112d(str.charAt(i11), new float[0]));
        }
        return (C10112d[]) arrayList.toArray(new C10112d[i8]);
    }

    /* renamed from: y */
    public static void m11520y(String str, String str2, Object obj) {
        Log.d("TransportRuntime.".concat(str), String.format(str2, obj));
    }

    /* renamed from: z */
    public static C10112d[] m11521z(C10112d[] c10112dArr) {
        C10112d[] c10112dArr2 = new C10112d[c10112dArr.length];
        for (int i8 = 0; i8 < c10112dArr.length; i8++) {
            c10112dArr2[i8] = new C10112d(c10112dArr[i8]);
        }
        return c10112dArr2;
    }
}
