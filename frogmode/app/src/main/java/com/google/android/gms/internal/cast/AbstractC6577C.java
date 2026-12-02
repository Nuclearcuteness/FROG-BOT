package com.google.android.gms.internal.cast;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.Display;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.input.nestedscroll.AbstractC6098a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.playback.PlaybackService;
import com.frogmode.skeleton.ListeningService;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0253r0;
import p008B.C0265x0;
import p009B0.AbstractC0276G;
import p016B7.AbstractC0387c;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p019C1.C0431a;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p043F.AbstractC0954J;
import p043F.AbstractC0959O;
import p043F.C0966e;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p050F6.C1134c;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p091K4.C2377c;
import p091K4.C2657w;
import p109M4.C3014J;
import p117N4.C3173d;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3781G2;
import p150R4.C3797K2;
import p150R4.C3922n;
import p150R4.C3933p0;
import p150R4.C3954t1;
import p150R4.C3963v0;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.C4066D1;
import p159S4.C4079I;
import p159S4.C4189t1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p184V4.C4911E;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p193W4.C5284M0;
import p193W4.C5370l1;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p239b5.C6349A0;
import p239b5.C6364O;
import p239b5.C6365P;
import p239b5.C6371W;
import p239b5.C6373Y;
import p239b5.InterfaceC6350B;
import p241b7.C6433e;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6456k;
import p244c1.AbstractC6463r;
import p244c1.C6455j;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p248c5.C6556u;
import p251d.C6786J;
import p251d.C6787K;
import p251d.DialogC6804n;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6946B;
import p264e5.C6958H;
import p264e5.C6971Q;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p273f5.C7243a0;
import p273f5.C7251d;
import p273f5.C7264h0;
import p273f5.C7304u1;
import p277g0.C7368u;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p285h.C7521b;
import p290h4.AbstractC7585p;
import p291h5.AbstractC7598c;
import p291h5.C7596a;
import p291h5.C7600e;
import p291h5.C7602g;
import p291h5.C7603h;
import p291h5.C7604i;
import p291h5.C7605j;
import p291h5.C7608m;
import p291h5.C7610o;
import p291h5.C7613r;
import p291h5.EnumC7597b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7733l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p300i5.AbstractC7985T7;
import p300i5.C7814C;
import p300i5.C7854G;
import p300i5.C8025Y2;
import p300i5.C8126i5;
import p300i5.C8137j6;
import p300i5.C8290z;
import p300i5.EnumC7794A;
import p300i5.EnumC7804B;
import p316k1.AbstractC8970b;
import p320k5.AbstractC9460y4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9301h3;
import p320k5.C9314i6;
import p320k5.C9321j3;
import p320k5.C9388q4;
import p320k5.C9402s0;
import p320k5.C9472z7;
import p320k5.EnumC8999A4;
import p320k5.EnumC9062H4;
import p320k5.EnumC9469z4;
import p322k7.C9497U;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C10002t5;
import p329l5.C10020v5;
import p329l5.C10025w1;
import p329l5.C10034x1;
import p329l5.C10038x5;
import p329l5.C10043y1;
import p329l5.C10047y5;
import p329l5.C10053z2;
import p329l5.C9594A5;
import p329l5.C9718O3;
import p329l5.C9743R2;
import p329l5.C9758T;
import p329l5.C9804Y0;
import p329l5.C9837b5;
import p329l5.C9850c8;
import p329l5.C9857d5;
import p329l5.C9860d8;
import p329l5.C9872f1;
import p329l5.C9879g;
import p329l5.C9952o0;
import p329l5.C9966p5;
import p329l5.C9975q5;
import p329l5.C9981r2;
import p333m0.AbstractC10102f;
import p339m6.C10162B;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p380r4.C10781h;
import p396t3.C11122w;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p442z0.AbstractC12295c;
import p446z4.C12414J;
import p446z4.C12426W;
import p446z4.C12427X;
import p446z4.C12429Z;
import p446z4.InterfaceC12431a0;
import p449z7.C12494o;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: com.google.android.gms.internal.cast.C */
/* loaded from: classes3.dex */
public abstract class AbstractC6577C {
    /* renamed from: A */
    public static int m11688A(int i8, int i9, String str, boolean z8) {
        while (i8 < i9) {
            char charAt = str.charAt(i8);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z8)) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* renamed from: B */
    public static boolean m11689B(String str, String str2) {
        if (!AbstractC5444k.m9023c(str, str2)) {
            if (AbstractC7056w.m12383A0(str, str2, false) && str.charAt((str.length() - str2.length()) - 1) == '.') {
                byte[] bArr = AbstractC0387c.f1313a;
                if (!AbstractC0387c.f1319g.m12325e(str)) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: C */
    public static final C8290z m11690C(int i8, long j8, boolean z8, boolean z9, long j9, Long l8, String str, boolean z10) {
        char c6;
        AbstractC5444k.m9028h(str, "deviceVolumeLabel");
        char c8 = 0;
        long j10 = i8 < 0 ? 0 : i8;
        long j11 = j8 * j10;
        long min = z8 ? j11 : Math.min(j11, j8);
        long j12 = 0;
        if (z9 && j10 > 0) {
            j12 = j11 + j8;
        }
        long j13 = j12;
        if (!z9 || z10) {
            long j14 = min + j13;
            return new C8290z(AbstractC7985T7.m13667u(j9, j14), EnumC7804B.f31972m, j9, j14, null);
        }
        if (l8 == null) {
            return new C8290z(AbstractC7985T7.m13667u(j9, min), EnumC7804B.f31972m, j9, min, null);
        }
        EnumC7794A m13667u = AbstractC7985T7.m13667u(l8.longValue(), j13);
        C8290z c8290z = new C8290z(m13667u, EnumC7804B.f31974o, l8.longValue(), j13, str);
        EnumC7794A m13667u2 = AbstractC7985T7.m13667u(j9, min);
        C8290z c8290z2 = new C8290z(m13667u2, EnumC7804B.f31973n, j9, min, "internal storage");
        int ordinal = m13667u2.ordinal();
        if (ordinal == 0) {
            c6 = 0;
        } else if (ordinal == 1) {
            c6 = 1;
        } else {
            if (ordinal != 2) {
                throw new C0907f();
            }
            c6 = 2;
        }
        int ordinal2 = m13667u.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                c8 = 1;
            } else {
                if (ordinal2 != 2) {
                    throw new C0907f();
                }
                c8 = 2;
            }
        }
        return c6 > c8 ? c8290z2 : c8290z;
    }

    /* renamed from: D */
    public static Object m11691D(Future future) {
        if (future.isDone()) {
            return AbstractC6581D.m11794s(future);
        }
        throw new IllegalStateException(AbstractC6453h.m11105y("Future was expected to be done: %s", future));
    }

    /* renamed from: E */
    public static final int m11692E(FocusableKt$FocusableInNonTouchModeElement$1 focusableKt$FocusableInNonTouchModeElement$1) {
        return System.identityHashCode(focusableKt$FocusableInNonTouchModeElement$1);
    }

    /* renamed from: F */
    public static C10162B m11693F(Object obj) {
        return obj == null ? C10162B.f43500n : new C10162B(obj);
    }

    /* renamed from: G */
    public static boolean m11694G(Context context) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        try {
            boolean z8 = true;
            if (context.getPackageManager().getComponentEnabledSetting(new ComponentName(context.getPackageName(), "com.anilili.CarModeLauncher")) != 1) {
                z8 = false;
            }
            m7903z = Boolean.valueOf(z8);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r2 = r2.getDisplay();
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m11695H(Activity activity) {
        Display display;
        return Build.VERSION.SDK_INT >= 30 && m11694G(activity) && display != null && display.getDisplayId() != 0;
    }

    /* renamed from: I */
    public static int m11696I(int i8) {
        int i9 = i8 % 65536;
        return i9 >= 0 ? i9 : i9 + 65536;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0175, code lost:
    
        if (m11689B(r0, r15) == false) goto L83;
     */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m11697J(C12505z c12505z, C12503x c12503x) {
        C12494o c12494o;
        long j8;
        AbstractC5444k.m9028h(c12505z, "url");
        AbstractC5444k.m9028h(c12503x, "headers");
        List m19773m = c12503x.m19773m("Set-Cookie");
        int size = m19773m.size();
        int i8 = 0;
        ArrayList arrayList = null;
        for (int i9 = 0; i9 < size; i9++) {
            String str = (String) m19773m.get(i9);
            AbstractC5444k.m9028h(str, "setCookie");
            long currentTimeMillis = System.currentTimeMillis();
            char c6 = ';';
            int m938h = AbstractC0387c.m938h(str, ';', i8, i8, 6);
            char c8 = '=';
            int m938h2 = AbstractC0387c.m938h(str, '=', i8, m938h, 2);
            if (m938h2 != m938h) {
                String m930A = AbstractC0387c.m930A(i8, m938h2, str);
                if (m930A.length() != 0 && AbstractC0387c.m944n(m930A) == -1) {
                    String m930A2 = AbstractC0387c.m930A(m938h2 + 1, m938h, str);
                    if (AbstractC0387c.m944n(m930A2) == -1) {
                        int i10 = m938h + 1;
                        int length = str.length();
                        long j9 = -1;
                        long j10 = 253402300799999L;
                        String str2 = null;
                        String str3 = null;
                        boolean z8 = false;
                        boolean z9 = true;
                        boolean z10 = false;
                        boolean z11 = false;
                        while (true) {
                            if (i10 < length) {
                                int m937g = AbstractC0387c.m937g(str, c6, i10, length);
                                int m937g2 = AbstractC0387c.m937g(str, c8, i10, m937g);
                                String m930A3 = AbstractC0387c.m930A(i10, m937g2, str);
                                String m930A4 = m937g2 < m937g ? AbstractC0387c.m930A(m937g2 + 1, m937g, str) : "";
                                if (m930A3.equalsIgnoreCase("expires")) {
                                    try {
                                        j10 = m11698K(m930A4.length(), m930A4);
                                        z10 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                    i10 = m937g + 1;
                                    c6 = ';';
                                    c8 = '=';
                                } else if (m930A3.equalsIgnoreCase("max-age")) {
                                    try {
                                        j9 = Long.parseLong(m930A4);
                                        if (j9 <= 0) {
                                            j9 = Long.MIN_VALUE;
                                        }
                                    } catch (NumberFormatException e3) {
                                        Pattern compile = Pattern.compile("-?\\d+");
                                        AbstractC5444k.m9027g(compile, "compile(...)");
                                        if (!compile.matcher(m930A4).matches()) {
                                            throw e3;
                                        }
                                        j9 = AbstractC7056w.m12391I0(m930A4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                    }
                                    z10 = true;
                                    i10 = m937g + 1;
                                    c6 = ';';
                                    c8 = '=';
                                } else {
                                    if (m930A3.equalsIgnoreCase("domain")) {
                                        if (AbstractC7056w.m12383A0(m930A4, ".", false)) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        String m9580X = AbstractC5779a.m9580X(AbstractC7049p.m12363l1(m930A4, "."));
                                        if (m9580X == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str3 = m9580X;
                                        z9 = false;
                                    } else if (m930A3.equalsIgnoreCase("path")) {
                                        str2 = m930A4;
                                    } else if (m930A3.equalsIgnoreCase("secure")) {
                                        z11 = true;
                                    } else if (m930A3.equalsIgnoreCase("httponly")) {
                                        z8 = true;
                                    }
                                    i10 = m937g + 1;
                                    c6 = ';';
                                    c8 = '=';
                                }
                            } else {
                                if (j9 == Long.MIN_VALUE) {
                                    j8 = Long.MIN_VALUE;
                                } else if (j9 != -1) {
                                    long j11 = currentTimeMillis + (j9 <= 9223372036854775L ? j9 * 1000 : Long.MAX_VALUE);
                                    j8 = (j11 < currentTimeMillis || j11 > 253402300799999L) ? 253402300799999L : j11;
                                } else {
                                    j8 = j10;
                                }
                                String str4 = c12505z.f52735d;
                                if (str3 == null) {
                                    str3 = str4;
                                }
                                if (str4.length() == str3.length() || PublicSuffixDatabase.f44264g.m16605a(str3) != null) {
                                    String str5 = "/";
                                    i8 = 0;
                                    if (str2 == null || !AbstractC7056w.m12391I0(str2, "/", false)) {
                                        String m19787b = c12505z.m19787b();
                                        int m12357f1 = AbstractC7049p.m12357f1(m19787b, '/', 0, 6);
                                        if (m12357f1 != 0) {
                                            str5 = m19787b.substring(0, m12357f1);
                                            AbstractC5444k.m9027g(str5, "this as java.lang.String…ing(startIndex, endIndex)");
                                        }
                                        str2 = str5;
                                    }
                                    c12494o = new C12494o(m930A, m930A2, j8, str3, str2, z11, z8, z10, z9);
                                }
                                i8 = 0;
                            }
                        }
                    }
                }
            }
            c12494o = null;
            if (c12494o != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c12494o);
            }
        }
        if (arrayList == null) {
            return C1157z.f3959m;
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        AbstractC5444k.m9027g(unmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
        return unmodifiableList;
    }

    /* renamed from: K */
    public static long m11698K(int i8, String str) {
        int m11688A = m11688A(0, i8, str, false);
        Matcher matcher = C12494o.f52702m.matcher(str);
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        while (m11688A < i8) {
            int m11688A2 = m11688A(m11688A + 1, i8, str, true);
            matcher.region(m11688A, m11688A2);
            if (i10 == -1 && matcher.usePattern(C12494o.f52702m).matches()) {
                String group = matcher.group(1);
                AbstractC5444k.m9027g(group, "matcher.group(1)");
                i10 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                AbstractC5444k.m9027g(group2, "matcher.group(2)");
                i13 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                AbstractC5444k.m9027g(group3, "matcher.group(3)");
                i14 = Integer.parseInt(group3);
            } else if (i11 == -1 && matcher.usePattern(C12494o.f52701l).matches()) {
                String group4 = matcher.group(1);
                AbstractC5444k.m9027g(group4, "matcher.group(1)");
                i11 = Integer.parseInt(group4);
            } else {
                if (i12 == -1) {
                    Pattern pattern = C12494o.f52700k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        AbstractC5444k.m9027g(group5, "matcher.group(1)");
                        Locale locale = Locale.US;
                        String m516q = AbstractC0203L.m516q(locale, "US", group5, locale, "this as java.lang.String).toLowerCase(locale)");
                        String pattern2 = pattern.pattern();
                        AbstractC5444k.m9027g(pattern2, "MONTH_PATTERN.pattern()");
                        i12 = AbstractC7049p.m12352a1(pattern2, m516q, 0, false, 6) / 4;
                    }
                }
                if (i9 == -1 && matcher.usePattern(C12494o.f52699j).matches()) {
                    String group6 = matcher.group(1);
                    AbstractC5444k.m9027g(group6, "matcher.group(1)");
                    i9 = Integer.parseInt(group6);
                }
            }
            m11688A = m11688A(m11688A2 + 1, i8, str, false);
        }
        if (70 <= i9 && i9 < 100) {
            i9 += 1900;
        }
        if (i9 >= 0 && i9 < 70) {
            i9 += 2000;
        }
        if (i9 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i12 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i11 || i11 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i10 < 0 || i10 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i13 < 0 || i13 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i14 < 0 || i14 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC0387c.f1318f);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i9);
        gregorianCalendar.set(2, i12 - 1);
        gregorianCalendar.set(5, i11);
        gregorianCalendar.set(11, i10);
        gregorianCalendar.set(12, i13);
        gregorianCalendar.set(13, i14);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* renamed from: L */
    public static final void m11699L(String str) {
        AbstractC5444k.m9028h(str, "message");
        throw new IllegalArgumentException(str);
    }

    /* renamed from: M */
    public static final void m11700M(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: N */
    public static final void m11701N(String str) {
        AbstractC5444k.m9028h(str, "message");
        throw new IllegalStateException(str);
    }

    /* renamed from: O */
    public static final void m11702O(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: P */
    public static final Rect m11703P(C6455j c6455j) {
        return new Rect(c6455j.f25994a, c6455j.f25995b, c6455j.f25996c, c6455j.f25997d);
    }

    /* renamed from: Q */
    public static final Rect m11704Q(C10334d c10334d) {
        return new Rect((int) c10334d.f44135a, (int) c10334d.f44136b, (int) c10334d.f44137c, (int) c10334d.f44138d);
    }

    /* renamed from: R */
    public static final RectF m11705R(C10334d c10334d) {
        return new RectF(c10334d.f44135a, c10334d.f44136b, c10334d.f44137c, c10334d.f44138d);
    }

    /* renamed from: S */
    public static final C10334d m11706S(Rect rect) {
        return new C10334d(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: T */
    public static final C10334d m11707T(RectF rectF) {
        return new C10334d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: U */
    public static final InterfaceC7738q m11708U(EnumC7597b enumC7597b) {
        return new C7733l(new C3933p0(13, enumC7597b));
    }

    /* renamed from: V */
    public static void m11709V(int i8, int i9) {
        String m11775C;
        if (i8 < 0 || i8 >= i9) {
            if (i8 < 0) {
                m11775C = AbstractC6581D.m11775C("%s (%s) must not be negative", "index", Integer.valueOf(i8));
            } else {
                if (i9 < 0) {
                    throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "negative size: "));
                }
                m11775C = AbstractC6581D.m11775C("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i8), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(m11775C);
        }
    }

    /* renamed from: W */
    public static void m11710W(int i8, int i9) {
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(m11712Y(i8, i9, "index"));
        }
    }

    /* renamed from: X */
    public static void m11711X(int i8, int i9, int i10) {
        if (i8 < 0 || i9 < i8 || i9 > i10) {
            throw new IndexOutOfBoundsException((i8 < 0 || i8 > i10) ? m11712Y(i8, i10, "start index") : (i9 < 0 || i9 > i10) ? m11712Y(i9, i10, "end index") : AbstractC6581D.m11775C("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i8)));
        }
    }

    /* renamed from: Y */
    public static String m11712Y(int i8, int i9, String str) {
        if (i8 < 0) {
            return AbstractC6581D.m11775C("%s (%s) must not be negative", str, Integer.valueOf(i8));
        }
        if (i9 >= 0) {
            return AbstractC6581D.m11775C("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i8), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "negative size: "));
    }

    /* renamed from: a */
    public static final void m11713a(C9181U7 c9181u7, C9132P2 c9132p2, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        InterfaceC5040a interfaceC5040a2;
        C5155q c5155q2;
        boolean z8 = false;
        c5155q.m8509a0(-179397438);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(c9132p2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 256 : 128;
        } else {
            interfaceC5040a2 = interfaceC5040a;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q.m8506Y(5004770);
            boolean m8516e = c5155q.m8516e(c9132p2.f38350a);
            Object m8497O2 = c5155q.m8497O();
            if (m8516e || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S("", C5112U.f20651r);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            C7521b c7521b = new C7521b(z8);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = ((i9 & 896) == 256) | ((i9 & 14) == 4) | ((i9 & 112) == 32) | c5155q.m8524i(c10207e) | c5155q.m8524i(context) | c5155q.m8520g(interfaceC5122Z);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                Object c5284m0 = new C5284M0(c10207e, context, c9132p2, c9181u7, interfaceC5040a2, interfaceC5122Z);
                c5155q.m8525i0(c5284m0);
                m8497O3 = c5284m0;
            }
            c5155q.m8536q(false);
            C6922j m6382Y = AbstractC3488b.m6382Y(c7521b, (InterfaceC5042c) m8497O3, c5155q, 0);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(C7735n.f31624m, 18, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(6), C7723b.f31611y, c5155q, 6);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a3 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a3);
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
            C11428g c11428g = AbstractC7972S3.f33314b;
            if (c11428g == null) {
                C11427f c11427f = new C11427f("Filled.AudioFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i11 = AbstractC11418H.f48460a;
                C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                C5144k0 c5144k0 = new C5144k0(3);
                c5144k0.m8413q(14.0f, 2.0f);
                c5144k0.m8409m(6.0f);
                c5144k0.m8406j(4.9f, 2.0f, 4.01f, 2.9f, 4.01f, 4.0f);
                c5144k0.m8411o(4.0f, 20.0f);
                c5144k0.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
                c5144k0.m8409m(18.0f);
                c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c5144k0.m8420x(8.0f);
                c5144k0.m8411o(14.0f, 2.0f);
                c5144k0.m8405i();
                AbstractC0203L.m522w(c5144k0, 16.0f, 13.0f, -3.0f, 3.75f);
                c5144k0.m8407k(0.0f, 1.24f, -1.01f, 2.25f, -2.25f, 2.25f);
                c5144k0.m8414r(8.5f, 17.99f, 8.5f, 16.75f);
                c5144k0.m8407k(0.0f, -1.24f, 1.01f, -2.25f, 2.25f, -2.25f);
                c5144k0.m8407k(0.46f, 0.0f, 0.89f, 0.14f, 1.25f, 0.38f);
                c5144k0.m8420x(11.0f);
                c5144k0.m8410n(4.0f);
                c5144k0.m8420x(13.0f);
                c5144k0.m8405i();
                c5144k0.m8413q(13.0f, 9.0f);
                c5144k0.m8420x(3.5f);
                c5144k0.m8411o(18.5f, 9.0f);
                c5144k0.m8409m(13.0f);
                c5144k0.m8405i();
                C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                c11428g = c11427f.m18651b();
                AbstractC7972S3.f33314b = c11428g;
            }
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = c5155q.m8524i(m6382Y) | c5155q.m8520g(interfaceC5122Z);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i2 || m8497O4 == obj) {
                m8497O4 = new C6373Y(m6382Y, interfaceC5122Z, 3);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            AbstractC9778V1.m15952n("Use my audio file", c11428g, (InterfaceC5040a) m8497O4, null, false, false, c5155q2, 24582, 40);
            c5155q2.m8506Y(-1403043219);
            if (((String) interfaceC5122Z.getValue()).length() > 0) {
                AbstractC4237E3.m7395b((String) interfaceC5122Z.getValue(), null, ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(c9181u7, c9132p2, interfaceC5040a, i8, 17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0244 A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11714b(final C9181U7 c9181u7, final int i8, Integer num, C5155q c5155q, final int i9, final int i10) {
        Integer num2;
        int i11;
        Integer num3;
        String str;
        Object obj;
        C9203X2 c9203x2;
        C9132P2 c9132p2;
        int i12;
        boolean z8;
        Object m8497O;
        final Integer num4;
        InterfaceC5122Z interfaceC5122Z;
        boolean z9;
        Object m8497O2;
        boolean z10;
        Object m8497O3;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z11;
        Object m8497O4;
        InterfaceC5122Z interfaceC5122Z3;
        boolean z12;
        Object m8497O5;
        InterfaceC5122Z interfaceC5122Z4;
        List list;
        Integer m7229o;
        int i13;
        boolean m8520g;
        Object m8497O6;
        List list2;
        int i14;
        int i15;
        Integer num5;
        boolean z13;
        int i16;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        C9132P2 c9132p22;
        int i17;
        C1386i c1386i;
        C1386i c1386i2;
        int i18;
        C5155q c5155q2;
        C1386i c1386i3;
        C1388j c1388j;
        InterfaceC5122Z interfaceC5122Z8;
        C9203X2 c9203x22;
        int i19;
        C7735n c7735n;
        String str2;
        InterfaceC5122Z interfaceC5122Z9;
        boolean z14;
        float f8;
        int i20;
        C9181U7 c9181u72;
        int i21;
        int i22;
        C5112U c5112u;
        C7735n c7735n2;
        float f9;
        C9132P2 c9132p23;
        C5130d0 c5130d0;
        int i23;
        List list3;
        final Integer num6;
        boolean m8520g2;
        Object m8497O7;
        String str3;
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(-1527613011);
        int i24 = i9 | (c5155q.m8520g(c9181u7) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16);
        int i25 = i10 & 4;
        if (i25 != 0) {
            i11 = i24 | 384;
            num2 = num;
        } else {
            num2 = num;
            i11 = i24 | (c5155q.m8520g(num2) ? 256 : 128);
        }
        if ((i11 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i21 = i8;
            num6 = num2;
            c5155q2 = c5155q;
        } else {
            final Integer num7 = i25 != 0 ? null : num2;
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C9132P2 m15345m = c9181u7.f38640b.m15345m(i8);
            c5155q.m8506Y(842717817);
            if (m15345m != null) {
                Set m2244W = AbstractC1130L.m2244W("artist", "album", "playlist");
                C9314i6 c9314i6 = C9314i6.f39245a;
                C0911j m15527e = C9314i6.m15527e(m15345m);
                if (!AbstractC1147p.m2294F0(m2244W, m15527e != null ? (String) m15527e.f3268m : null)) {
                    String str4 = m15345m.f38365p;
                    if (!AbstractC7056w.m12391I0(str4, "audius:artist:", false) && (!AbstractC7056w.m12391I0(str4, "ytmusic:", false) || !AbstractC1130L.m2244W("ARTIST", "ALBUM", "PLAYLIST").contains(m15345m.f38354e))) {
                        num3 = num7;
                    }
                }
                AbstractC6456k.m11123e(c9181u7, m15345m, c5155q, i11 & 14);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i26 = 0;
                    m8541v.f20721d = new InterfaceC5044e(c9181u7, i8, num7, i9, i10, i26) { // from class: l5.d1

                        /* renamed from: m */
                        public final /* synthetic */ int f41941m;

                        /* renamed from: n */
                        public final /* synthetic */ C9181U7 f41942n;

                        /* renamed from: o */
                        public final /* synthetic */ int f41943o;

                        /* renamed from: p */
                        public final /* synthetic */ Integer f41944p;

                        /* renamed from: q */
                        public final /* synthetic */ int f41945q;

                        {
                            this.f41941m = i26;
                            this.f41945q = i10;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj2, Object obj3) {
                            switch (this.f41941m) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                    Integer num8 = this.f41944p;
                                    int i27 = this.f41945q;
                                    AbstractC6577C.m11714b(this.f41942n, this.f41943o, num8, (C5155q) obj2, m8587h0, i27);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                    Integer num9 = this.f41944p;
                                    int i28 = this.f41945q;
                                    AbstractC6577C.m11714b(this.f41942n, this.f41943o, num9, (C5155q) obj2, m8587h02, i28);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int m8587h03 = AbstractC5157r.m8587h0(1);
                                    Integer num10 = this.f41944p;
                                    int i29 = this.f41945q;
                                    AbstractC6577C.m11714b(this.f41942n, this.f41943o, num10, (C5155q) obj2, m8587h03, i29);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            num3 = num7;
            c5155q.m8536q(false);
            if (m15345m != null && (str3 = m15345m.f38365p) != null) {
                if (!AbstractC7056w.m12391I0(str3, "playlist:", false)) {
                    str3 = null;
                }
                if (str3 != null) {
                    str = AbstractC7049p.m12363l1(str3, "playlist:");
                    c5155q.m8506Y(842733255);
                    if (str != null) {
                        c9203x2 = null;
                    } else {
                        Iterator it = ((Iterable) AbstractC5157r.m8606z((C9497U) C9261d3.f39033e.m15101a(context).f39038d, c5155q).getValue()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            } else {
                                obj = it.next();
                                if (AbstractC5444k.m9023c(((C9203X2) obj).f38788a, str)) {
                                    break;
                                }
                            }
                        }
                        c9203x2 = (C9203X2) obj;
                    }
                    c5155q.m8536q(false);
                    if (str != null) {
                        if (c9203x2 != null) {
                            m15345m = c9203x2.m15363b();
                        } else {
                            c9132p2 = null;
                            c5155q.m8506Y(5004770);
                            i12 = i11 & 112;
                            z8 = i12 == 32;
                            m8497O = c5155q.m8497O();
                            num4 = num3;
                            C5112U c5112u2 = C5145l.f20694a;
                            C5112U c5112u3 = C5112U.f20651r;
                            if (!z8 || m8497O == c5112u2) {
                                m8497O = AbstractC5157r.m8564S(C1157z.f3959m, c5112u3);
                                c5155q.m8525i0(m8497O);
                            }
                            interfaceC5122Z = (InterfaceC5122Z) m8497O;
                            c5155q.m8536q(false);
                            c5155q.m8506Y(5004770);
                            z9 = i12 == 32;
                            m8497O2 = c5155q.m8497O();
                            if (!z9 || m8497O2 == c5112u2) {
                                m8497O2 = AbstractC5157r.m8562Q(0);
                                c5155q.m8525i0(m8497O2);
                            }
                            C5130d0 c5130d02 = (C5130d0) m8497O2;
                            c5155q.m8536q(false);
                            c5155q.m8506Y(5004770);
                            z10 = i12 == 32;
                            m8497O3 = c5155q.m8497O();
                            if (!z10 || m8497O3 == c5112u2) {
                                m8497O3 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u3);
                                c5155q.m8525i0(m8497O3);
                            }
                            interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
                            c5155q.m8536q(false);
                            c5155q.m8506Y(5004770);
                            z11 = i12 == 32;
                            m8497O4 = c5155q.m8497O();
                            if (!z11 || m8497O4 == c5112u2) {
                                m8497O4 = AbstractC5157r.m8564S(null, c5112u3);
                                c5155q.m8525i0(m8497O4);
                            }
                            interfaceC5122Z3 = (InterfaceC5122Z) m8497O4;
                            c5155q.m8536q(false);
                            c5155q.m8506Y(5004770);
                            z12 = i12 == 32;
                            m8497O5 = c5155q.m8497O();
                            if (!z12 || m8497O5 == c5112u2) {
                                m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                                c5155q.m8525i0(m8497O5);
                            }
                            interfaceC5122Z4 = (InterfaceC5122Z) m8497O5;
                            c5155q.m8536q(false);
                            String str5 = c9132p2 != null ? c9132p2.f38365p : null;
                            list = c9203x2 != null ? c9203x2.f38790c : null;
                            m7229o = AbstractC4069E1.m7229o(c5130d02, c5155q, -1224400529);
                            i13 = i11 & 14;
                            m8520g = c5155q.m8520g(c9132p2) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(c9203x2) | c5155q.m8524i(context) | (i13 == 4) | (i12 == 32);
                            m8497O6 = c5155q.m8497O();
                            if (!m8520g || m8497O6 == c5112u2) {
                                list2 = list;
                                i14 = i12;
                                i15 = i13;
                                num5 = m7229o;
                                z13 = false;
                                i16 = i11;
                                C9872f1 c9872f1 = new C9872f1(c9132p2, c9203x2, context, c9181u7, i8, interfaceC5122Z3, interfaceC5122Z2, interfaceC5122Z4, interfaceC5122Z, null);
                                interfaceC5122Z5 = interfaceC5122Z3;
                                interfaceC5122Z6 = interfaceC5122Z2;
                                interfaceC5122Z7 = interfaceC5122Z4;
                                c5155q.m8525i0(c9872f1);
                                m8497O6 = c9872f1;
                            } else {
                                i16 = i11;
                                interfaceC5122Z5 = interfaceC5122Z3;
                                list2 = list;
                                i14 = i12;
                                i15 = i13;
                                interfaceC5122Z6 = interfaceC5122Z2;
                                num5 = m7229o;
                                z13 = false;
                                interfaceC5122Z7 = interfaceC5122Z4;
                            }
                            c5155q.m8536q(z13);
                            AbstractC5157r.m8588i(str5, list2, num5, (InterfaceC5044e) m8497O6, c5155q);
                            c5155q.m8506Y(842793241);
                            if (c9132p2 == null && !((List) interfaceC5122Z.getValue()).isEmpty()) {
                                m11715c(c9181u7, c9132p2, (List) interfaceC5122Z.getValue(), num4, null, c9203x2, c5155q, i15 | ((i16 << 3) & 7168), 16);
                                c5155q.m8536q(z13);
                                C5154p0 m8541v2 = c5155q.m8541v();
                                if (m8541v2 != null) {
                                    final int i27 = 1;
                                    m8541v2.f20721d = new InterfaceC5044e(c9181u7, i8, num4, i9, i10, i27) { // from class: l5.d1

                                        /* renamed from: m */
                                        public final /* synthetic */ int f41941m;

                                        /* renamed from: n */
                                        public final /* synthetic */ C9181U7 f41942n;

                                        /* renamed from: o */
                                        public final /* synthetic */ int f41943o;

                                        /* renamed from: p */
                                        public final /* synthetic */ Integer f41944p;

                                        /* renamed from: q */
                                        public final /* synthetic */ int f41945q;

                                        {
                                            this.f41941m = i27;
                                            this.f41945q = i10;
                                        }

                                        @Override // p186V6.InterfaceC5044e
                                        /* renamed from: i */
                                        public final Object mo3i(Object obj2, Object obj3) {
                                            switch (this.f41941m) {
                                                case 0:
                                                    ((Integer) obj3).getClass();
                                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                                    Integer num8 = this.f41944p;
                                                    int i272 = this.f41945q;
                                                    AbstractC6577C.m11714b(this.f41942n, this.f41943o, num8, (C5155q) obj2, m8587h0, i272);
                                                    break;
                                                case 1:
                                                    ((Integer) obj3).getClass();
                                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                                    Integer num9 = this.f41944p;
                                                    int i28 = this.f41945q;
                                                    AbstractC6577C.m11714b(this.f41942n, this.f41943o, num9, (C5155q) obj2, m8587h02, i28);
                                                    break;
                                                default:
                                                    ((Integer) obj3).getClass();
                                                    int m8587h03 = AbstractC5157r.m8587h0(1);
                                                    Integer num10 = this.f41944p;
                                                    int i29 = this.f41945q;
                                                    AbstractC6577C.m11714b(this.f41942n, this.f41943o, num10, (C5155q) obj2, m8587h03, i29);
                                                    break;
                                            }
                                            return C0900B.f3255a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            c9132p22 = c9132p2;
                            C9203X2 c9203x23 = c9203x2;
                            c5155q.m8536q(z13);
                            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                            C7735n c7735n3 = C7735n.f31624m;
                            FillElement fillElement = AbstractC6079e.f24408c;
                            WeakHashMap weakHashMap = C0194G0.f664w;
                            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
                            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q, 6);
                            i17 = c5155q.f20740P;
                            InterfaceC5142j0 m8533n = c5155q.m8533n();
                            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m493a);
                            InterfaceC1392l.f4899d.getClass();
                            C1388j c1388j2 = C1390k.f4891b;
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j2);
                            } else {
                                c5155q.m8531l0();
                            }
                            C1386i c1386i4 = C1390k.f4895f;
                            AbstractC5157r.m8579d0(c1386i4, c5155q, m591a);
                            C1386i c1386i5 = C1390k.f4894e;
                            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n);
                            c1386i = C1390k.f4896g;
                            if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                                AbstractC10303E.m16437A(i17, c5155q, i17, c1386i);
                            }
                            C1386i c1386i6 = C1390k.f4893d;
                            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c);
                            if (c9132p22 != null || (r0 = c9132p22.f38352c) == null) {
                                String str6 = "Listen";
                            }
                            int i28 = i15;
                            AbstractC9761T2.m15922k(c9181u7, str6, null, c5155q, i28, 4);
                            c5155q.m8506Y(2046523755);
                            if (c9132p22 == null) {
                                c1386i2 = c1386i4;
                                i18 = i28;
                                c5155q2 = c5155q;
                            } else {
                                c1386i2 = c1386i4;
                                i18 = i28;
                                AbstractC6569A.m11648a(c9132p22.f38361l, c9181u7.f38639a, AbstractC6079e.m10221l(c7735n3, 180).mo483j(new HorizontalAlignElement(C7723b.f31612z)), null, c5155q, 0, 8);
                                c5155q2 = c5155q;
                            }
                            if (((Boolean) AbstractC10303E.m16465s(c5155q2, z13, 2046527374, interfaceC5122Z6)).booleanValue()) {
                                c1386i3 = c1386i6;
                                interfaceC5122Z8 = interfaceC5122Z6;
                                c1388j = c1388j2;
                                c7735n = c7735n3;
                                c9203x22 = c9203x23;
                                i19 = 18;
                                AbstractC4352e2.m7459d(0.0f, 0, 6, 28, c9180u6.f38620a, 0L, c5155q, AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n3, 1.0f), 18, 0.0f, 2));
                                c5155q2 = c5155q;
                            } else {
                                c1386i3 = c1386i6;
                                c1388j = c1388j2;
                                interfaceC5122Z8 = interfaceC5122Z6;
                                c9203x22 = c9203x23;
                                i19 = 18;
                                c7735n = c7735n3;
                            }
                            c5155q2.m8536q(z13);
                            str2 = (String) interfaceC5122Z5.getValue();
                            c5155q2.m8506Y(2046531679);
                            if (str2 == null) {
                                i21 = i8;
                                interfaceC5122Z9 = interfaceC5122Z8;
                                c9132p23 = c9132p22;
                                c5112u = c5112u2;
                                c5130d0 = c5130d02;
                                i22 = i18;
                                i23 = 5004770;
                                c9181u72 = c9181u7;
                            } else {
                                float f10 = i19;
                                C9203X2 c9203x24 = c9203x22;
                                C7735n c7735n4 = c7735n;
                                interfaceC5122Z9 = interfaceC5122Z8;
                                AbstractC4237E3.m7395b(str2, AbstractC6075a.m10199j(c7735n, f10, 0.0f, 2), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 48, 1572864, 65528);
                                c5155q2 = c5155q;
                                c5155q2.m8506Y(2046535041);
                                if (c9203x24 != null) {
                                    c7735n2 = c7735n4;
                                    f9 = f10;
                                    f8 = 0.0f;
                                    i20 = 2;
                                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n2, f9, 0.0f, 2);
                                    z13 = false;
                                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                                    int i29 = c5155q2.f20740P;
                                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10199j);
                                    c5155q2.m8513c0();
                                    if (c5155q2.f20739O) {
                                        c5155q2.m8532m(c1388j);
                                    } else {
                                        c5155q2.m8531l0();
                                    }
                                    AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
                                    AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n2);
                                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i29))) {
                                        AbstractC10303E.m16437A(i29, c5155q2, i29, c1386i);
                                    }
                                    AbstractC5157r.m8579d0(c1386i3, c5155q2, m13360c2);
                                    c5155q2.m8506Y(-1633490746);
                                    i22 = i18;
                                    boolean z15 = (i14 == 32) | (i22 == 4);
                                    Object m8497O8 = c5155q2.m8497O();
                                    c5112u = c5112u2;
                                    if (z15 || m8497O8 == c5112u) {
                                        c9181u72 = c9181u7;
                                        i21 = i8;
                                        m8497O8 = new C9758T(c9181u72, i21, 3);
                                        c5155q2.m8525i0(m8497O8);
                                    } else {
                                        c9181u72 = c9181u7;
                                        i21 = i8;
                                    }
                                    c5155q2.m8536q(false);
                                    AbstractC6463r.m11192l(c9203x24, (InterfaceC5040a) m8497O8, c5155q2, 0);
                                    z14 = true;
                                    c5155q2.m8536q(true);
                                } else {
                                    z14 = true;
                                    f8 = 0.0f;
                                    i20 = 2;
                                    z13 = false;
                                    c9181u72 = c9181u7;
                                    i21 = i8;
                                    i22 = i18;
                                    c5112u = c5112u2;
                                    c7735n2 = c7735n4;
                                    f9 = f10;
                                }
                                c5155q2.m8536q(z13);
                                c5155q2.m8506Y(2046541504);
                                if (c9132p22 == null || !(c9203x24 == null || (list3 = c9203x24.f38790c) == null || list3.isEmpty() != z14)) {
                                    c9132p23 = c9132p22;
                                    c5130d0 = c5130d02;
                                    i23 = 5004770;
                                } else {
                                    i23 = 5004770;
                                    c5155q2.m8506Y(5004770);
                                    boolean m8520g3 = c5155q2.m8520g(c5130d02);
                                    Object m8497O9 = c5155q2.m8497O();
                                    if (m8520g3 || m8497O9 == c5112u) {
                                        m8497O9 = new C5273I1(c5130d02, 11);
                                        c5155q2.m8525i0(m8497O9);
                                    }
                                    c5155q2.m8536q(z13);
                                    InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(c7735n2, f9, f8, i20);
                                    c9132p23 = c9132p22;
                                    c5130d0 = c5130d02;
                                    AbstractC9778V1.m15952n("Try again", null, (InterfaceC5040a) m8497O9, m10199j2, false, false, c5155q2, 27702, 32);
                                }
                                c5155q2.m8536q(z13);
                            }
                            c5155q2.m8536q(z13);
                            c5155q2.m8506Y(2046546821);
                            if (c9132p23 != null && ((Boolean) interfaceC5122Z7.getValue()).booleanValue() && !((Boolean) interfaceC5122Z9.getValue()).booleanValue()) {
                                c5155q2.m8506Y(i23);
                                C5130d0 c5130d03 = c5130d0;
                                m8520g2 = c5155q2.m8520g(c5130d03);
                                m8497O7 = c5155q2.m8497O();
                                if (!m8520g2 || m8497O7 == c5112u) {
                                    m8497O7 = new C5273I1(c5130d03, 12);
                                    c5155q2.m8525i0(m8497O7);
                                }
                                c5155q2.m8536q(z13);
                                m11713a(c9181u72, c9132p23, (InterfaceC5040a) m8497O7, c5155q2, i22);
                            }
                            c5155q2.m8536q(z13);
                            c5155q2.m8536q(true);
                            num6 = num4;
                        }
                    }
                    c9132p2 = m15345m;
                    c5155q.m8506Y(5004770);
                    i12 = i11 & 112;
                    if (i12 == 32) {
                    }
                    m8497O = c5155q.m8497O();
                    num4 = num3;
                    C5112U c5112u22 = C5145l.f20694a;
                    C5112U c5112u32 = C5112U.f20651r;
                    if (!z8) {
                    }
                    m8497O = AbstractC5157r.m8564S(C1157z.f3959m, c5112u32);
                    c5155q.m8525i0(m8497O);
                    interfaceC5122Z = (InterfaceC5122Z) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    if (i12 == 32) {
                    }
                    m8497O2 = c5155q.m8497O();
                    if (!z9) {
                    }
                    m8497O2 = AbstractC5157r.m8562Q(0);
                    c5155q.m8525i0(m8497O2);
                    C5130d0 c5130d022 = (C5130d0) m8497O2;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    if (i12 == 32) {
                    }
                    m8497O3 = c5155q.m8497O();
                    if (!z10) {
                    }
                    m8497O3 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u32);
                    c5155q.m8525i0(m8497O3);
                    interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    if (i12 == 32) {
                    }
                    m8497O4 = c5155q.m8497O();
                    if (!z11) {
                    }
                    m8497O4 = AbstractC5157r.m8564S(null, c5112u32);
                    c5155q.m8525i0(m8497O4);
                    interfaceC5122Z3 = (InterfaceC5122Z) m8497O4;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    if (i12 == 32) {
                    }
                    m8497O5 = c5155q.m8497O();
                    if (!z12) {
                    }
                    m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u32);
                    c5155q.m8525i0(m8497O5);
                    interfaceC5122Z4 = (InterfaceC5122Z) m8497O5;
                    c5155q.m8536q(false);
                    if (c9132p2 != null) {
                    }
                    if (c9203x2 != null) {
                    }
                    m7229o = AbstractC4069E1.m7229o(c5130d022, c5155q, -1224400529);
                    i13 = i11 & 14;
                    m8520g = c5155q.m8520g(c9132p2) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(c9203x2) | c5155q.m8524i(context) | (i13 == 4) | (i12 == 32);
                    m8497O6 = c5155q.m8497O();
                    if (m8520g) {
                    }
                    list2 = list;
                    i14 = i12;
                    i15 = i13;
                    num5 = m7229o;
                    z13 = false;
                    i16 = i11;
                    C9872f1 c9872f12 = new C9872f1(c9132p2, c9203x2, context, c9181u7, i8, interfaceC5122Z3, interfaceC5122Z2, interfaceC5122Z4, interfaceC5122Z, null);
                    interfaceC5122Z5 = interfaceC5122Z3;
                    interfaceC5122Z6 = interfaceC5122Z2;
                    interfaceC5122Z7 = interfaceC5122Z4;
                    c5155q.m8525i0(c9872f12);
                    m8497O6 = c9872f12;
                    c5155q.m8536q(z13);
                    AbstractC5157r.m8588i(str5, list2, num5, (InterfaceC5044e) m8497O6, c5155q);
                    c5155q.m8506Y(842793241);
                    if (c9132p2 == null) {
                    }
                    c9132p22 = c9132p2;
                    C9203X2 c9203x232 = c9203x2;
                    c5155q.m8536q(z13);
                    C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                    C7735n c7735n32 = C7735n.f31624m;
                    FillElement fillElement2 = AbstractC6079e.f24408c;
                    WeakHashMap weakHashMap2 = C0194G0.f664w;
                    InterfaceC7738q m493a2 = AbstractC0200J0.m493a(fillElement2, C0222c.m557f(c5155q).f675k);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q, 6);
                    i17 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m493a2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j22 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    C1386i c1386i42 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i42, c5155q, m591a2);
                    C1386i c1386i52 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i52, c5155q, m8533n3);
                    c1386i = C1390k.f4896g;
                    if (!c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i17, c5155q, i17, c1386i);
                    C1386i c1386i62 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i62, c5155q, m13360c3);
                    if (c9132p22 != null) {
                    }
                    String str62 = "Listen";
                    int i282 = i15;
                    AbstractC9761T2.m15922k(c9181u7, str62, null, c5155q, i282, 4);
                    c5155q.m8506Y(2046523755);
                    if (c9132p22 == null) {
                    }
                    if (((Boolean) AbstractC10303E.m16465s(c5155q2, z13, 2046527374, interfaceC5122Z6)).booleanValue()) {
                    }
                    c5155q2.m8536q(z13);
                    str2 = (String) interfaceC5122Z5.getValue();
                    c5155q2.m8506Y(2046531679);
                    if (str2 == null) {
                    }
                    c5155q2.m8536q(z13);
                    c5155q2.m8506Y(2046546821);
                    if (c9132p23 != null) {
                        c5155q2.m8506Y(i23);
                        C5130d0 c5130d032 = c5130d0;
                        m8520g2 = c5155q2.m8520g(c5130d032);
                        m8497O7 = c5155q2.m8497O();
                        if (!m8520g2) {
                        }
                        m8497O7 = new C5273I1(c5130d032, 12);
                        c5155q2.m8525i0(m8497O7);
                        c5155q2.m8536q(z13);
                        m11713a(c9181u72, c9132p23, (InterfaceC5040a) m8497O7, c5155q2, i22);
                    }
                    c5155q2.m8536q(z13);
                    c5155q2.m8536q(true);
                    num6 = num4;
                }
            }
            str = null;
            c5155q.m8506Y(842733255);
            if (str != null) {
            }
            c5155q.m8536q(false);
            if (str != null) {
            }
            c9132p2 = m15345m;
            c5155q.m8506Y(5004770);
            i12 = i11 & 112;
            if (i12 == 32) {
            }
            m8497O = c5155q.m8497O();
            num4 = num3;
            C5112U c5112u222 = C5145l.f20694a;
            C5112U c5112u322 = C5112U.f20651r;
            if (!z8) {
            }
            m8497O = AbstractC5157r.m8564S(C1157z.f3959m, c5112u322);
            c5155q.m8525i0(m8497O);
            interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i12 == 32) {
            }
            m8497O2 = c5155q.m8497O();
            if (!z9) {
            }
            m8497O2 = AbstractC5157r.m8562Q(0);
            c5155q.m8525i0(m8497O2);
            C5130d0 c5130d0222 = (C5130d0) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i12 == 32) {
            }
            m8497O3 = c5155q.m8497O();
            if (!z10) {
            }
            m8497O3 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u322);
            c5155q.m8525i0(m8497O3);
            interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i12 == 32) {
            }
            m8497O4 = c5155q.m8497O();
            if (!z11) {
            }
            m8497O4 = AbstractC5157r.m8564S(null, c5112u322);
            c5155q.m8525i0(m8497O4);
            interfaceC5122Z3 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i12 == 32) {
            }
            m8497O5 = c5155q.m8497O();
            if (!z12) {
            }
            m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u322);
            c5155q.m8525i0(m8497O5);
            interfaceC5122Z4 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            if (c9132p2 != null) {
            }
            if (c9203x2 != null) {
            }
            m7229o = AbstractC4069E1.m7229o(c5130d0222, c5155q, -1224400529);
            i13 = i11 & 14;
            m8520g = c5155q.m8520g(c9132p2) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(c9203x2) | c5155q.m8524i(context) | (i13 == 4) | (i12 == 32);
            m8497O6 = c5155q.m8497O();
            if (m8520g) {
            }
            list2 = list;
            i14 = i12;
            i15 = i13;
            num5 = m7229o;
            z13 = false;
            i16 = i11;
            C9872f1 c9872f122 = new C9872f1(c9132p2, c9203x2, context, c9181u7, i8, interfaceC5122Z3, interfaceC5122Z2, interfaceC5122Z4, interfaceC5122Z, null);
            interfaceC5122Z5 = interfaceC5122Z3;
            interfaceC5122Z6 = interfaceC5122Z2;
            interfaceC5122Z7 = interfaceC5122Z4;
            c5155q.m8525i0(c9872f122);
            m8497O6 = c9872f122;
            c5155q.m8536q(z13);
            AbstractC5157r.m8588i(str5, list2, num5, (InterfaceC5044e) m8497O6, c5155q);
            c5155q.m8506Y(842793241);
            if (c9132p2 == null) {
            }
            c9132p22 = c9132p2;
            C9203X2 c9203x2322 = c9203x2;
            c5155q.m8536q(z13);
            C9180U6 c9180u622 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            C7735n c7735n322 = C7735n.f31624m;
            FillElement fillElement22 = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap22 = C0194G0.f664w;
            InterfaceC7738q m493a22 = AbstractC0200J0.m493a(fillElement22, C0222c.m557f(c5155q).f675k);
            C0181A m591a22 = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q, 6);
            i17 = c5155q.f20740P;
            InterfaceC5142j0 m8533n32 = c5155q.m8533n();
            InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q, m493a22);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j222 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            C1386i c1386i422 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i422, c5155q, m591a22);
            C1386i c1386i522 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i522, c5155q, m8533n32);
            c1386i = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i17, c5155q, i17, c1386i);
            C1386i c1386i622 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i622, c5155q, m13360c32);
            if (c9132p22 != null) {
            }
            String str622 = "Listen";
            int i2822 = i15;
            AbstractC9761T2.m15922k(c9181u7, str622, null, c5155q, i2822, 4);
            c5155q.m8506Y(2046523755);
            if (c9132p22 == null) {
            }
            if (((Boolean) AbstractC10303E.m16465s(c5155q2, z13, 2046527374, interfaceC5122Z6)).booleanValue()) {
            }
            c5155q2.m8536q(z13);
            str2 = (String) interfaceC5122Z5.getValue();
            c5155q2.m8506Y(2046531679);
            if (str2 == null) {
            }
            c5155q2.m8536q(z13);
            c5155q2.m8506Y(2046546821);
            if (c9132p23 != null) {
            }
            c5155q2.m8536q(z13);
            c5155q2.m8536q(true);
            num6 = num4;
        }
        C5154p0 m8541v3 = c5155q2.m8541v();
        if (m8541v3 != null) {
            final int i30 = 2;
            final C9181U7 c9181u73 = c9181u72;
            final int i31 = i21;
            m8541v3.f20721d = new InterfaceC5044e(c9181u73, i31, num6, i9, i10, i30) { // from class: l5.d1

                /* renamed from: m */
                public final /* synthetic */ int f41941m;

                /* renamed from: n */
                public final /* synthetic */ C9181U7 f41942n;

                /* renamed from: o */
                public final /* synthetic */ int f41943o;

                /* renamed from: p */
                public final /* synthetic */ Integer f41944p;

                /* renamed from: q */
                public final /* synthetic */ int f41945q;

                {
                    this.f41941m = i30;
                    this.f41945q = i10;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    switch (this.f41941m) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            Integer num8 = this.f41944p;
                            int i272 = this.f41945q;
                            AbstractC6577C.m11714b(this.f41942n, this.f41943o, num8, (C5155q) obj2, m8587h0, i272);
                            break;
                        case 1:
                            ((Integer) obj3).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            Integer num9 = this.f41944p;
                            int i283 = this.f41945q;
                            AbstractC6577C.m11714b(this.f41942n, this.f41943o, num9, (C5155q) obj2, m8587h02, i283);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int m8587h03 = AbstractC5157r.m8587h0(1);
                            Integer num10 = this.f41944p;
                            int i292 = this.f41945q;
                            AbstractC6577C.m11714b(this.f41942n, this.f41943o, num10, (C5155q) obj2, m8587h03, i292);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: c */
    public static final void m11715c(p320k5.C9181U7 r81, p320k5.C9132P2 r82, java.util.List r83, java.lang.Integer r84, java.lang.String r85, p320k5.C9203X2 r86, p188W.C5155q r87, int r88, int r89) {
        /*
            Method dump skipped, instructions count: 2943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.AbstractC6577C.m11715c(k5.U7, k5.P2, java.util.List, java.lang.Integer, java.lang.String, k5.X2, W.q, int, int):void");
    }

    /* renamed from: d */
    public static final int m11716d(int i8, Integer num, boolean z8) {
        int i9 = 1;
        if (z8 && num != null) {
            i9 = num.intValue();
        }
        return i9 + i8;
    }

    /* renamed from: e */
    public static final boolean m11717e(String str, C11122w c11122w) {
        String str2;
        C4662M mo5676O0 = c11122w.mo5676O0();
        return AbstractC5444k.m9023c((mo5676O0 == null || (str2 = mo5676O0.f18120a) == null) ? null : AbstractC7049p.m12330B1('/', str2, str2), str);
    }

    /* renamed from: f */
    public static final void m11718f(List list, List list2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, String str, C5130d0 c5130d0, int i8, long j8, boolean z8) {
        String str2;
        C11122w c11122w = (C11122w) interfaceC5122Z.getValue();
        if (c11122w == null) {
            return;
        }
        int m6302F = AbstractC3487a.m6302F(i8, AbstractC1148q.m2343f0(list));
        Object obj = null;
        interfaceC5122Z2.setValue(null);
        boolean m11717e = m11717e(str, c11122w);
        int i9 = -1;
        if (m11717e) {
            C4662M mo5676O0 = c11122w.mo5676O0();
            Integer m12394L0 = (mo5676O0 == null || (str2 = mo5676O0.f18120a) == null) ? null : AbstractC7056w.m12394L0(AbstractC7049p.m12375x1('/', str2, str2));
            if (m12394L0 != null && m12394L0.intValue() == m6302F) {
                i9 = c11122w.mo5699a0();
            } else {
                C6433e it = AbstractC3487a.m6345m0(0, c11122w.mo5688U0()).iterator();
                while (true) {
                    if (!it.f25940o) {
                        break;
                    }
                    Object next = it.next();
                    if (AbstractC5444k.m9023c(c11122w.mo5678P0(((Number) next).intValue()).f18120a, ((C4662M) list2.get(m6302F)).f18120a)) {
                        obj = next;
                        break;
                    }
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    i9 = num.intValue();
                }
            }
        }
        if (i9 < 0 || c11122w.mo5724n() != null) {
            C0431a c0431a = PlaybackService.f26556M;
            AbstractC4759u.m7879W();
            C9301h3 c9301h3 = ListeningService.f26594y;
            C9301h3.m15456e(list2, m6302F, j8, false, z8, 8);
        } else {
            c11122w.mo5748z(i9, j8);
            c11122w.mo5702c();
            c11122w.mo5712h();
        }
        c5130d0.m8390g(m6302F);
    }

    /* renamed from: h */
    public static final void m11720h(EnumC9062H4 enumC9062H4, C9132P2 c9132p2, C9321j3 c9321j3, int i8, C5155q c5155q, int i9) {
        C5155q c5155q2;
        c5155q.m8509a0(2099331722);
        int i10 = i9 | (c5155q.m8516e(enumC9062H4.ordinal()) ? 4 : 2) | (c5155q.m8520g(c9132p2) ? 32 : 16) | (c5155q.m8520g(c9321j3) ? 256 : 128) | (c5155q.m8516e(i8) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            boolean z8 = ((Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a)).screenWidthDp >= 650;
            String str = c9321j3.f39273d;
            if (AbstractC7049p.m12354c1(str)) {
                str = c9132p2.f38361l;
            }
            String str2 = str;
            C6928a m12224b = AbstractC6929b.m12224b(-1476004460, new C10025w1(c9132p2, c9180u6, enumC9062H4, i8, c9321j3), c5155q);
            C7728g c7728g = C7723b.f31611y;
            C7735n c7735n = C7735n.f31624m;
            if (z8 || str2.length() == 0) {
                c5155q2 = c5155q;
                c5155q2.m8506Y(-2121631441);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(16), C7723b.f31609w, c5155q2, 54);
                int i11 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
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
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                AbstractC6569A.m11648a(str2, enumC9062H4, AbstractC6079e.m10221l(c7735n, z8 ? 106 : 68), null, c5155q2, (i10 << 3) & 112, 8);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(5), c7728g, c5155q2, 6);
                int i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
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
                m12224b.mo3i(c5155q2, 6);
                c5155q2.m8536q(true);
                c5155q2.m8536q(true);
                c5155q2.m8536q(false);
            } else {
                c5155q.m8506Y(-2121333004);
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(7), c7728g, c5155q, 6);
                int i13 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10214e);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n3);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q, i13, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c3);
                c5155q2 = c5155q;
                AbstractC6569A.m11648a(str2, enumC9062H4, AbstractC6079e.m10221l(new HorizontalAlignElement(C7723b.f31612z), 190), null, c5155q2, (i10 << 3) & 112, 8);
                m12224b.mo3i(c5155q2, 6);
                c5155q2.m8536q(true);
                c5155q2.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(enumC9062H4, c9132p2, c9321j3, i8, i9);
        }
    }

    /* renamed from: i */
    public static final void m11721i(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        InterfaceC5040a interfaceC5040a3;
        InterfaceC5040a interfaceC5040a4;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(528843739);
        int i9 = i8 | (c5155q2.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q2.m8524i(interfaceC5040a2) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC5040a3 = interfaceC5040a;
            interfaceC5040a4 = interfaceC5040a2;
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC6079e.m10214e(c7735n, 1.0f), C10548x.f44714b, AbstractC10513V.f44630a), 24);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i10 = c5155q2.f20740P;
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
            AbstractC4237E3.m7395b("END OF CHAPTER", null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 6, 1572864, 65530);
            c5155q2 = c5155q;
            float f8 = 12;
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, f8));
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31608v, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            c5155q2.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z8 || m8497O == c5112u) {
                interfaceC5040a3 = interfaceC5040a;
                m8497O = new C3954t1(15, interfaceC5040a3);
                c5155q2.m8525i0(m8497O);
            } else {
                interfaceC5040a3 = interfaceC5040a;
            }
            InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O;
            c5155q2.m8536q(false);
            AbstractC9778V1.m15952n("Previous", null, interfaceC5040a5, null, false, interfaceC5040a3 != null, c5155q2, 24630, 8);
            c5155q2.m8506Y(5004770);
            boolean z9 = (i9 & 112) == 32;
            Object m8497O2 = c5155q2.m8497O();
            if (z9 || m8497O2 == c5112u) {
                interfaceC5040a4 = interfaceC5040a2;
                m8497O2 = new C3954t1(16, interfaceC5040a4);
                c5155q2.m8525i0(m8497O2);
            } else {
                interfaceC5040a4 = interfaceC5040a2;
            }
            InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O2;
            c5155q2.m8536q(false);
            AbstractC9778V1.m15952n("Next", null, interfaceC5040a6, null, false, interfaceC5040a4 != null, c5155q2, 54, 24);
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9879g(interfaceC5040a3, interfaceC5040a4, i8, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0292, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r12.m8497O(), java.lang.Integer.valueOf(r5)) == false) goto L159;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11722j(final String str, final int i8, final Map map, final boolean z8, final String str2, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c2, C5155q c5155q, final int i9, final int i10) {
        int i11;
        InterfaceC5040a interfaceC5040a2;
        InterfaceC7738q interfaceC7738q2;
        InterfaceC5042c interfaceC5042c3;
        boolean z9;
        Object m8562Q;
        boolean z10;
        String str3;
        boolean z11;
        C1386i c1386i;
        C10781h c10781h;
        int i12;
        InterfaceC7738q m10218i;
        int i13;
        C5130d0 c5130d0;
        C1386i c1386i2;
        int i14;
        String str4;
        C1386i c1386i3;
        boolean z12;
        InterfaceC5042c interfaceC5042c4;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5122Z interfaceC5122Z;
        boolean z13;
        boolean z14;
        final InterfaceC5042c interfaceC5042c6;
        final InterfaceC7738q interfaceC7738q3;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1363621368);
        if ((i9 & 6) == 0) {
            i11 = (c5155q2.m8520g(str) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q2.m8516e(i8) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q2.m8524i(map) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q2.m8522h(z8) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i11 |= c5155q2.m8520g(str2) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i11 |= c5155q2.m8524i(interfaceC5042c) ? 131072 : 65536;
        }
        if ((1572864 & i9) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i11 |= c5155q2.m8524i(interfaceC5040a2) ? 1048576 : 524288;
        } else {
            interfaceC5040a2 = interfaceC5040a;
        }
        int i15 = i10 & 128;
        if (i15 != 0) {
            i11 |= 12582912;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            if ((i9 & 12582912) == 0) {
                i11 |= c5155q2.m8520g(interfaceC7738q2) ? 8388608 : 4194304;
            }
        }
        int i16 = i10 & 256;
        if (i16 != 0) {
            i11 |= 100663296;
            interfaceC5042c3 = interfaceC5042c2;
        } else {
            interfaceC5042c3 = interfaceC5042c2;
            if ((i9 & 100663296) == 0) {
                i11 |= c5155q2.m8524i(interfaceC5042c3) ? 67108864 : 33554432;
            }
        }
        if ((i11 & 38347923) == 38347922 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC5042c6 = interfaceC5042c3;
            interfaceC7738q3 = interfaceC7738q2;
        } else {
            C7735n c7735n = C7735n.f31624m;
            if (i15 != 0) {
                interfaceC7738q2 = c7735n;
            }
            InterfaceC5042c interfaceC5042c7 = i16 != 0 ? null : interfaceC5042c3;
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            c5155q2.m8506Y(-1633490746);
            int i17 = i11 & 14;
            int i18 = i11 & 57344;
            boolean z15 = (i18 == 16384) | (i17 == 4);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z15 || m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1633490746);
            boolean z16 = (i18 == 16384) | (i17 == 4);
            Object m8497O2 = c5155q2.m8497O();
            if (z16 || m8497O2 == c5112u) {
                z9 = false;
                m8562Q = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m8562Q);
            } else {
                m8562Q = m8497O2;
                z9 = false;
            }
            C5130d0 c5130d02 = (C5130d0) m8562Q;
            c5155q2.m8536q(z9);
            boolean z17 = AbstractC7056w.m12391I0(str, "https://", z9) || AbstractC7056w.m12391I0(str, "http://", z9);
            boolean z18 = z17 && c5130d02.m8389f() % 2 == 0;
            if (c5130d02.m8389f() % 2 == 0 || str2 == null) {
                z10 = z17;
                str3 = str;
            } else {
                z10 = z17;
                str3 = str2;
            }
            int m8389f = c5130d02.m8389f();
            c5155q2.m8506Y(-1746271574);
            boolean m8520g = c5155q2.m8520g(str3) | c5155q2.m8516e(m8389f) | c5155q2.m8520g(map);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g || m8497O3 == c5112u) {
                m8497O3 = AbstractC6569A.m11638Q(context, str3, map, c5130d02.m8389f(), z10 && c5130d02.m8389f() > 0 && str3.equals(str));
                c5155q2.m8525i0(m8497O3);
            }
            C10781h c10781h2 = (C10781h) m8497O3;
            c5155q2.m8536q(false);
            Boolean bool = (Boolean) interfaceC5122Z2.getValue();
            bool.getClass();
            Integer valueOf = Integer.valueOf(c5130d02.m8389f());
            c5155q2.m8506Y(-1746271574);
            boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8522h(z18) | c5155q2.m8520g(c5130d02);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g2 || m8497O4 == c5112u) {
                m8497O4 = new C9857d5(z18, interfaceC5122Z2, c5130d02, null);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(bool, valueOf, (InterfaceC5044e) m8497O4, c5155q2);
            InterfaceC7738q mo483j = z8 ? interfaceC7738q2.mo483j(AbstractC6079e.f24408c) : AbstractC6075a.m10201l(AbstractC6079e.m10218i(AbstractC6079e.m10214e(interfaceC7738q2, 1.0f), 430, 0.0f, 2), 0.0f, 0.0f, 0.0f, 3, 7);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i19 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            int i20 = i11;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m587e);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                z11 = z18;
            } else {
                z11 = z18;
            }
            AbstractC10303E.m16437A(i19, c5155q2, i19, c1386i6);
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c);
            int i21 = i8 + 1;
            String m16467u = AbstractC10303E.m16467u(i21, "Page ");
            if (z8) {
                m10218i = AbstractC6079e.f24408c;
                c1386i = c1386i6;
                i12 = i21;
                c10781h = c10781h2;
            } else {
                c1386i = c1386i6;
                c10781h = c10781h2;
                i12 = i21;
                m10218i = AbstractC6079e.m10218i(AbstractC6079e.m10214e(AbstractC6079e.m10227r(c7735n, 0.0f, 820, 1), 1.0f), 430, 0.0f, 2);
            }
            InterfaceC7738q interfaceC7738q4 = m10218i;
            C1001N c1001n = z8 ? C1029i.f3680b : C1029i.f3682d;
            c5155q2.m8506Y(-1224400529);
            int i22 = i20 & 458752;
            boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z2) | (i22 == 131072) | ((i20 & 3670016) == 1048576) | ((i20 & 234881024) == 67108864);
            Object m8497O5 = c5155q2.m8497O();
            if (m8520g3 || m8497O5 == c5112u) {
                i13 = i12;
                c5130d0 = c5130d02;
                c1386i2 = c1386i7;
                i14 = i22;
                str4 = "Page ";
                c1386i3 = c1386i4;
                z12 = z11;
                interfaceC5042c4 = interfaceC5042c;
                C2657w c2657w = new C2657w(interfaceC5042c4, interfaceC5040a2, interfaceC5042c7, interfaceC5122Z2, 21);
                interfaceC5042c5 = interfaceC5042c7;
                interfaceC5122Z = interfaceC5122Z2;
                c5155q2.m8525i0(c2657w);
                m8497O5 = c2657w;
            } else {
                i13 = i12;
                c5130d0 = c5130d02;
                c1386i2 = c1386i7;
                i14 = i22;
                str4 = "Page ";
                interfaceC5042c5 = interfaceC5042c7;
                interfaceC5122Z = interfaceC5122Z2;
                c1386i3 = c1386i4;
                z12 = z11;
                interfaceC5042c4 = interfaceC5042c;
            }
            InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m8497O5;
            boolean m8522h = c5155q2.m8522h(z12) | AbstractC10303E.m16445I(c5155q2, false, -1746271574, interfaceC5122Z) | (i14 == 131072);
            Object m8497O6 = c5155q2.m8497O();
            if (m8522h || m8497O6 == c5112u) {
                m8497O6 = new C4189t1(z12, interfaceC5042c4, interfaceC5122Z);
                c5155q2.m8525i0(m8497O6);
            }
            c5155q2.m8536q(false);
            boolean z19 = z12;
            InterfaceC7738q interfaceC7738q5 = interfaceC7738q2;
            InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
            int i23 = i14;
            AbstractC7585p.m13183b(c10781h, m16467u, interfaceC7738q4, null, null, null, null, interfaceC5042c8, (InterfaceC5042c) m8497O6, null, c1001n, c5155q, 0, 0, 64120);
            c5155q2 = c5155q;
            c5155q2.m8506Y(-954149931);
            if (!((Boolean) interfaceC5122Z3.getValue()).booleanValue() || z19) {
                z13 = false;
                z14 = true;
            } else {
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
                int i24 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m591a);
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i24))) {
                    AbstractC10303E.m16437A(i24, c5155q2, i24, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m13360c2);
                AbstractC4237E3.m7395b(str4 + i13 + " could not load", null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1572864, 65530);
                c5155q2 = c5155q;
                c5155q2.m8506Y(-1746271574);
                C5130d0 c5130d03 = c5130d0;
                boolean m8520g4 = c5155q2.m8520g(interfaceC5122Z3) | (i23 == 131072) | c5155q2.m8520g(c5130d03);
                Object m8497O7 = c5155q2.m8497O();
                if (m8520g4 || m8497O7 == c5112u) {
                    m8497O7 = new C7854G(interfaceC5042c, interfaceC5122Z3, c5130d03);
                    c5155q2.m8525i0(m8497O7);
                }
                z13 = false;
                c5155q2.m8536q(false);
                AbstractC9778V1.m15952n("Retry page", null, (InterfaceC5040a) m8497O7, null, false, false, c5155q2, 24630, 40);
                z14 = true;
                c5155q2.m8536q(true);
            }
            c5155q2.m8536q(z13);
            c5155q2.m8536q(z14);
            interfaceC5042c6 = interfaceC5042c5;
            interfaceC7738q3 = interfaceC7738q5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: l5.a5
                /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    ?? r22 = map;
                    InterfaceC5042c interfaceC5042c9 = interfaceC5042c6;
                    AbstractC6577C.m11722j(str, i8, r22, z8, str2, interfaceC5042c, interfaceC5040a, interfaceC7738q3, interfaceC5042c9, (C5155q) obj, m8587h0, i10);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: k */
    public static final void m11723k(final List list, final Map map, final EnumC8999A4 enumC8999A4, final int i8, final boolean z8, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, Map map2, final Integer num, final InterfaceC5040a interfaceC5040a5, C5155q c5155q, final int i9, final int i10) {
        int i11;
        int i12;
        InterfaceC5042c interfaceC5042c4;
        EnumC9469z4 enumC9469z4;
        C0396I c0396i;
        C0966e c0966e;
        Object c9975q5;
        EnumC9469z4 enumC9469z42;
        Context context;
        EnumC8999A4 enumC8999A42;
        C5155q c5155q2;
        Map map3;
        EnumC9469z4 enumC9469z43;
        Object obj;
        C7368u c7368u;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5122Z interfaceC5122Z3;
        Integer num2;
        C0966e c0966e2;
        C0396I c0396i2;
        C0396I c0396i3;
        InterfaceC5122Z interfaceC5122Z4;
        EnumC9469z4 enumC9469z44;
        EnumC9469z4 enumC9469z45;
        C0396I c0396i4;
        Map map4;
        EnumC8999A4 enumC8999A43;
        InterfaceC5122Z interfaceC5122Z5;
        Map map5;
        final Map map6;
        final InterfaceC5042c interfaceC5042c6;
        Object c9837b5;
        List list2 = list;
        AbstractC5444k.m9028h(list2, "pages");
        AbstractC5444k.m9028h(enumC8999A4, "mode");
        AbstractC5444k.m9028h(interfaceC5042c, "onPageChanged");
        AbstractC5444k.m9028h(interfaceC5040a, "onReadingGesture");
        AbstractC5444k.m9028h(interfaceC5040a2, "onToggleControls");
        c5155q.m8509a0(-218178833);
        char c6 = 4;
        if ((i9 & 6) == 0) {
            i11 = (c5155q.m8524i(list2) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8524i(map) ? 32 : 16;
        }
        int i13 = i11;
        if ((i9 & 384) == 0) {
            i13 |= c5155q.m8516e(enumC8999A4.ordinal()) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i13 |= c5155q.m8516e(i8) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i13 |= c5155q.m8522h(z8) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c) ? 131072 : 65536;
        }
        if ((1572864 & i9) == 0) {
            i13 |= c5155q.m8524i(interfaceC5040a) ? 1048576 : 524288;
        }
        if ((12582912 & i9) == 0) {
            i13 |= c5155q.m8524i(interfaceC5040a2) ? 8388608 : 4194304;
        }
        if ((100663296 & i9) == 0) {
            i13 |= c5155q.m8524i(interfaceC5040a3) ? 67108864 : 33554432;
        }
        if ((i9 & 805306368) == 0) {
            i13 |= c5155q.m8524i(interfaceC5040a4) ? 536870912 : 268435456;
        }
        int i14 = i13;
        int i15 = i10 & 1024;
        if (i15 != 0) {
            c6 = 6;
        } else if (!c5155q.m8524i(interfaceC5042c2)) {
            c6 = 2;
        }
        int i16 = c6 | (c5155q.m8524i(interfaceC5042c3) ? ' ' : (char) 16);
        int i17 = i10 & 4096;
        if (i17 != 0) {
            i12 = i16 | 384;
        } else {
            i12 = i16 | (c5155q.m8524i(map2) ? (char) 256 : (char) 128);
        }
        int i18 = i12 | (c5155q.m8520g(num) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a5) ? (char) 16384 : (char) 8192);
        if ((i14 & 306783379) == 306783378 && (i18 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            map6 = map2;
            c5155q2 = c5155q;
            interfaceC5042c6 = interfaceC5042c2;
        } else {
            Object obj2 = C5145l.f20694a;
            if (i15 != 0) {
                c5155q.m8506Y(1849434622);
                Object m8497O = c5155q.m8497O();
                if (m8497O == obj2) {
                    m8497O = new C3173d(19);
                    c5155q.m8525i0(m8497O);
                }
                interfaceC5042c4 = (InterfaceC5042c) m8497O;
                c5155q.m8536q(false);
            } else {
                interfaceC5042c4 = interfaceC5042c2;
            }
            Map map7 = i17 != 0 ? C1119A.f3913m : map2;
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj2) {
                m8497O2 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O2).f20858m;
            Map map8 = map7;
            C0396I m974a = AbstractC0400M.m974a(AbstractC3487a.m6301E(i8, 0, AbstractC1148q.m2344g0(list2)), 2, c5155q);
            C0396I m974a2 = AbstractC0400M.m974a(AbstractC3487a.m6301E(i8, 0, AbstractC1148q.m2344g0(list2)), 2, c5155q);
            int m6301E = AbstractC3487a.m6301E(i8, 0, AbstractC1148q.m2344g0(list2));
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(list2);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj2) {
                m8497O3 = new C4911E(3, list2);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            C0966e m2060b = AbstractC0959O.m2060b(m6301E, (InterfaceC5040a) m8497O3, c5155q, 2);
            C7047n c7047n = AbstractC9460y4.f39939a;
            EnumC8999A4 enumC8999A44 = EnumC8999A4.f37677o;
            EnumC9469z4 enumC9469z46 = enumC8999A4 == enumC8999A44 ? EnumC9469z4.f39985m : z8 ? EnumC9469z4.f39987o : EnumC9469z4.f39986n;
            c5155q.m8506Y(1849434622);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj2) {
                m8497O4 = AbstractC5157r.m8564S(enumC9469z46, C5112U.f20651r);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O4;
            EnumC9469z4 enumC9469z47 = enumC9469z46;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list2);
            Object m8497O5 = c5155q.m8497O();
            if (m7239y || m8497O5 == obj2) {
                m8497O5 = new C7368u();
                c5155q.m8525i0(m8497O5);
            }
            C7368u c7368u2 = (C7368u) m8497O5;
            boolean m7239y2 = AbstractC4069E1.m7239y(c5155q, false, 5004770, list2);
            Object m8497O6 = c5155q.m8497O();
            if (m7239y2 || m8497O6 == obj2) {
                m8497O6 = new C7368u();
                c5155q.m8525i0(m8497O6);
            }
            C7368u c7368u3 = (C7368u) m8497O6;
            c5155q.m8536q(false);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(interfaceC5042c4, c5155q);
            InterfaceC5122Z m8571Z4 = AbstractC5157r.m8571Z(interfaceC5042c3, c5155q);
            c5155q.m8506Y(-1224400529);
            boolean m8516e = c5155q.m8516e(enumC9469z47.ordinal()) | c5155q.m8520g(m974a) | c5155q.m8520g(m974a2) | c5155q.m8520g(m2060b);
            Object m8497O7 = c5155q.m8497O();
            if (m8516e || m8497O7 == obj2) {
                m8497O7 = new C9966p5(enumC9469z47, m974a, m974a2, m2060b, interfaceC5122Z6, null);
                enumC9469z4 = enumC9469z47;
                c0396i = m974a2;
                c0966e = m2060b;
                c5155q.m8525i0(m8497O7);
            } else {
                c0966e = m2060b;
                c0396i = m974a2;
                enumC9469z4 = enumC9469z47;
            }
            InterfaceC5042c interfaceC5042c7 = interfaceC5042c4;
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q, enumC9469z4);
            EnumC9469z4 enumC9469z48 = (EnumC9469z4) interfaceC5122Z6.getValue();
            c5155q.m8506Y(-1224400529);
            boolean m8524i2 = ((i18 & 7168) == 2048) | c5155q.m8524i(list2) | c5155q.m8520g(m974a) | c5155q.m8520g(c0396i) | c5155q.m8520g(c0966e) | c5155q.m8520g(m8571Z) | ((i18 & 57344) == 16384);
            Object m8497O8 = c5155q.m8497O();
            if (m8524i2 || m8497O8 == obj2) {
                enumC9469z42 = enumC9469z4;
                context = context2;
                enumC8999A42 = enumC8999A44;
                c5155q2 = c5155q;
                C0966e c0966e3 = c0966e;
                map3 = map8;
                enumC9469z43 = enumC9469z48;
                obj = obj2;
                C0396I c0396i5 = c0396i;
                c7368u = c7368u3;
                interfaceC5122Z = m8571Z2;
                interfaceC5122Z2 = m8571Z3;
                interfaceC5042c5 = interfaceC5042c7;
                interfaceC5122Z3 = m8571Z4;
                c9975q5 = new C9975q5(num, m974a, c0396i5, c0966e3, interfaceC5040a5, list2, interfaceC5122Z6, m8571Z, null);
                num2 = num;
                c0966e2 = c0966e3;
                list2 = list2;
                c0396i2 = c0396i5;
                c0396i3 = m974a;
                interfaceC5122Z4 = m8571Z;
                c5155q2.m8525i0(c9975q5);
            } else {
                context = context2;
                enumC8999A42 = enumC8999A44;
                map3 = map8;
                enumC9469z43 = enumC9469z48;
                obj = obj2;
                c9975q5 = m8497O8;
                c0396i3 = m974a;
                c0966e2 = c0966e;
                enumC9469z42 = enumC9469z4;
                interfaceC5122Z4 = m8571Z;
                c7368u = c7368u3;
                interfaceC5122Z = m8571Z2;
                interfaceC5122Z2 = m8571Z3;
                interfaceC5042c5 = interfaceC5042c7;
                interfaceC5122Z3 = m8571Z4;
                num2 = num;
                c5155q2 = c5155q;
                c0396i2 = c0396i;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(num2, enumC9469z43, (InterfaceC5044e) c9975q5, c5155q2);
            C0900B c0900b = C0900B.f3255a;
            c5155q2.m8506Y(-1224400529);
            boolean m8520g = c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(c0396i3) | c5155q2.m8520g(c0396i2) | c5155q2.m8520g(c0966e2) | c5155q2.m8524i(list2);
            Object m8497O9 = c5155q2.m8497O();
            if (m8520g || m8497O9 == obj) {
                Object c5284m0 = new C5284M0(list2, interfaceC5122Z4, c0396i3, c0396i2, c0966e2, interfaceC5122Z6);
                c5155q2.m8525i0(c5284m0);
                m8497O9 = c5284m0;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O9, c5155q2);
            EnumC9469z4 enumC9469z49 = (EnumC9469z4) interfaceC5122Z6.getValue();
            c5155q2.m8506Y(-1224400529);
            boolean m8516e2 = c5155q2.m8516e(enumC9469z42.ordinal()) | c5155q2.m8520g(c0396i3) | c5155q2.m8520g(c0396i2) | c5155q2.m8520g(c0966e2) | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8524i(list2);
            Object m8497O10 = c5155q2.m8497O();
            if (m8516e2 || m8497O10 == obj) {
                List list3 = list2;
                EnumC9469z4 enumC9469z410 = enumC9469z42;
                Object c10002t5 = new C10002t5(enumC9469z410, interfaceC5122Z6, c0396i3, c0396i2, c0966e2, list3, interfaceC5122Z4, null);
                enumC9469z44 = enumC9469z410;
                list2 = list3;
                c5155q2.m8525i0(c10002t5);
                m8497O10 = c10002t5;
            } else {
                enumC9469z44 = enumC9469z42;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8588i(enumC9469z44, enumC9469z49, list2, (InterfaceC5044e) m8497O10, c5155q2);
            EnumC9469z4 enumC9469z411 = (EnumC9469z4) interfaceC5122Z6.getValue();
            c5155q2.m8506Y(-1224400529);
            boolean m8520g2 = c5155q2.m8520g(c0396i3) | c5155q2.m8520g(c0396i2) | c5155q2.m8520g(c0966e2) | c5155q2.m8520g(c7368u) | c5155q2.m8520g(interfaceC5122Z2);
            Object m8497O11 = c5155q2.m8497O();
            if (m8520g2 || m8497O11 == obj) {
                m8497O11 = new C10020v5(c7368u, c0396i3, c0396i2, c0966e2, interfaceC5122Z6, interfaceC5122Z2, null);
                c5155q2.m8525i0(m8497O11);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(enumC9469z411, list2, (InterfaceC5044e) m8497O11, c5155q2);
            EnumC9469z4 enumC9469z412 = (EnumC9469z4) interfaceC5122Z6.getValue();
            c5155q2.m8506Y(-1224400529);
            boolean m8516e3 = c5155q2.m8516e(enumC9469z44.ordinal()) | c5155q2.m8520g(c0396i3) | c5155q2.m8520g(c0396i2) | c5155q2.m8520g(c0966e2) | c5155q2.m8524i(list2) | c5155q2.m8524i(context) | c5155q2.m8524i(map);
            Object m8497O12 = c5155q2.m8497O();
            if (m8516e3 || m8497O12 == obj) {
                List list4 = list2;
                EnumC9469z4 enumC9469z413 = enumC9469z44;
                Object c10038x5 = new C10038x5(enumC9469z413, interfaceC5122Z6, c0396i3, c0396i2, c0966e2, list4, context, map, null);
                enumC9469z45 = enumC9469z413;
                c0396i4 = c0396i3;
                list2 = list4;
                map4 = map;
                c5155q2.m8525i0(c10038x5);
                m8497O12 = c10038x5;
            } else {
                enumC9469z45 = enumC9469z44;
                c0396i4 = c0396i3;
                map4 = map;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8588i(enumC9469z45, enumC9469z412, list2, (InterfaceC5044e) m8497O12, c5155q2);
            c5155q2.m8506Y(5004770);
            boolean z9 = (i14 & 896) == 256;
            Object m8497O13 = c5155q2.m8497O();
            if (z9 || m8497O13 == obj) {
                enumC8999A43 = enumC8999A4;
                interfaceC5122Z5 = interfaceC5122Z;
                m8497O13 = new C10047y5(enumC8999A43, interfaceC5122Z5);
                c5155q2.m8525i0(m8497O13);
            } else {
                enumC8999A43 = enumC8999A4;
                interfaceC5122Z5 = interfaceC5122Z;
            }
            C10047y5 c10047y5 = (C10047y5) m8497O13;
            c5155q2.m8536q(false);
            if (enumC8999A43 == enumC8999A42) {
                c5155q2.m8506Y(-1475541866);
                InterfaceC7738q m10270a = AbstractC6098a.m10270a(AbstractC6079e.f24408c, c10047y5, null);
                c5155q2.m8506Y(-1224400529);
                Map map9 = map3;
                InterfaceC5122Z interfaceC5122Z7 = interfaceC5122Z3;
                boolean m8524i3 = c5155q2.m8524i(list2) | c5155q2.m8524i(map4) | c5155q2.m8524i(map9) | c5155q2.m8520g(c7368u) | c5155q2.m8520g(interfaceC5122Z7) | ((29360128 & i14) == 8388608) | ((234881024 & i14) == 67108864) | ((i14 & 1879048192) == 536870912);
                Object m8497O14 = c5155q2.m8497O();
                if (m8524i3 || m8497O14 == obj) {
                    map5 = map9;
                    c9837b5 = new C9837b5(list2, map4, map5, c7368u, interfaceC5122Z7, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4);
                    c5155q2.m8525i0(c9837b5);
                } else {
                    c9837b5 = m8497O14;
                    map5 = map9;
                }
                c5155q2.m8536q(false);
                AbstractC12295c.m19526c(m10270a, c0396i4, null, null, null, null, false, (InterfaceC5042c) c9837b5, c5155q2, 0, 252);
                c5155q2.m8536q(false);
            } else {
                Map map10 = map3;
                InterfaceC5122Z interfaceC5122Z8 = interfaceC5122Z3;
                EnumC9469z4 enumC9469z414 = EnumC9469z4.f39987o;
                EnumC6458m enumC6458m = EnumC6458m.f25999m;
                if (enumC9469z45 == enumC9469z414) {
                    c5155q2.m8506Y(-1474790550);
                    C5150n0 mo8381a = AbstractC1652w0.f5732l.mo8381a(enumC6458m);
                    C8126i5 c8126i5 = new C8126i5(enumC8999A43, c10047y5, c0396i2, list, c7368u2, interfaceC5040a2, map, map10, c7368u, interfaceC5122Z8, interfaceC5040a3, interfaceC5040a4);
                    map5 = map10;
                    AbstractC5157r.m8572a(mo8381a, AbstractC6929b.m12224b(235527219, c8126i5, c5155q2), c5155q2, 56);
                    c5155q2.m8536q(false);
                } else {
                    c5155q2.m8506Y(-1472948096);
                    C5150n0 mo8381a2 = AbstractC1652w0.f5732l.mo8381a(enumC6458m);
                    C7243a0 c7243a0 = new C7243a0(enumC8999A4, c10047y5, c0966e2, list, interfaceC5040a3, interfaceC5040a4, interfaceC5040a2, interfaceC5122Z5, c10207e, map10, map, c7368u, interfaceC5122Z8);
                    map5 = map10;
                    AbstractC5157r.m8572a(mo8381a2, AbstractC6929b.m12224b(-380661933, c7243a0, c5155q2), c5155q2, 56);
                    c5155q2.m8536q(false);
                }
            }
            map6 = map5;
            interfaceC5042c6 = interfaceC5042c5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: l5.c5
                /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    ?? r22 = map;
                    InterfaceC5040a interfaceC5040a6 = interfaceC5040a5;
                    int i19 = i10;
                    AbstractC6577C.m11723k(list, r22, enumC8999A4, i8, z8, interfaceC5042c, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5042c6, interfaceC5042c3, map6, num, interfaceC5040a6, (C5155q) obj3, m8587h0, i19);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: l */
    public static final void m11724l(C9402s0 c9402s0, C5155q c5155q, int i8) {
        C5112U c5112u;
        int i9;
        boolean z8;
        C9402s0 c9402s02;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(c9402s0, "app");
        c5155q2.m8509a0(1905942225);
        int i10 = i8 | (c5155q2.m8520g(c9402s0) ? 4 : 2);
        if ((i10 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            i9 = i8;
            c9402s02 = c9402s0;
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            C3617M c3617m = AbstractC9820Z7.f41710i;
            long j8 = c9180u6.f38620a;
            C7735n c7735n = C7735n.f31624m;
            AbstractC4237E3.m7395b("READING DIRECTION", AbstractC6075a.m10199j(c7735n, 0.0f, 14, 1), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 54, 1572864, 65528);
            C5155q c5155q3 = c5155q;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q3, 6);
            int i11 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            c5155q3.m8506Y(-1886081328);
            C3208b c3208b = EnumC8999A4.f37680r;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            while (true) {
                boolean hasNext = m16464r.hasNext();
                c5112u = C5145l.f20694a;
                if (!hasNext) {
                    break;
                }
                EnumC8999A4 enumC8999A4 = (EnumC8999A4) m16464r.next();
                String str = enumC8999A4.f37681m;
                boolean z9 = c9402s0.m15634d() == enumC8999A4;
                c5155q3.m8506Y(-1633490746);
                boolean m8516e = ((i10 & 14) == 4) | c5155q3.m8516e(enumC8999A4.ordinal());
                Object m8497O = c5155q3.m8497O();
                if (m8516e || m8497O == c5112u) {
                    m8497O = new C9804Y0(c9402s0, 10, enumC8999A4);
                    c5155q3.m8525i0(m8497O);
                }
                c5155q3.m8536q(false);
                boolean z10 = z9;
                C5155q c5155q4 = c5155q3;
                AbstractC9778V1.m15941c(str, z10, (InterfaceC5040a) m8497O, AbstractC6079e.m10214e(c7735n, 1.0f), 0, c5155q4, 3072, 16);
                c5155q3 = c5155q4;
            }
            c5155q3.m8536q(false);
            AbstractC4237E3.m7395b("Your choice is saved for future chapters. You can also change it from the reader controls.", null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 6, 1572864, 65530);
            boolean m15635e = c9402s0.m15635e();
            c5155q.m8506Y(5004770);
            boolean z11 = (i10 & 14) == 4;
            Object m8497O2 = c5155q.m8497O();
            if (z11 || m8497O2 == c5112u) {
                i9 = i8;
                z8 = false;
                C9743R2 c9743r2 = new C9743R2(1, c9402s0, C9402s0.class, "updateMangaSmoothScrolling", "updateMangaSmoothScrolling$app_mobileRelease(Z)V", 0, 2);
                c9402s02 = c9402s0;
                c5155q.m8525i0(c9743r2);
                m8497O2 = c9743r2;
            } else {
                i9 = i8;
                c9402s02 = c9402s0;
                z8 = false;
            }
            c5155q.m8536q(z8);
            c5155q2 = c5155q;
            AbstractC9761T2.m15934w("Smooth scrolling", "Keep horizontal pages connected instead of snapping one at a time. Wide spreads scroll across their full width. Vertical reading is already continuous.", m15635e, (InterfaceC5042c) ((AbstractC5442i) m8497O2), c5155q2, 54);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9981r2(i9, 1, c9402s02);
        }
    }

    /* renamed from: m */
    public static final void m11725m(C8025Y2 c8025y2, InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(c8025y2, "skip");
        c5155q2.m8509a0(337887702);
        int i9 = i8 | (c5155q2.m8520g(c8025y2) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q) ? 32 : 16;
        }
        int i10 = i9 | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C5112U c5112u = C5145l.f20694a;
            C1522f m3266b = AbstractC1523g.m3266b(8);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, m3266b), m6858c.m6859a(C10548x.m17061c(0.48f, C10548x.f44714b)), AbstractC10513V.f44630a);
            c5155q2.m8506Y(5004770);
            int i11 = i10 & 14;
            boolean z8 = i11 == 4;
            Object m8497O = c5155q2.m8497O();
            if (z8 || m8497O == c5112u) {
                m8497O = new C5370l1(12, c8025y2);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC3225m.m5612a(m10176b, false, (InterfaceC5042c) m8497O), m6858c, m3266b, 0.0f, c5155q2, 0, 4);
            C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q2);
            boolean z9 = (i11 == 4) | ((i10 & 896) == 256);
            Object m8497O2 = c5155q2.m8497O();
            if (z9 || m8497O2 == c5112u) {
                m8497O2 = new C6971Q(interfaceC5040a, 12, c8025y2);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m6856a, false, null, m412x, (InterfaceC5040a) m8497O2, 3);
            float f8 = 6;
            float f9 = 4;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(m10179e, f8, f9, f9, f9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31609w, c5155q2, 54);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10200k);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC3488b.m6392e(0, 3, c5155q2, null, false);
            String concat = "Skip to ".concat(c8025y2.f33663a);
            long j8 = C10548x.f44717e;
            AbstractC4237E3.m7395b(concat, null, m6858c.m6864f(j8), AbstractC3488b.m6368I(12), C4871t.f19474u, null, 0L, null, AbstractC3488b.m6368I(14), 0, false, 1, 0, null, null, c5155q, 199680, 3078, 121810);
            AbstractC4239F0.m7398b(AbstractC4002a.m7174p(), null, AbstractC6079e.m10221l(c7735n, 16), m6858c.m6864f(C10548x.m17061c(0.85f, j8)), c5155q, 432, 0);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(c8025y2, interfaceC7738q, interfaceC5040a, i8, 16);
        }
    }

    /* renamed from: n */
    public static final void m11726n(final int i8, final int i9, final InterfaceC5042c interfaceC5042c, C5155q c5155q, final int i10) {
        AbstractC5444k.m9028h(interfaceC5042c, "onPick");
        c5155q.m8509a0(998871984);
        if (((i10 | (c5155q.m8516e(i8) ? 4 : 2) | (c5155q.m8516e(i9) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i9 <= 0) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i11 = 1;
                    m8541v.f20721d = new InterfaceC5044e(i8, i9, interfaceC5042c, i10, i11) { // from class: l5.Z4

                        /* renamed from: m */
                        public final /* synthetic */ int f41686m;

                        /* renamed from: n */
                        public final /* synthetic */ int f41687n;

                        /* renamed from: o */
                        public final /* synthetic */ int f41688o;

                        /* renamed from: p */
                        public final /* synthetic */ InterfaceC5042c f41689p;

                        {
                            this.f41686m = i11;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i12 = this.f41686m;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i12) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                    AbstractC6577C.m11726n(this.f41687n, this.f41688o, this.f41689p, c5155q2, m8587h0);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                    AbstractC6577C.m11726n(this.f41687n, this.f41688o, this.f41689p, c5155q2, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            int m6301E = AbstractC3487a.m6301E(i8, 0, i9 - 1);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C9718O3(9, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
            c5155q.m8536q(false);
            AbstractC4362g2.m7470e(interfaceC5040a, null, i9 > 1, null, null, null, AbstractC6929b.m12224b(-533204589, new C9594A5(m6301E, i9, c9180u6), c5155q), c5155q, 805306374, 506);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                long j8 = c9180u6.f38627h;
                c5155q.m8506Y(5004770);
                Object m8497O3 = c5155q.m8497O();
                if (m8497O3 == c5112u) {
                    m8497O3 = new C9718O3(10, interfaceC5122Z);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O3, AbstractC6929b.m12224b(2075337062, new C10053z2(2, interfaceC5122Z, c9180u6), c5155q), null, null, AbstractC6929b.m12224b(179233130, new C9952o0(5, c9180u6), c5155q), AbstractC6929b.m12224b(-294792853, new C6958H(m6301E, i9, 2, interfaceC5042c, interfaceC5122Z), c5155q), null, j8, 0L, 0L, 0L, 0.0f, null, c5155q, 1769526, 16028);
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i12 = 0;
            m8541v2.f20721d = new InterfaceC5044e(i8, i9, interfaceC5042c, i10, i12) { // from class: l5.Z4

                /* renamed from: m */
                public final /* synthetic */ int f41686m;

                /* renamed from: n */
                public final /* synthetic */ int f41687n;

                /* renamed from: o */
                public final /* synthetic */ int f41688o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f41689p;

                {
                    this.f41686m = i12;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i122 = this.f41686m;
                    C5155q c5155q2 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i122) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            AbstractC6577C.m11726n(this.f41687n, this.f41688o, this.f41689p, c5155q2, m8587h0);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            AbstractC6577C.m11726n(this.f41687n, this.f41688o, this.f41689p, c5155q2, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: o */
    public static final void m11727o(InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5044e, "scroll");
        c5155q.m8509a0(1831409828);
        if ((((c5155q.m8524i(interfaceC5044e) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5044e, c5155q);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m8571Z);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C6371W(22, m8571Z);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(interfaceC5044e, i8, 9);
        }
    }

    /* renamed from: p */
    public static final void m11728p(final float f8, final List list, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, C5155q c5155q, final int i8) {
        AbstractC5444k.m9028h(interfaceC5042c, "onSeek");
        AbstractC5444k.m9028h(interfaceC5042c2, "onHold");
        c5155q.m8509a0(-1705988637);
        int i9 = i8 | (c5155q.m8514d(f8) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5042c2, c5155q);
            InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(Float.valueOf(AbstractC3487a.m6300D(f8, 0.0f, 1.0f)), c5155q);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 36);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(m8571Z3) | c5155q.m8520g(m8571Z) | c5155q.m8520g(m8571Z2);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = new C7814C(m8571Z3, m8571Z, m8571Z2, 2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10216g, false, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1746271574);
            boolean m8520g2 = c5155q.m8520g(m8571Z) | c5155q.m8520g(m8571Z3) | c5155q.m8520g(m8571Z2);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                m8497O2 = new C3781G2(m8571Z, m8571Z3, m8571Z2, 4);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10184c = AbstractC6070f.m10184c(AbstractC6097a.m10268a(m5612a, (InterfaceC5042c) m8497O2), false, 3);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(m8571Z) | c5155q.m8520g(m8571Z2);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g3 || m8497O3 == obj) {
                m8497O3 = new C9850c8(m8571Z, m8571Z2, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m595a = AbstractC0276G.m595a(m10184c, c0900b, (InterfaceC5044e) m8497O3);
            c5155q.m8506Y(-1633490746);
            boolean m8520g4 = c5155q.m8520g(m8571Z2) | c5155q.m8520g(m8571Z);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g4 || m8497O4 == obj) {
                m8497O4 = new C9860d8(m8571Z2, m8571Z, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m595a2 = AbstractC0276G.m595a(m595a, c0900b, (InterfaceC5044e) m8497O4);
            c5155q.m8506Y(-1746271574);
            boolean m8520g5 = ((i9 & 14) == 4) | c5155q.m8520g(c9180u6) | c5155q.m8524i(list);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g5 || m8497O5 == obj) {
                m8497O5 = new C8137j6(f8, c9180u6, list);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O5, c5155q, m595a2);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(f8, list, interfaceC5042c, interfaceC5042c2, i8) { // from class: l5.a8

                /* renamed from: m */
                public final /* synthetic */ float f41752m;

                /* renamed from: n */
                public final /* synthetic */ List f41753n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f41754o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f41755p;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(3121);
                    List list2 = this.f41753n;
                    InterfaceC5042c interfaceC5042c3 = this.f41754o;
                    InterfaceC5042c interfaceC5042c4 = this.f41755p;
                    AbstractC6577C.m11728p(this.f41752m, list2, interfaceC5042c3, interfaceC5042c4, (C5155q) obj2, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: q */
    public static final void m11729q(InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1082878887);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m507h2);
            }
            C5130d0 c5130d0 = (C5130d0) m507h2;
            c5155q.m8536q(false);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d0, c5155q, -1746271574);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C7304u1(interfaceC5040a, interfaceC5122Z, interfaceC5122Z2, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, m7229o);
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(16465611, new C7251d(4, interfaceC5040a), c5155q), AbstractC6929b.m12224b(1945922008, new C3963v0(11, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(103446294, new C4079I(interfaceC5122Z2, c5130d0, interfaceC5122Z, 15), c5155q), c5155q, 1600518, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6364O(i8, 7, interfaceC5040a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x013c, code lost:
    
        if (r3 == null) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024b  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11730r(int i8, C5155q c5155q) {
        String str;
        Object obj;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C5155q c5155q2;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z3;
        String str2;
        c5155q.m8509a0(900139231);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Object obj3 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object obj4 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            Object m8497O = c5155q.m8497O();
            Object obj5 = C5145l.f20694a;
            if (m8497O == obj5) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            Object obj6 = ((C5171y) m8497O).f20858m;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C12414J.f52396i, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C12414J.f52398k, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C12414J.f52400m, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj5) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj5) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj5) {
                m8497O3 = new C7264h0(18);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O3, c5155q);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            String str3 = ((Boolean) m8606z.getValue()).booleanValue() ? "What you watch is tracked on Simkl too" : "Also track what you watch on Simkl";
            boolean z8 = ((InterfaceC12431a0) m8606z3.getValue()) instanceof C12429Z;
            Boolean bool = (Boolean) m8606z.getValue();
            bool.getClass();
            if (((Boolean) m8606z.getValue()).booleanValue()) {
                str = (String) m8606z2.getValue();
                if (str != null) {
                    if (AbstractC7049p.m12354c1(str)) {
                        str = null;
                    }
                }
                str = "Connected";
            } else {
                str = "Connect";
            }
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(m8606z) | c5155q.m8520g(obj4) | c5155q.m8524i(obj3);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g || m8497O4 == obj5) {
                obj = obj3;
                Object c6556u = new C6556u(m8606z, interfaceC5122Z5, obj4, interfaceC5122Z6, obj, interfaceC5122Z4, 1);
                interfaceC5122Z = interfaceC5122Z5;
                interfaceC5122Z2 = interfaceC5122Z6;
                c5155q.m8525i0(c6556u);
                m8497O4 = c6556u;
            } else {
                obj = obj3;
                interfaceC5122Z = interfaceC5122Z5;
                interfaceC5122Z2 = interfaceC5122Z6;
            }
            c5155q.m8536q(false);
            Object obj7 = obj;
            AbstractC4554b0.m7596b("Simkl", null, str3, null, (InterfaceC5040a) m8497O4, false, false, z8, false, bool, str, null, c5155q, 6, 0, 6506);
            InterfaceC12431a0 interfaceC12431a0 = (InterfaceC12431a0) m8606z3.getValue();
            if (interfaceC12431a0 instanceof C12426W) {
                c5155q.m8506Y(797975618);
                String str4 = ((C12426W) interfaceC12431a0).f52416a;
                if (str4 == null || (str2 = "Simkl connected as ".concat(str4)) == null) {
                    str2 = "Simkl connected";
                }
                AbstractC4582z.m7610i(str2, null, EnumC4526A.f17483p, c5155q, 384, 2);
                c5155q.m8536q(false);
            } else if (interfaceC12431a0 instanceof C12427X) {
                c5155q.m8506Y(797982276);
                AbstractC4582z.m7610i(((C12427X) interfaceC12431a0).f52417a.m5556e(null), null, EnumC4526A.f17482o, c5155q, 384, 2);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-1032252530);
                if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    AbstractC4582z.m7610i("Simkl disconnected", null, EnumC4526A.f17483p, c5155q, 390, 2);
                }
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
                if (((Boolean) AbstractC10303E.m16465s(c5155q2, true, 1745453068, interfaceC5122Z4)).booleanValue()) {
                    obj2 = obj5;
                } else {
                    c5155q2.m8506Y(5004770);
                    Object m8497O5 = c5155q2.m8497O();
                    obj2 = obj5;
                    if (m8497O5 == obj2) {
                        m8497O5 = new C6946B(15, interfaceC5122Z4);
                        c5155q2.m8525i0(m8497O5);
                    }
                    c5155q2.m8536q(false);
                    m11729q((InterfaceC5040a) m8497O5, c5155q2, 6);
                }
                c5155q2.m8536q(false);
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c5155q2.m8506Y(-1224400529);
                    boolean m8524i = c5155q2.m8524i(obj6) | c5155q2.m8524i(obj7);
                    Object m8497O6 = c5155q2.m8497O();
                    if (m8524i || m8497O6 == obj2) {
                        InterfaceC5122Z interfaceC5122Z7 = interfaceC5122Z;
                        m8497O6 = new C4066D1(obj6, interfaceC5122Z7, obj7, interfaceC5122Z2, 12);
                        interfaceC5122Z3 = interfaceC5122Z7;
                        c5155q2.m8525i0(m8497O6);
                    } else {
                        interfaceC5122Z3 = interfaceC5122Z;
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O6;
                    Object m507h3 = AbstractC0203L.m507h(5004770, c5155q2, false);
                    if (m507h3 == obj2) {
                        m507h3 = new C6946B(16, interfaceC5122Z3);
                        c5155q2.m8525i0(m507h3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4582z.m7604c("Simkl", "Disconnect Simkl?", "Nothing more is sent to Simkl from this device, and its access is revoked with Simkl. Everything already on your Simkl account stays there.", "Disconnect", interfaceC5040a2, (InterfaceC5040a) m507h3, null, null, false, false, null, c5155q2, 199734, 1984);
                }
            }
            c5155q2 = c5155q;
            if (((Boolean) AbstractC10303E.m16465s(c5155q2, true, 1745453068, interfaceC5122Z4)).booleanValue()) {
            }
            c5155q2.m8536q(false);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6976W(i8, 4);
        }
    }

    /* renamed from: s */
    public static final void m11731s(int i8, C5155q c5155q) {
        c5155q.m8509a0(-450435224);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C6349A0.f25656e, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C6349A0.f25654c, c5155q);
            Boolean bool = (Boolean) m8606z.getValue();
            bool.booleanValue();
            InterfaceC6350B interfaceC6350B = (InterfaceC6350B) m8606z2.getValue();
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(m8606z) | c5155q.m8520g(m8606z2) | c5155q.m8524i(context);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C7602g(context, m8606z, m8606z2, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(bool, interfaceC6350B, (InterfaceC5044e) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6976W(i8, 5);
        }
    }

    /* renamed from: t */
    public static final void m11732t(C7596a c7596a, int i8, int i9, boolean z8, boolean z9, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i10) {
        C1388j c1388j;
        C1386i c1386i;
        boolean z10;
        boolean z11;
        C5112U c5112u;
        final int i11;
        String str;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(724986609);
        int i12 = i10 | (c5155q2.m8520g(c7596a) ? 4 : 2) | (c5155q2.m8516e(i8) ? 32 : 16) | (c5155q2.m8516e(i9) ? 256 : 128) | (c5155q2.m8522h(z8) ? 2048 : 1024) | (c5155q2.m8522h(z9) ? 16384 : 8192) | (c5155q2.m8520g(interfaceC7738q) ? 131072 : 65536);
        if ((74899 & i12) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            i11 = i9;
        } else {
            C7735n c7735n = C7735n.f31624m;
            long j8 = ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8497O == c5112u2) {
                m8497O = AbstractC0203L.m520u(c5155q2);
            }
            C10257p c10257p = (C10257p) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h == c5112u2) {
                m507h = AbstractC0203L.m520u(c5155q2);
            }
            C10257p c10257p2 = (C10257p) m507h;
            c5155q2.m8536q(false);
            boolean z12 = i8 == 0;
            int i13 = i9 - 1;
            boolean z13 = i8 == i13;
            Integer valueOf = Integer.valueOf(i8);
            Boolean valueOf2 = Boolean.valueOf(z9);
            c5155q2.m8506Y(-1633490746);
            boolean z14 = (i12 & 57344) == 16384;
            Object m8497O2 = c5155q2.m8497O();
            if (z14 || m8497O2 == c5112u2) {
                m8497O2 = new C7603h(z9, c10257p, null);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(valueOf, valueOf2, (InterfaceC5044e) m8497O2, c5155q2);
            float f8 = 22;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC10102f.m16044K(AbstractC6065a.m10176b(interfaceC7738q, AbstractC7504j.m13024b(c5155q2), AbstractC1523g.m3266b(f8)), 1, AbstractC7504j.m13023a(c5155q2).f30951d, AbstractC1523g.m3266b(f8)), 20);
            c5155q2.m8506Y(1849434622);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u2) {
                m8497O3 = C7604i.f31387m;
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10197h, (InterfaceC5042c) m8497O3);
            float f9 = 8;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f9), C7723b.f31611y, c5155q2, 6);
            int i14 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10269b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i4);
            }
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            String m509j = z12 ? "WHAT'S NEW" : AbstractC0203L.m509j(i8, i13, "WHAT'S NEW · ", " OF ");
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o;
            C4871t c4871t = C4871t.f19475v;
            boolean z15 = z12;
            AbstractC4237E3.m7395b(m509j, null, j8, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196608, 0, 65498);
            AbstractC4237E3.m7395b(c7596a.f31355b, null, AbstractC7504j.m13028f(c5155q), 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16146g, c5155q, 196608, 0, 65498);
            String str2 = c7596a.f31356c;
            if (z8 && (str = c7596a.f31357d) != null) {
                str2 = AbstractC5147m.m8428G(str2, " ", str);
            }
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 0, 0, 65530);
            C5155q c5155q3 = c5155q;
            float f10 = 6;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, f10, 0.0f, 0.0f, 13);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
            int i15 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10201l);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c1388j = c1388j2;
                c5155q3.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m589b);
            AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c2);
            c5155q3.m8506Y(-926155226);
            if (z15) {
                z10 = false;
            } else {
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f10), C7723b.f31608v, c5155q3, 6);
                int i16 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, c7735n);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8532m(c1388j);
                } else {
                    c5155q3.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m589b2);
                AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n3);
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i16))) {
                    AbstractC10303E.m16437A(i16, c5155q3, i16, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c3);
                c5155q3.m8506Y(-719048199);
                int i17 = 0;
                while (i17 < i13) {
                    int i18 = i8 - 1;
                    InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, i17 == i18 ? f9 : f10);
                    c5155q3.m8506Y(-719040582);
                    long m17061c = i17 == i18 ? j8 : C10548x.m17061c(0.5f, AbstractC7504j.m13023a(c5155q3).f30949b);
                    c5155q3.m8536q(false);
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(m10221l, m17061c, AbstractC1523g.f5359a), c5155q3, 0);
                    i17++;
                }
                z10 = false;
                c5155q3.m8536q(false);
                c5155q3.m8536q(true);
            }
            c5155q3.m8536q(z10);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4759u.m7893n(c5155q3, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
            c5155q3.m8506Y(-926134643);
            boolean z16 = z13;
            if (z16) {
                z11 = z15;
                c5112u = c5112u2;
            } else {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                C0253r0 c0253r0 = AbstractC4233E.f15900a;
                long m13029g = AbstractC7504j.m13029g(c5155q3);
                long j9 = C10548x.f44721i;
                C4228D m6860b = m6858c.m6860b(AbstractC4233E.m7390e((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).m7384a(j9, m13029g, j9, j9));
                InterfaceC7738q m10257b = AbstractC6093a.m10257b(c7735n, c10257p2);
                c5155q3.m8506Y(1849434622);
                Object m8497O4 = c5155q3.m8497O();
                c5112u = c5112u2;
                if (m8497O4 == c5112u) {
                    m8497O4 = new C7264h0(21);
                    c5155q3.m8525i0(m8497O4);
                }
                c5155q3.m8536q(false);
                InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6093a.m10256a(m10257b, (InterfaceC5042c) m8497O4), m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q3, 0, 4);
                c5155q3.m8506Y(1849434622);
                Object m8497O5 = c5155q3.m8497O();
                if (m8497O5 == c5112u) {
                    m8497O5 = new C6365P(9);
                    c5155q3.m8525i0(m8497O5);
                }
                c5155q3.m8536q(false);
                z11 = z15;
                AbstractC4362g2.m7470e((InterfaceC5040a) m8497O5, m6856a, false, null, m6860b, null, AbstractC6929b.m12224b(-996137048, new C3014J(7, z15), c5155q3), c5155q3, 805306374, 492);
                c5155q3 = c5155q3;
            }
            c5155q3.m8536q(false);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q3);
            C0253r0 c0253r02 = AbstractC4233E.f15900a;
            C4228D m6860b2 = m6858c2.m6860b(AbstractC4233E.m7387b(j8, AbstractC7504j.m13025c(c5155q3), 0L, 0L, c5155q, 12));
            InterfaceC7738q m10257b2 = AbstractC6093a.m10257b(AbstractC6075a.m10201l(c7735n, f9, 0.0f, 0.0f, 0.0f, 14), c10257p);
            c5155q.m8506Y(1849434622);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == c5112u) {
                m8497O6 = new C7264h0(22);
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(AbstractC6093a.m10256a(m10257b2, (InterfaceC5042c) m8497O6), m6858c2, AbstractC1523g.m3265a(), 0.0f, c5155q, 0, 4);
            c5155q.m8506Y(5004770);
            boolean z17 = (i12 & 896) == 256;
            Object m8497O7 = c5155q.m8497O();
            if (z17 || m8497O7 == c5112u) {
                i11 = i9;
                m8497O7 = new InterfaceC5040a() { // from class: h5.d
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        C5130d0 c5130d0 = AbstractC7598c.f31365b;
                        if (c5130d0.m8389f() + 1 >= i11) {
                            AbstractC7598c.m13194a();
                        } else {
                            AbstractC5147m.m8423B(c5130d0, 1);
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(m8497O7);
            } else {
                i11 = i9;
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7466a((InterfaceC5040a) m8497O7, m6856a2, false, null, m6860b2, null, null, null, AbstractC6929b.m12224b(-519886361, new C7605j(z11, z16), c5155q), c5155q, 805306368, 492);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7600e(c7596a, i8, i11, z8, z9, interfaceC7738q, i10);
        }
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, java.util.List] */
    /* renamed from: u */
    public static final void m11733u(final C9321j3 c9321j3, final long j8, final long j9, final InterfaceC5042c interfaceC5042c, C5155q c5155q, final int i8) {
        Object obj;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z8;
        String str;
        int i9;
        c5155q.m8509a0(-1331457336);
        int i10 = i8 | (c5155q.m8520g(c9321j3) ? 4 : 2) | (c5155q.m8518f(j8) ? 32 : 16) | (c5155q.m8518f(j9) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024);
        if ((i10 & 1171) != 1170 || !c5155q.m8487E()) {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            c5155q.m8506Y(-1633490746);
            int i11 = i10 & 14;
            int i12 = i10 & 896;
            boolean z9 = (i11 == 4) | (i12 == 256);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (z9 || m8497O == obj2) {
                m8497O = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean z10 = (i11 == 4) | (i12 == 256);
            Object m8497O2 = c5155q.m8497O();
            if (z10 || m8497O2 == obj2) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            Long valueOf = Long.valueOf(j9);
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(interfaceC5122Z3) | (i11 == 4) | (i12 == 256) | c5155q.m8520g(interfaceC5122Z4);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj2) {
                obj = obj2;
                interfaceC5122Z = interfaceC5122Z4;
                interfaceC5122Z2 = interfaceC5122Z3;
                z8 = false;
                Object c10034x1 = new C10034x1(c9321j3, j9, interfaceC5122Z2, interfaceC5122Z, null);
                c5155q.m8525i0(c10034x1);
                m8497O3 = c10034x1;
            } else {
                interfaceC5122Z = interfaceC5122Z4;
                obj = obj2;
                interfaceC5122Z2 = interfaceC5122Z3;
                z8 = false;
            }
            c5155q.m8536q(z8);
            AbstractC5157r.m8586h(c9321j3, valueOf, (InterfaceC5044e) m8497O3, c5155q);
            C9472z7 c9472z7 = (C9472z7) interfaceC5122Z2.getValue();
            c5155q.m8506Y(369773796);
            C7735n c7735n = C7735n.f31624m;
            if (c9472z7 != null) {
                ?? r42 = c9472z7.f39995a;
                if (!r42.isEmpty()) {
                    c5155q.m8536q(z8);
                    Long valueOf2 = Long.valueOf(j8);
                    int size = r42.size();
                    AbstractC1148q.m2350m0(r42.size(), size);
                    int i13 = size - 1;
                    int i14 = 0;
                    while (true) {
                        if (i14 > i13) {
                            i9 = -(i14 + 1);
                            break;
                        }
                        i9 = (i14 + i13) >>> 1;
                        int m19535l = AbstractC12295c.m19535l(Long.valueOf(((C9388q4) r42.get(i9)).f39621a), valueOf2);
                        if (m19535l >= 0) {
                            if (m19535l <= 0) {
                                break;
                            } else {
                                i13 = i9 - 1;
                            }
                        } else {
                            i14 = i9 + 1;
                        }
                    }
                    if (i9 < 0) {
                        i9 = (-i9) - 2;
                    }
                    int i15 = i9;
                    C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q);
                    Integer valueOf3 = Integer.valueOf(i15);
                    c5155q.m8506Y(-1633490746);
                    boolean m8516e = c5155q.m8516e(i15) | c5155q.m8520g(m974a);
                    Object m8497O4 = c5155q.m8497O();
                    if (m8516e || m8497O4 == obj) {
                        m8497O4 = new C10043y1(i15, m974a, null);
                        c5155q.m8525i0(m8497O4);
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8586h(c9321j3, valueOf3, (InterfaceC5044e) m8497O4, c5155q);
                    InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), 220);
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, 18);
                    c5155q.m8506Y(-1224400529);
                    boolean m8524i = c5155q.m8524i(c9472z7) | c5155q.m8516e(i15) | c5155q.m8520g(c9180u6) | ((i10 & 7168) == 2048);
                    Object m8497O5 = c5155q.m8497O();
                    if (m8524i || m8497O5 == obj) {
                        Object c2377c = new C2377c(c9472z7, i15, c9180u6, interfaceC5042c, 10);
                        c5155q.m8525i0(c2377c);
                        m8497O5 = c2377c;
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19526c(m10216g, m974a, m10190a, null, null, null, false, (InterfaceC5042c) m8497O5, c5155q, 390, 248);
                }
            }
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                str = "Loading lyrics…";
            } else if (c9472z7 == null || !c9472z7.f39997c) {
                String str2 = c9472z7 != null ? c9472z7.f39996b : null;
                if (str2 == null || AbstractC7049p.m12354c1(str2)) {
                    str = "Lyrics are unavailable for this recording.";
                } else {
                    String str3 = c9472z7 != null ? c9472z7.f39996b : null;
                    str = str3 == null ? "" : str3;
                }
            } else {
                str = "Instrumental";
            }
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10199j(c7735n, 18, 0.0f, 2), c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 48, 1572864, 65528);
            c5155q.m8536q(false);
            C5154p0 m8541v = c5155q.m8541v();
            if (m8541v != null) {
                final int i16 = 0;
                m8541v.f20721d = new InterfaceC5044e(c9321j3, j8, j9, interfaceC5042c, i8, i16) { // from class: l5.c1

                    /* renamed from: m */
                    public final /* synthetic */ int f41869m;

                    /* renamed from: n */
                    public final /* synthetic */ C9321j3 f41870n;

                    /* renamed from: o */
                    public final /* synthetic */ long f41871o;

                    /* renamed from: p */
                    public final /* synthetic */ long f41872p;

                    /* renamed from: q */
                    public final /* synthetic */ InterfaceC5042c f41873q;

                    {
                        this.f41869m = i16;
                    }

                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj3, Object obj4) {
                        switch (this.f41869m) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int m8587h0 = AbstractC5157r.m8587h0(1);
                                long j10 = this.f41872p;
                                InterfaceC5042c interfaceC5042c2 = this.f41873q;
                                AbstractC6577C.m11733u(this.f41870n, this.f41871o, j10, interfaceC5042c2, (C5155q) obj3, m8587h0);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int m8587h02 = AbstractC5157r.m8587h0(1);
                                long j11 = this.f41872p;
                                InterfaceC5042c interfaceC5042c3 = this.f41873q;
                                AbstractC6577C.m11733u(this.f41870n, this.f41871o, j11, interfaceC5042c3, (C5155q) obj3, m8587h02);
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        c5155q.m8500S();
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i17 = 1;
            m8541v2.f20721d = new InterfaceC5044e(c9321j3, j8, j9, interfaceC5042c, i8, i17) { // from class: l5.c1

                /* renamed from: m */
                public final /* synthetic */ int f41869m;

                /* renamed from: n */
                public final /* synthetic */ C9321j3 f41870n;

                /* renamed from: o */
                public final /* synthetic */ long f41871o;

                /* renamed from: p */
                public final /* synthetic */ long f41872p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5042c f41873q;

                {
                    this.f41869m = i17;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    switch (this.f41869m) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            long j10 = this.f41872p;
                            InterfaceC5042c interfaceC5042c2 = this.f41873q;
                            AbstractC6577C.m11733u(this.f41870n, this.f41871o, j10, interfaceC5042c2, (C5155q) obj3, m8587h0);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            long j11 = this.f41872p;
                            InterfaceC5042c interfaceC5042c3 = this.f41873q;
                            AbstractC6577C.m11733u(this.f41870n, this.f41871o, j11, interfaceC5042c3, (C5155q) obj3, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d5  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11734v(int i8, C5155q c5155q) {
        InterfaceC5122Z interfaceC5122Z;
        int i9;
        C10334d c10334d;
        Object m8497O;
        Object m8497O2;
        Object m8497O3;
        C10334d c10334d2;
        int i10 = 8;
        int i11 = 6;
        c5155q.m8509a0(1000426097);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (!AbstractC7598c.m13195b()) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C6976W(i8, i11);
                    return;
                }
                return;
            }
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
            boolean m6847i = c3679c.m6847i();
            c5155q.m8506Y(5004770);
            boolean m8522h = c5155q.m8522h(m6847i);
            Object m8497O4 = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8522h || m8497O4 == obj) {
                m8497O4 = AbstractC1148q.m2345h0(new C7596a(null, "Home just got smarter", "A quick look at what's new — three things, under a minute.", null), new C7596a(EnumC7597b.f31358m, "For you", "Picked for you from everything you've watched. The more you watch, the better it gets.", "It shows up on Home once you've watched a few titles."), new C7596a(EnumC7597b.f31359n, "Because you watched…", "More like the last series you finished, so there's always something lined up next.", "It appears on Home after you finish a series."), c3679c.m6847i() ? new C7596a(EnumC7597b.f31362q, "Make Home yours", "In Settings → Appearance → Arrange Home, move rows up or down and hide the ones you don't need.", null) : new C7596a(EnumC7597b.f31360o, "Make Home yours", "Hold a row's title and drag it up or down — let go and it snaps into place. To hide rows: Settings → Appearance → Arrange Home.", null), new C7596a(EnumC7597b.f31361p, "Can't decide?", "Roll the dice for a random pick. Not feeling it? Roll again.", null));
                c5155q.m8525i0(m8497O4);
            }
            List list = (List) m8497O4;
            c5155q.m8536q(false);
            int m6301E = AbstractC3487a.m6301E(AbstractC7598c.f31365b.m8389f(), 0, AbstractC1148q.m2344g0(list));
            C7596a c7596a = (C7596a) list.get(m6301E);
            long j8 = ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a;
            c5155q.m8506Y(1849434622);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == obj) {
                m8497O5 = new C6365P(i10);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O5, c5155q, 48, 1);
            c5155q.m8506Y(5004770);
            boolean m8516e = c5155q.m8516e(m6301E);
            Object m8497O6 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O6 == obj) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.valueOf(c7596a.f31354a == null), c5112u);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(m6301E);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(c7596a) | c5155q.m8520g(interfaceC5122Z2);
            Object m8497O7 = c5155q.m8497O();
            if (m8520g || m8497O7 == obj) {
                m8497O7 = new C7608m(c7596a, interfaceC5122Z2, null);
                c5155q.m8525i0(m8497O7);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q, valueOf);
            c5155q.m8506Y(1849434622);
            Object m8497O8 = c5155q.m8497O();
            if (m8497O8 == obj) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O8 = AbstractC5157r.m8564S(new C10333c(0L), c5112u);
                c5155q.m8525i0(m8497O8);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O8;
            c5155q.m8536q(false);
            float mo627y = interfaceC6447b.mo627y(8);
            EnumC7597b enumC7597b = c7596a.f31354a;
            if (enumC7597b == null || (c10334d2 = (C10334d) AbstractC7598c.f31366c.get(enumC7597b)) == null) {
                i9 = m6301E;
            } else {
                i9 = m6301E;
                C10334d m16548i = c10334d2.m16548i(((C10333c) interfaceC5122Z3.getValue()).f44133a ^ (-9223372034707292160L));
                C10334d c10334d3 = new C10334d(m16548i.f44135a - mo627y, m16548i.f44136b - mo627y, m16548i.f44137c + mo627y, m16548i.f44138d + mo627y);
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c10334d = c10334d3;
                    InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(c10334d == null ? 1.0f : 0.0f, AbstractC11365d.m18587r(220, 0, null, 6), "tour-hole-alpha", c5155q, 3120, 20);
                    c5155q.m8506Y(1849434622);
                    m8497O = c5155q.m8497O();
                    if (m8497O == obj) {
                        m8497O = AbstractC5157r.m8564S(C10334d.f44134e, c5112u);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O;
                    c5155q.m8536q(false);
                    if (c10334d != null) {
                        interfaceC5122Z4.setValue(c10334d);
                    }
                    InterfaceC5113U0 m18592c = AbstractC11371g.m18592c((C10334d) interfaceC5122Z4.getValue(), AbstractC11330D0.f48078i, AbstractC11365d.m18587r(320, 0, null, 6), null, "tour-hole", c5155q, 24960, 8);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    c5155q.m8506Y(5004770);
                    m8497O2 = c5155q.m8497O();
                    if (m8497O2 == obj) {
                        m8497O2 = new C6371W(23, interfaceC5122Z3);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10275d = AbstractC6100a.m10275d(fillElement, (InterfaceC5042c) m8497O2);
                    C0900B c0900b = C0900B.f3255a;
                    c5155q.m8506Y(1849434622);
                    m8497O3 = c5155q.m8497O();
                    if (m8497O3 == obj) {
                        m8497O3 = new C7610o(2, null);
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19524a(AbstractC0276G.m595a(m10275d, c0900b, (InterfaceC5044e) m8497O3), null, false, AbstractC6929b.m12224b(-2106000933, new C7613r(interfaceC6447b, m18591b, m18592c, j8, c3679c, c10334d, c7596a, i9, list, interfaceC5122Z), c5155q), c5155q, 3072, 6);
                }
            }
            c10334d = null;
            InterfaceC5113U0 m18591b2 = AbstractC11371g.m18591b(c10334d == null ? 1.0f : 0.0f, AbstractC11365d.m18587r(220, 0, null, 6), "tour-hole-alpha", c5155q, 3120, 20);
            c5155q.m8506Y(1849434622);
            m8497O = c5155q.m8497O();
            if (m8497O == obj) {
            }
            InterfaceC5122Z interfaceC5122Z42 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            if (c10334d != null) {
            }
            InterfaceC5113U0 m18592c2 = AbstractC11371g.m18592c((C10334d) interfaceC5122Z42.getValue(), AbstractC11330D0.f48078i, AbstractC11365d.m18587r(320, 0, null, 6), null, "tour-hole", c5155q, 24960, 8);
            FillElement fillElement2 = AbstractC6079e.f24408c;
            c5155q.m8506Y(5004770);
            m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10275d2 = AbstractC6100a.m10275d(fillElement2, (InterfaceC5042c) m8497O2);
            C0900B c0900b2 = C0900B.f3255a;
            c5155q.m8506Y(1849434622);
            m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19524a(AbstractC0276G.m595a(m10275d2, c0900b2, (InterfaceC5044e) m8497O3), null, false, AbstractC6929b.m12224b(-2106000933, new C7613r(interfaceC6447b, m18591b2, m18592c2, j8, c3679c, c10334d, c7596a, i9, list, interfaceC5122Z), c5155q), c5155q, 3072, 6);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C6976W(i8, 7);
        }
    }

    /* renamed from: w */
    public static final int m11735w(C0396I c0396i, C0396I c0396i2, AbstractC0954J abstractC0954J, InterfaceC5122Z interfaceC5122Z) {
        int ordinal = ((EnumC9469z4) interfaceC5122Z.getValue()).ordinal();
        if (ordinal == 0) {
            return ((C5130d0) c0396i.f1344d.f1003b).m8389f();
        }
        if (ordinal == 1) {
            return abstractC0954J.m2050j();
        }
        if (ordinal == 2) {
            return ((C5130d0) c0396i2.f1344d.f1003b).m8389f();
        }
        throw new C0907f();
    }

    /* renamed from: x */
    public static final String m11736x(long j8) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j9 = j8 / 1000;
        if (j9 >= 3600) {
            long j10 = 60;
            return String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9 / 3600), Long.valueOf((j9 / j10) % j10), Long.valueOf(j9 % j10)}, 3));
        }
        long j11 = 60;
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9 / j11), Long.valueOf(j9 % j11)}, 2));
    }

    /* renamed from: y */
    public static void m11737y(C6786J c6786j, DialogC6804n dialogC6804n, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(c6786j, "<this>");
        c6786j.m12111a(dialogC6804n, new C6787K(interfaceC5042c));
    }

    /* renamed from: z */
    public static int m11738z(int i8, int i9) {
        long j8 = i8 + i9;
        int i10 = (int) j8;
        if (j8 == ((long) i10)) {
            return i10;
        }
        throw new ArithmeticException(AbstractC0203L.m510k(i8, i9, "overflow: checkedAdd(", ", ", ")"));
    }
}
