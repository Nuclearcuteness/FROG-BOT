package com.google.android.gms.internal.cast;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.widget.EdgeEffect;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.selection.AbstractC6086c;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import coil.compose.ContentPainterElement;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import com.frogmode.skeleton.ListeningService;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlinx.serialization.KSerializer;
import org.chromium.net.UrlRequest;
import p000A.C0013n;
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
import p008B.C0230g;
import p008B.C0241l0;
import p008B.C0253r0;
import p008B.C0260v;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.C0399L;
import p017C.InterfaceC0425y;
import p026D.C0494b;
import p026D.C0507o;
import p039E4.C0800C;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p044F0.C1029i;
import p044F0.C1043t;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1031j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1134c;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1600f;
import p085J7.AbstractC1957d;
import p085J7.AbstractC1965l;
import p091K4.C2492k2;
import p091K4.C2657w;
import p091K4.C2673x1;
import p100L4.AbstractC2810G;
import p102L6.EnumC2975a;
import p109M4.C3016L;
import p111M6.AbstractC3097c;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3513d;
import p137Q0.C3617M;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p141Q4.C3695s;
import p150R4.AbstractC3780G1;
import p150R4.C3772E1;
import p150R4.C3839V1;
import p150R4.C3857a;
import p150R4.C3859a1;
import p150R4.C3861a3;
import p150R4.C3864b1;
import p150R4.C3868c0;
import p150R4.C3869c1;
import p150R4.C3878e0;
import p150R4.C3909k1;
import p150R4.C3920m2;
import p150R4.C3930o2;
import p150R4.C3947s;
import p150R4.C3951s3;
import p150R4.C3984z1;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.C4066D1;
import p159S4.C4079I;
import p159S4.C4081I1;
import p159S4.C4088L;
import p159S4.C4158j0;
import p159S4.C4175p;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4244G0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p162T.C4370i0;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p175U4.C4781f;
import p175U4.C4801z;
import p176U5.AbstractC4802a;
import p179V.AbstractC4822c;
import p181V1.AbstractC4881d;
import p184V4.C5001o;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5076B0;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5354h1;
import p193W4.C5359i2;
import p193W4.C5370l1;
import p193W4.C5411w;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p219Z4.C5842z;
import p222a.AbstractC5852a;
import p239b5.C6371W;
import p239b5.C6373Y;
import p244c1.C6448c;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p248c5.AbstractC6537b;
import p248c5.C6554s;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6971Q;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7296s;
import p273f5.C7264h0;
import p273f5.C7267i0;
import p273f5.C7283n1;
import p273f5.C7286o1;
import p273f5.C7289p1;
import p273f5.C7295r1;
import p273f5.C7298s1;
import p282g5.AbstractC7501g;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p285h.C7521b;
import p290h4.AbstractC7569D;
import p290h4.AbstractC7585p;
import p290h4.C7566A;
import p290h4.C7568C;
import p290h4.C7583n;
import p290h4.C7586q;
import p290h4.C7590u;
import p290h4.C7595z;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p300i5.C7801A6;
import p300i5.C7811B6;
import p300i5.C7829D4;
import p300i5.C7841E6;
import p300i5.C7854G;
import p300i5.C8060c;
import p300i5.C8070d;
import p300i5.C8183o2;
import p300i5.C8217r6;
import p316k1.AbstractC8970b;
import p320k5.AbstractC9053G4;
import p320k5.C9042F2;
import p320k5.C9059H1;
import p320k5.C9092K7;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9199W7;
import p320k5.C9271e3;
import p320k5.C9397r4;
import p320k5.C9402s0;
import p320k5.C9405s3;
import p320k5.C9466z1;
import p320k5.EnumC9062H4;
import p320k5.EnumC9336k8;
import p320k5.InterfaceC9110M7;
import p322k7.C9528m0;
import p322k7.InterfaceC9524k0;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9910j3;
import p329l5.C10024w0;
import p329l5.C10042y0;
import p329l5.C10051z0;
import p329l5.C9589A0;
import p329l5.C9616D0;
import p329l5.C9661I0;
import p329l5.C9670J0;
import p329l5.C9679K0;
import p329l5.C9718O3;
import p329l5.C9792W6;
import p329l5.C9799X4;
import p329l5.C9801X6;
import p329l5.C9808Y4;
import p329l5.C9810Y6;
import p329l5.C9819Z6;
import p329l5.C9829a7;
import p329l5.C9849c7;
import p329l5.C9859d7;
import p329l5.C9869e7;
import p329l5.C9888h;
import p329l5.C9894h5;
import p329l5.C9897i;
import p329l5.C9952o0;
import p329l5.C9981r2;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p333m0.C10100d;
import p339m6.C10197v;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p359p0.C10550z;
import p363p4.C10615c;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.EnumC10774a;
import p389s4.C10883e;
import p389s4.EnumC10882d;
import p389s4.InterfaceC10887i;
import p395t2.AbstractC10980c;
import p399u.AbstractC11155I;
import p399u.AbstractC11181e0;
import p399u.C11147A;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11179d0;
import p399u.C11183f0;
import p400u0.AbstractC11205b;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p407v.C11326B0;
import p407v.C11363c;
import p407v.C11368e0;
import p407v.C11405x;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11412B;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11433l;
import p408v0.C11436o;
import p408v0.C11441t;
import p408v0.C11442u;
import p415w.C11649T;
import p415w.C11686p;
import p425x0.InterfaceC11884a;
import p441z.AbstractC12290m;
import p441z.C12279b;
import p441z.C12286i;
import p441z.InterfaceC12291n;
import p442z0.AbstractC12295c;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: com.google.android.gms.internal.cast.A */
/* loaded from: classes3.dex */
public abstract class AbstractC6569A {
    /* renamed from: A */
    public static final void m11623A(List list, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        Iterable iterable;
        AbstractC5444k.m9028h(list, "entries");
        AbstractC5444k.m9028h(interfaceC5042c, "onOpenSection");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1272570989);
        if (((i8 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128)) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S("", C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(AbstractC2810G.f9926d, c5155q);
            Object obj2 = (String) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(obj2) | c5155q.m8520g(list);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue()) ? AbstractC1147p.m2324j1(list, AbstractC12295c.m19534k(new C7264h0(14), new C7264h0(15))) : AbstractC6773z.m12094v(40, (String) interfaceC5122Z.getValue(), list);
                c5155q.m8525i0(m8497O2);
            }
            List list2 = (List) m8497O2;
            c5155q.m8536q(false);
            Object obj3 = (String) interfaceC5122Z.getValue();
            Object obj4 = (List) m8606z.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(obj3) | c5155q.m8520g(obj4);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj) {
                String obj5 = AbstractC7049p.m12333E1((String) interfaceC5122Z.getValue()).toString();
                if (obj5.length() == 0) {
                    iterable = C1157z.f3959m;
                } else {
                    List list3 = (List) m8606z.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : list3) {
                        String str = (String) obj6;
                        if (AbstractC7049p.m12340O0(str, obj5, true) && !str.equalsIgnoreCase(obj5)) {
                            arrayList.add(obj6);
                        }
                    }
                    iterable = arrayList;
                }
                m8497O3 = AbstractC1147p.m2326l1(iterable, 2);
                c5155q.m8525i0(m8497O3);
            }
            List list4 = (List) m8497O3;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m507h;
            c5155q.m8536q(false);
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q);
            String str2 = (String) interfaceC5122Z.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(m974a);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g3 || m8497O4 == obj) {
                m8497O4 = new C7286o1(m974a, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, str2);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == obj) {
                m8497O5 = new C7289p1(c10257p, null);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O5, c5155q, c0900b);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(5004770);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == obj) {
                m8497O6 = new C3513d(8, interfaceC5040a);
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            AbstractC4358f3.m7462a(AbstractC6097a.m10269b(fillElement, (InterfaceC5042c) m8497O6), null, AbstractC7501g.m13016e(c5155q), 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-813773688, new C7298s1(z8, list2, list4, m974a, interfaceC5042c, interfaceC5122Z, c10257p), c5155q), c5155q, 12582912, 122);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(list, z8, interfaceC5042c, interfaceC5040a, i8, 3);
        }
    }

    /* renamed from: B */
    public static final Bitmap m11624B(Image image) {
        Image.Plane[] planes = image.getPlanes();
        AbstractC5444k.m9025e(planes);
        Image.Plane plane = planes[0];
        int height = image.getHeight() * image.getWidth();
        int[] iArr = new int[height];
        plane.getBuffer().asIntBuffer().get(iArr);
        for (int i8 = 0; i8 < height; i8++) {
            int i9 = iArr[i8];
            iArr[i8] = AbstractC10513V.m16884E(AbstractC10513V.m16894d(i9 & 255, (i9 >> 8) & 255, (i9 >> 16) & 255, (i9 >> 24) & 255));
        }
        return Bitmap.createBitmap(iArr, image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
    }

    /* renamed from: C */
    public static final String m11625C(C8060c c8060c, int i8) {
        AbstractC5444k.m9028h(c8060c, "countdown");
        if (i8 < 0) {
            i8 = 0;
        }
        return "Skipping " + c8060c.f33959a + " · " + i8 + "s";
    }

    /* renamed from: D */
    public static final InterfaceC7738q m11626D(InterfaceC7738q interfaceC7738q, Integer num, long j8, C1522f c1522f, C5155q c5155q) {
        AbstractC5444k.m9028h(interfaceC7738q, "$this$autoSkipSweep");
        c5155q.m8506Y(138887720);
        InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(num != null ? AbstractC3487a.m6300D(1.0f - ((num.intValue() - 1) / 3), 0.0f, 1.0f) : 0.0f, num == null ? AbstractC11365d.m18587r(0, 0, null, 6) : AbstractC11365d.m18587r(1000, 0, AbstractC11323A.f48061d, 2), "auto-skip-sweep", c5155q, 3072, 20);
        if (num == null) {
            c5155q.m8536q(false);
            return interfaceC7738q;
        }
        InterfaceC7738q m16047N = AbstractC10102f.m16047N(interfaceC7738q, c1522f);
        c5155q.m8506Y(-1633490746);
        boolean m8518f = c5155q.m8518f(j8) | c5155q.m8520g(m18591b);
        Object m8497O = c5155q.m8497O();
        if (m8518f || m8497O == C5145l.f20694a) {
            m8497O = new C3772E1(j8, m18591b, 2);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10252a = AbstractC6092a.m10252a(m16047N, (InterfaceC5042c) m8497O);
        c5155q.m8536q(false);
        return m10252a;
    }

    /* renamed from: E */
    public static final boolean m11627E(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        if (Build.VERSION.SDK_INT >= 23) {
            activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
                return false;
            }
        } else {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11628F(C7643J c7643j, C9528m0 c9528m0, C7643J c7643j2, Category category, Double d8, boolean z8, long j8, long j9, AbstractC3097c abstractC3097c) {
        C8217r6 c8217r6;
        int i8;
        InterfaceC9524k0 interfaceC9524k0;
        C8183o2 c8183o2;
        if (abstractC3097c instanceof C8217r6) {
            c8217r6 = (C8217r6) abstractC3097c;
            int i9 = c8217r6.f35205r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c8217r6.f35205r = i9 - Integer.MIN_VALUE;
                Object obj = c8217r6.f35204q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c8217r6.f35205r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C7801A6 c7801a6 = new C7801A6(c9528m0, category, d8, z8, c7643j, c7643j2, j9, null);
                    c8217r6.f35203p = c9528m0;
                    c8217r6.f35205r = 1;
                    obj = AbstractC7635F.m13218J(j8, c7801a6, c8217r6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC9524k0 = c9528m0;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC9524k0 = c8217r6.f35203p;
                    AbstractC4759u.m7881Y(obj);
                }
                c8183o2 = (C8183o2) obj;
                if (c8183o2 == null) {
                    return c8183o2;
                }
                Object value = interfaceC9524k0.getValue();
                C0914m c0914m = null;
                if (((EpisodesResult) value).isEmpty()) {
                    value = null;
                }
                return new C8183o2(c0914m, (EpisodesResult) value, 4);
            }
        }
        c8217r6 = new C8217r6(abstractC3097c);
        Object obj2 = c8217r6.f35204q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c8217r6.f35205r;
        if (i8 != 0) {
        }
        c8183o2 = (C8183o2) obj2;
        if (c8183o2 == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11629G(C7643J c7643j, C7643J c7643j2, String str, Category category, Double d8, boolean z8, long j8, AbstractC3097c abstractC3097c) {
        C7811B6 c7811b6;
        int i8;
        C8183o2 c8183o2;
        if (abstractC3097c instanceof C7811B6) {
            c7811b6 = (C7811B6) abstractC3097c;
            int i9 = c7811b6.f32004q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7811b6.f32004q = i9 - Integer.MIN_VALUE;
                Object obj = c7811b6.f32003p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7811b6.f32004q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C7841E6 c7841e6 = new C7841E6(str, c7643j, c7643j2, category, d8, z8, null);
                    c7811b6.f32004q = 1;
                    obj = AbstractC7635F.m13218J(j8, c7841e6, c7811b6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c8183o2 = (C8183o2) obj;
                if (c8183o2 == null) {
                    return c8183o2;
                }
                return new C8183o2((C0914m) null, (EpisodesResult) (0 == true ? 1 : 0), 6);
            }
        }
        c7811b6 = new C7811B6(abstractC3097c);
        Object obj2 = c7811b6.f32003p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7811b6.f32004q;
        if (i8 != 0) {
        }
        c8183o2 = (C8183o2) obj2;
        if (c8183o2 == null) {
        }
    }

    /* renamed from: H */
    public static final int m11630H(float f8, InterfaceC6447b interfaceC6447b) {
        if (Math.abs(f8) < interfaceC6447b.mo627y(AbstractC12290m.f51917a)) {
            return 0;
        }
        return f8 > 0.0f ? 1 : 2;
    }

    /* renamed from: I */
    public static EdgeEffect m11631I(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? C11686p.f49488a.m18910a(context, null) : new C11649T(context);
    }

    /* renamed from: J */
    public static Object m11632J(AbstractC10102f abstractC10102f, KSerializer kSerializer) {
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        return kSerializer.deserialize(abstractC10102f);
    }

    /* renamed from: L */
    public static final boolean m11633L(int i8, boolean z8) {
        return z8 && i8 > 100;
    }

    /* renamed from: M */
    public static final boolean m11634M(int i8, int i9) {
        return i8 == i9;
    }

    /* renamed from: N */
    public static float m11635N(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C11686p.f49488a.m18911b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: O */
    public static long m11636O(double d8) {
        if (!m11637P(d8)) {
            throw new IllegalArgumentException("not a normal value");
        }
        int exponent = Math.getExponent(d8);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d8) & 4503599627370495L;
        return exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L;
    }

    /* renamed from: P */
    public static boolean m11637P(double d8) {
        return Math.getExponent(d8) <= 1023;
    }

    /* renamed from: Q */
    public static final C10781h m11638Q(Context context, String str, Map map, int i8, boolean z8) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(map, "headers");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        C10780g c10780g = new C10780g(context);
        c10780g.f45883c = str;
        String m7231q = AbstractC4069E1.m7231q(str, i8, "#");
        c10780g.f45885e = m7231q != null ? new C10615c(m7231q) : null;
        c10780g.f45886f = str;
        c10780g.m17338b(AbstractC3487a.m6301E(displayMetrics.widthPixels, 1, 1920), AbstractC3487a.m6301E(displayMetrics.heightPixels, 1, 2560));
        c10780g.f45887g = EnumC10882d.f46285n;
        if (z8) {
            c10780g.f45896p = EnumC10774a.f45849p;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            C5144k0 c5144k0 = c10780g.f45890j;
            if (c5144k0 == null) {
                c5144k0 = new C5144k0(4);
                c10780g.f45890j = c5144k0;
            }
            c5144k0.m8398b(str2, str3);
        }
        return c10780g.m17337a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0489, code lost:
    
        if (r0.equals("kids") == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0594, code lost:
    
        r0 = p169T7.AbstractC4587d.f17799f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0596, code lost:
    
        if (r0 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0598, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0599, code lost:
    
        r1 = new p408v0.C11427f("Filled.ChildCare", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        r0 = p408v0.AbstractC11418H.f48460a;
        r2 = p359p0.C10548x.f44714b;
        r0 = new p359p0.C10525d0(r2);
        r4 = new java.util.ArrayList(32);
        r4.add(new p408v0.C11436o(14.5f, 10.5f));
        r4.add(new p408v0.C11444w(-1.25f, 0.0f));
        r4.add(new p408v0.C11440s(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f));
        r4.add(new p408v0.C11440s(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f));
        p408v0.C11427f.m18650a(r1, r4, 0, r0);
        r0 = new p359p0.C10525d0(r2);
        r4 = new java.util.ArrayList(32);
        r4.add(new p408v0.C11436o(9.5f, 10.5f));
        r4.add(new p408v0.C11444w(-1.25f, 0.0f));
        r4.add(new p408v0.C11440s(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f));
        r4.add(new p408v0.C11440s(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f));
        p408v0.C11427f.m18650a(r1, r4, 0, r0);
        r0 = new p359p0.C10525d0(r2);
        r4 = p008B.AbstractC0203L.m504e(22.94f, 12.66f);
        r4.m8407k(0.04f, -0.21f, 0.06f, -0.43f, 0.06f, -0.66f);
        r4.m8415s(-0.02f, -0.45f, -0.06f, -0.66f);
        r4.m8407k(-0.25f, -1.51f, -1.36f, -2.74f, -2.81f, -3.17f);
        r4.m8407k(-0.53f, -1.12f, -1.28f, -2.1f, -2.19f, -2.91f);
        r4.m8406j(16.36f, 3.85f, 14.28f, 3.0f, 12.0f, 3.0f);
        r4.m8415s(-4.36f, 0.85f, -5.94f, 2.26f);
        r4.m8407k(-0.92f, 0.81f, -1.67f, 1.8f, -2.19f, 2.91f);
        r4.m8407k(-1.45f, 0.43f, -2.56f, 1.65f, -2.81f, 3.17f);
        r4.m8407k(-0.04f, 0.21f, -0.06f, 0.43f, -0.06f, 0.66f);
        r4.m8415s(0.02f, 0.45f, 0.06f, 0.66f);
        r4.m8407k(0.25f, 1.51f, 1.36f, 2.74f, 2.81f, 3.17f);
        r4.m8407k(0.52f, 1.11f, 1.27f, 2.09f, 2.17f, 2.89f);
        r4.m8406j(7.62f, 20.14f, 9.71f, 21.0f, 12.0f, 21.0f);
        r4.m8415s(4.38f, -0.86f, 5.97f, -2.28f);
        r4.m8407k(0.9f, -0.8f, 1.65f, -1.79f, 2.17f, -2.89f);
        r4.m8407k(1.44f, -0.43f, 2.55f, -1.65f, 2.8f, -3.17f);
        r4.m8405i();
        r4.m8413q(19.0f, 14.0f);
        r4.m8407k(-0.1f, 0.0f, -0.19f, -0.02f, -0.29f, -0.03f);
        r4.m8407k(-0.2f, 0.67f, -0.49f, 1.29f, -0.86f, 1.86f);
        r4.m8406j(16.6f, 17.74f, 14.45f, 19.0f, 12.0f, 19.0f);
        r4.m8415s(-4.6f, -1.26f, -5.85f, -3.17f);
        r4.m8407k(-0.37f, -0.57f, -0.66f, -1.19f, -0.86f, -1.86f);
        r4.m8407k(-0.1f, 0.01f, -0.19f, 0.03f, -0.29f, 0.03f);
        r4.m8407k(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r4.m8415s(0.9f, -2.0f, 2.0f, -2.0f);
        r4.m8407k(0.1f, 0.0f, 0.19f, 0.02f, 0.29f, 0.03f);
        r4.m8407k(0.2f, -0.67f, 0.49f, -1.29f, 0.86f, -1.86f);
        r4.m8406j(7.4f, 6.26f, 9.55f, 5.0f, 12.0f, 5.0f);
        r4.m8415s(4.6f, 1.26f, 5.85f, 3.17f);
        r4.m8407k(0.37f, 0.57f, 0.66f, 1.19f, 0.86f, 1.86f);
        r4.m8407k(0.1f, -0.01f, 0.19f, -0.03f, 0.29f, -0.03f);
        r4.m8407k(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r4.m8415s(-0.9f, 2.0f, -2.0f, 2.0f);
        r4.m8405i();
        r4.m8413q(7.5f, 14.0f);
        r4.m8407k(0.76f, 1.77f, 2.49f, 3.0f, 4.5f, 3.0f);
        r4.m8415s(3.74f, -1.23f, 4.5f, -3.0f);
        r4.m8410n(-9.0f);
        r4.m8405i();
        p408v0.C11427f.m18650a(r1, r4.f20693a, 0, r0);
        r0 = r1.m18651b();
        p169T7.AbstractC4587d.f17799f = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x08ea, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0590, code lost:
    
        if (r0.equals("kids-songs") == false) goto L92;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C11428g m11640S(C9132P2 c9132p2) {
        String str;
        String m12375x1 = (c9132p2 == null || (str = c9132p2.f38366q) == null) ? null : AbstractC7049p.m12375x1('/', str, str);
        if (m12375x1 != null) {
            switch (m12375x1.hashCode()) {
                case -2011134858:
                    if (m12375x1.equals("white-noise")) {
                        C11428g c11428g = AbstractC3656a.f13264e;
                        if (c11428g != null) {
                            return c11428g;
                        }
                        C11427f c11427f = new C11427f("Filled.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 c5144k0 = new C5144k0(3);
                        c5144k0.m8413q(7.0f, 18.0f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8411o(9.0f, 6.0f);
                        AbstractC0165m.m380C(c5144k0, 7.0f, 6.0f, 12.0f);
                        c5144k0.m8413q(11.0f, 22.0f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8411o(13.0f, 2.0f);
                        c5144k0.m8410n(-2.0f);
                        c5144k0.m8421y(20.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(3.0f, 14.0f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8421y(-4.0f);
                        c5144k0.m8411o(3.0f, 10.0f);
                        c5144k0.m8421y(4.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(15.0f, 18.0f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8411o(17.0f, 6.0f);
                        c5144k0.m8410n(-2.0f);
                        c5144k0.m8421y(12.0f);
                        c5144k0.m8405i();
                        c5144k0.m8413q(19.0f, 10.0f);
                        c5144k0.m8421y(4.0f);
                        c5144k0.m8410n(2.0f);
                        c5144k0.m8421y(-4.0f);
                        c5144k0.m8410n(-2.0f);
                        c5144k0.m8405i();
                        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                        C11428g m18651b = c11427f.m18651b();
                        AbstractC3656a.f13264e = m18651b;
                        return m18651b;
                    }
                    break;
                case -1809306274:
                    if (m12375x1.equals("meditation")) {
                        C11428g c11428g2 = AbstractC4881d.f19501i;
                        if (c11428g2 != null) {
                            return c11428g2;
                        }
                        C11427f c11427f2 = new C11427f("Filled.Spa", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = AbstractC11418H.f48460a;
                        long j8 = C10548x.f44714b;
                        C10525d0 c10525d02 = new C10525d0(j8);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new C11436o(8.55f, 12.0f));
                        arrayList.add(new C11441t(-1.07f, -0.71f, -2.25f, -1.27f, -3.53f, -1.61f));
                        arrayList.add(new C11441t(1.28f, 0.34f, 2.46f, 0.9f, 3.53f, 1.61f));
                        C11432k c11432k = C11432k.f48571c;
                        arrayList.add(c11432k);
                        arrayList.add(new C11436o(18.98f, 10.39f));
                        arrayList.add(new C11441t(-1.29f, 0.34f, -2.49f, 0.91f, -3.57f, 1.64f));
                        arrayList.add(new C11441t(1.08f, -0.73f, 2.28f, -1.3f, 3.57f, -1.64f));
                        arrayList.add(c11432k);
                        C11427f.m18650a(c11427f2, arrayList, 0, c10525d02);
                        C10525d0 c10525d03 = new C10525d0(j8);
                        C5144k0 m504e = AbstractC0203L.m504e(15.49f, 9.63f);
                        m504e.m8407k(-0.18f, -2.79f, -1.31f, -5.51f, -3.43f, -7.63f);
                        m504e.m8407k(-2.14f, 2.14f, -3.32f, 4.86f, -3.55f, 7.63f);
                        m504e.m8407k(1.28f, 0.68f, 2.46f, 1.56f, 3.49f, 2.63f);
                        m504e.m8407k(1.03f, -1.06f, 2.21f, -1.94f, 3.49f, -2.63f);
                        m504e.m8405i();
                        m504e.m8413q(8.99f, 12.28f);
                        m504e.m8407k(-0.14f, -0.1f, -0.3f, -0.19f, -0.45f, -0.29f);
                        m504e.m8407k(0.15f, 0.11f, 0.31f, 0.19f, 0.45f, 0.29f);
                        m504e.m8405i();
                        m504e.m8413q(15.41f, 12.03f);
                        m504e.m8407k(-0.13f, 0.09f, -0.27f, 0.16f, -0.4f, 0.26f);
                        m504e.m8407k(0.13f, -0.1f, 0.27f, -0.17f, 0.4f, -0.26f);
                        m504e.m8405i();
                        m504e.m8413q(12.0f, 15.45f);
                        m504e.m8406j(9.85f, 12.17f, 6.18f, 10.0f, 2.0f, 10.0f);
                        m504e.m8407k(0.0f, 5.32f, 3.36f, 9.82f, 8.03f, 11.49f);
                        m504e.m8407k(0.63f, 0.23f, 1.29f, 0.4f, 1.97f, 0.51f);
                        m504e.m8407k(0.68f, -0.12f, 1.33f, -0.29f, 1.97f, -0.51f);
                        m504e.m8406j(18.64f, 19.82f, 22.0f, 15.32f, 22.0f, 10.0f);
                        m504e.m8407k(-4.18f, 0.0f, -7.85f, 2.17f, -10.0f, 5.45f);
                        m504e.m8405i();
                        C11427f.m18650a(c11427f2, m504e.f20693a, 0, c10525d03);
                        C11428g m18651b2 = c11427f2.m18651b();
                        AbstractC4881d.f19501i = m18651b2;
                        return m18651b2;
                    }
                    break;
                case -1787251042:
                    break;
                case -1052607321:
                    if (m12375x1.equals("nature")) {
                        C11428g c11428g3 = AbstractC1302e.f4464q;
                        if (c11428g3 != null) {
                            return c11428g3;
                        }
                        C11427f c11427f3 = new C11427f("Filled.Forest", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = AbstractC11418H.f48460a;
                        long j9 = C10548x.f44714b;
                        C10525d0 c10525d04 = new C10525d0(j9);
                        C5144k0 c5144k02 = new C5144k0(3);
                        c5144k02.m8413q(16.0f, 12.0f);
                        c5144k02.m8412p(-7.0f, -10.0f);
                        c5144k02.m8412p(-7.0f, 10.0f);
                        c5144k02.m8412p(1.86f, 0.0f);
                        c5144k02.m8412p(-3.86f, 6.0f);
                        c5144k02.m8412p(7.0f, 0.0f);
                        c5144k02.m8412p(0.0f, 4.0f);
                        c5144k02.m8412p(4.0f, 0.0f);
                        c5144k02.m8412p(0.0f, -4.0f);
                        c5144k02.m8412p(7.0f, 0.0f);
                        c5144k02.m8412p(-3.86f, -6.0f);
                        c5144k02.m8405i();
                        C11427f.m18650a(c11427f3, c5144k02.f20693a, 0, c10525d04);
                        C10525d0 c10525d05 = new C10525d0(j9);
                        C5144k0 c5144k03 = new C5144k0(3);
                        c5144k03.m8413q(20.14f, 12.0f);
                        c5144k03.m8412p(1.86f, 0.0f);
                        c5144k03.m8412p(-7.0f, -10.0f);
                        c5144k03.m8412p(-2.39f, 3.41f);
                        c5144k03.m8412p(5.31f, 7.59f);
                        c5144k03.m8412p(-1.92f, 0.0f);
                        c5144k03.m8412p(-0.03f, 0.0f);
                        c5144k03.m8412p(3.22f, 5.0f);
                        c5144k03.m8412p(4.81f, 0.0f);
                        c5144k03.m8405i();
                        C11427f.m18650a(c11427f3, c5144k03.f20693a, 0, c10525d05);
                        C10525d0 c10525d06 = new C10525d0(j9);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new C11436o(13.0f, 19.0f));
                        arrayList2.add(new C11442u(4.0f));
                        arrayList2.add(new C11411A(3.0f));
                        arrayList2.add(new C11442u(-4.0f));
                        arrayList2.add(C11432k.f48571c);
                        C11427f.m18650a(c11427f3, arrayList2, 0, c10525d06);
                        C11428g m18651b3 = c11427f3.m18651b();
                        AbstractC1302e.f4464q = m18651b3;
                        return m18651b3;
                    }
                    break;
                case 3291757:
                    break;
                case 3327366:
                    if (m12375x1.equals("lofi")) {
                        C11428g c11428g4 = AbstractC4587d.f17801h;
                        if (c11428g4 != null) {
                            return c11428g4;
                        }
                        C11427f c11427f4 = new C11427f("Filled.Headset", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11 = AbstractC11418H.f48460a;
                        C10525d0 c10525d07 = new C10525d0(C10548x.f44714b);
                        C5144k0 m504e2 = AbstractC0203L.m504e(12.0f, 1.0f);
                        m504e2.m8407k(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                        m504e2.m8421y(7.0f);
                        m504e2.m8407k(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
                        m504e2.m8410n(3.0f);
                        m504e2.m8421y(-8.0f);
                        m504e2.m8409m(5.0f);
                        m504e2.m8421y(-2.0f);
                        m504e2.m8407k(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
                        m504e2.m8415s(7.0f, 3.13f, 7.0f, 7.0f);
                        m504e2.m8421y(2.0f);
                        m504e2.m8410n(-4.0f);
                        m504e2.m8421y(8.0f);
                        m504e2.m8410n(3.0f);
                        m504e2.m8407k(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
                        m504e2.m8421y(-7.0f);
                        m504e2.m8407k(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
                        m504e2.m8405i();
                        C11427f.m18650a(c11427f4, m504e2.f20693a, 0, c10525d07);
                        C11428g m18651b4 = c11427f4.m18651b();
                        AbstractC4587d.f17801h = m18651b4;
                        return m18651b4;
                    }
                    break;
                case 97604824:
                    if (m12375x1.equals("focus")) {
                        C11428g c11428g5 = AbstractC7972S3.f33315c;
                        if (c11428g5 != null) {
                            return c11428g5;
                        }
                        C11427f c11427f5 = new C11427f("Filled.CenterFocusStrong", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i12 = AbstractC11418H.f48460a;
                        C10525d0 c10525d08 = new C10525d0(C10548x.f44714b);
                        C5144k0 m504e3 = AbstractC0203L.m504e(12.0f, 8.0f);
                        m504e3.m8407k(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
                        m504e3.m8415s(1.79f, 4.0f, 4.0f, 4.0f);
                        m504e3.m8415s(4.0f, -1.79f, 4.0f, -4.0f);
                        m504e3.m8415s(-1.79f, -4.0f, -4.0f, -4.0f);
                        m504e3.m8405i();
                        m504e3.m8413q(5.0f, 15.0f);
                        m504e3.m8411o(3.0f, 15.0f);
                        m504e3.m8421y(4.0f);
                        m504e3.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        m504e3.m8410n(4.0f);
                        m504e3.m8421y(-2.0f);
                        m504e3.m8411o(5.0f, 19.0f);
                        m504e3.m8421y(-4.0f);
                        m504e3.m8405i();
                        m504e3.m8413q(5.0f, 5.0f);
                        m504e3.m8410n(4.0f);
                        m504e3.m8411o(9.0f, 3.0f);
                        m504e3.m8411o(5.0f, 3.0f);
                        m504e3.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        m504e3.m8421y(4.0f);
                        m504e3.m8410n(2.0f);
                        m504e3.m8411o(5.0f, 5.0f);
                        m504e3.m8405i();
                        AbstractC0203L.m522w(m504e3, 19.0f, 3.0f, -4.0f, 2.0f);
                        m504e3.m8410n(4.0f);
                        m504e3.m8421y(4.0f);
                        m504e3.m8410n(2.0f);
                        m504e3.m8411o(21.0f, 5.0f);
                        m504e3.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        m504e3.m8405i();
                        m504e3.m8413q(19.0f, 19.0f);
                        m504e3.m8410n(-4.0f);
                        m504e3.m8421y(2.0f);
                        m504e3.m8410n(4.0f);
                        m504e3.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        m504e3.m8421y(-4.0f);
                        m504e3.m8410n(-2.0f);
                        m504e3.m8421y(4.0f);
                        m504e3.m8405i();
                        C11427f.m18650a(c11427f5, m504e3.f20693a, 0, c10525d08);
                        C11428g m18651b5 = c11427f5.m18651b();
                        AbstractC7972S3.f33315c = m18651b5;
                        return m18651b5;
                    }
                    break;
                case 106659145:
                    if (m12375x1.equals("piano")) {
                        C11428g c11428g6 = AbstractC4802a.f19055j;
                        if (c11428g6 != null) {
                            return c11428g6;
                        }
                        C11427f c11427f6 = new C11427f("Filled.Piano", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i13 = AbstractC11418H.f48460a;
                        C10525d0 c10525d09 = new C10525d0(C10548x.f44714b);
                        C5144k0 c5144k04 = new C5144k0(3);
                        c5144k04.m8413q(19.0f, 3.0f);
                        c5144k04.m8409m(5.0f);
                        c5144k04.m8406j(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                        c5144k04.m8421y(14.0f);
                        c5144k04.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        c5144k04.m8410n(14.0f);
                        c5144k04.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c5144k04.m8420x(5.0f);
                        c5144k04.m8406j(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
                        c5144k04.m8405i();
                        c5144k04.m8413q(14.0f, 14.5f);
                        c5144k04.m8410n(0.25f);
                        c5144k04.m8420x(19.0f);
                        c5144k04.m8410n(-4.5f);
                        c5144k04.m8421y(-4.5f);
                        c5144k04.m8409m(10.0f);
                        c5144k04.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c5144k04.m8420x(5.0f);
                        c5144k04.m8410n(2.0f);
                        c5144k04.m8421y(8.5f);
                        c5144k04.m8406j(13.0f, 14.05f, 13.45f, 14.5f, 14.0f, 14.5f);
                        c5144k04.m8405i();
                        c5144k04.m8413q(5.0f, 5.0f);
                        c5144k04.m8410n(2.0f);
                        c5144k04.m8421y(8.5f);
                        c5144k04.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        c5144k04.m8410n(0.25f);
                        c5144k04.m8420x(19.0f);
                        c5144k04.m8409m(5.0f);
                        c5144k04.m8420x(5.0f);
                        c5144k04.m8405i();
                        AbstractC0203L.m522w(c5144k04, 19.0f, 19.0f, -3.25f, -4.5f);
                        c5144k04.m8409m(16.0f);
                        c5144k04.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c5144k04.m8420x(5.0f);
                        c5144k04.m8410n(2.0f);
                        c5144k04.m8420x(19.0f);
                        c5144k04.m8405i();
                        C11427f.m18650a(c11427f6, c5144k04.f20693a, 0, c10525d09);
                        C11428g m18651b6 = c11427f6.m18651b();
                        AbstractC4802a.f19055j = m18651b6;
                        return m18651b6;
                    }
                    break;
                case 109522647:
                    if (m12375x1.equals("sleep")) {
                        C11428g c11428g7 = AbstractC1965l.f7092b;
                        if (c11428g7 != null) {
                            return c11428g7;
                        }
                        C11427f c11427f7 = new C11427f("Filled.Bedtime", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i14 = AbstractC11418H.f48460a;
                        C10525d0 c10525d010 = new C10525d0(C10548x.f44714b);
                        ArrayList arrayList3 = new ArrayList(32);
                        arrayList3.add(new C11436o(12.34f, 2.02f));
                        arrayList3.add(new C11433l(6.59f, 1.82f, 2.0f, 6.42f, 2.0f, 12.0f));
                        arrayList3.add(new C11441t(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f));
                        arrayList3.add(new C11441t(3.71f, 0.0f, 6.93f, -2.02f, 8.66f, -5.02f));
                        arrayList3.add(new C11433l(13.15f, 16.73f, 8.57f, 8.55f, 12.34f, 2.02f));
                        arrayList3.add(C11432k.f48571c);
                        C11427f.m18650a(c11427f7, arrayList3, 0, c10525d010);
                        C11428g m18651b7 = c11427f7.m18651b();
                        AbstractC1965l.f7092b = m18651b7;
                        return m18651b7;
                    }
                    break;
                case 258342546:
                    if (m12375x1.equals("vietnam-traditional")) {
                        return AbstractC1957d.m4084s();
                    }
                    break;
                case 751838846:
                    if (m12375x1.equals("kids-learning")) {
                        C11428g c11428g8 = AbstractC1965l.f7098h;
                        if (c11428g8 != null) {
                            return c11428g8;
                        }
                        C11427f c11427f8 = new C11427f("Filled.School", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i15 = AbstractC11418H.f48460a;
                        C10525d0 c10525d011 = new C10525d0(C10548x.f44714b);
                        C5144k0 c5144k05 = new C5144k0(3);
                        c5144k05.m8413q(5.0f, 13.18f);
                        c5144k05.m8421y(4.0f);
                        c5144k05.m8411o(12.0f, 21.0f);
                        c5144k05.m8412p(7.0f, -3.82f);
                        c5144k05.m8421y(-4.0f);
                        c5144k05.m8411o(12.0f, 17.0f);
                        c5144k05.m8412p(-7.0f, -3.82f);
                        c5144k05.m8405i();
                        c5144k05.m8413q(12.0f, 3.0f);
                        c5144k05.m8411o(1.0f, 9.0f);
                        c5144k05.m8412p(11.0f, 6.0f);
                        c5144k05.m8412p(9.0f, -4.91f);
                        c5144k05.m8420x(17.0f);
                        c5144k05.m8410n(2.0f);
                        c5144k05.m8420x(9.0f);
                        c5144k05.m8411o(12.0f, 3.0f);
                        c5144k05.m8405i();
                        C11427f.m18650a(c11427f8, c5144k05.f20693a, 0, c10525d011);
                        C11428g m18651b8 = c11427f8.m18651b();
                        AbstractC1965l.f7098h = m18651b8;
                        return m18651b8;
                    }
                    break;
            }
        }
        return AbstractC1302e.m2696D();
    }

    /* renamed from: T */
    public static void m11641T(EdgeEffect edgeEffect, int i8) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i8);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i8);
        }
    }

    /* renamed from: U */
    public static float m11642U(EdgeEffect edgeEffect, float f8, float f9) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C11686p.f49488a.m18912c(edgeEffect, f8, f9);
        }
        edgeEffect.onPull(f8, f9);
        return f8;
    }

    /* renamed from: V */
    public static void m11643V(EdgeEffect edgeEffect, float f8) {
        if (!(edgeEffect instanceof C11649T)) {
            edgeEffect.onRelease();
            return;
        }
        C11649T c11649t = (C11649T) edgeEffect;
        float f9 = c11649t.f49357b + f8;
        c11649t.f49357b = f9;
        if (Math.abs(f9) > c11649t.f49356a) {
            c11649t.onRelease();
        }
    }

    /* renamed from: W */
    public static final C12286i m11644W(C0396I c0396i, C5155q c5155q) {
        boolean m8520g = c5155q.m8520g(c0396i);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8520g || m8497O == obj) {
            m8497O = new C12279b(c0396i);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC12291n interfaceC12291n = (InterfaceC12291n) m8497O;
        float f8 = AbstractC12290m.f51917a;
        Object obj2 = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        C11405x m18411a = AbstractC11181e0.m18411a(c5155q);
        boolean m8520g2 = c5155q.m8520g(obj2) | c5155q.m8520g(interfaceC12291n) | c5155q.m8520g(m18411a);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g2 || m8497O2 == obj) {
            m8497O2 = new C12286i(interfaceC12291n, m18411a, AbstractC11365d.m18586q(0.0f, 400.0f, 5, null));
            c5155q.m8525i0(m8497O2);
        }
        return (C12286i) m8497O2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0068 -> B:10:0x006b). Please report as a decompilation issue!!! */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11645X(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, int i8, AbstractC3097c abstractC3097c) {
        C8070d c8070d;
        int i9;
        long j8;
        long j9;
        InterfaceC5042c interfaceC5042c2;
        InterfaceC5040a interfaceC5040a2;
        if (abstractC3097c instanceof C8070d) {
            c8070d = (C8070d) abstractC3097c;
            int i10 = c8070d.f34021u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8070d.f34021u = i10 - Integer.MIN_VALUE;
                Object obj = c8070d.f34020t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c8070d.f34021u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    j8 = i8 * 1000;
                    interfaceC5042c.mo350c(new Integer(i8));
                    j9 = 0;
                    interfaceC5042c2 = interfaceC5042c;
                    interfaceC5040a2 = interfaceC5040a;
                    if (j9 < j8) {
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j8 = c8070d.f34019s;
                    j9 = c8070d.f34018r;
                    InterfaceC5042c interfaceC5042c3 = c8070d.f34017q;
                    InterfaceC5040a interfaceC5040a3 = c8070d.f34016p;
                    AbstractC4759u.m7881Y(obj);
                    interfaceC5042c2 = interfaceC5042c3;
                    interfaceC5040a2 = interfaceC5040a3;
                    if (((Boolean) interfaceC5040a2.mo15a()).booleanValue()) {
                        j9 += 100;
                    }
                    interfaceC5042c2.mo350c(new Integer((int) (((j8 - j9) + 999) / 1000)));
                    if (j9 < j8) {
                        c8070d.f34016p = interfaceC5040a2;
                        c8070d.f34017q = interfaceC5042c2;
                        c8070d.f34018r = j9;
                        c8070d.f34019s = j8;
                        c8070d.f34021u = 1;
                        if (AbstractC7635F.m13231l(100L, c8070d) == enumC2975a) {
                            return enumC2975a;
                        }
                        if (((Boolean) interfaceC5040a2.mo15a()).booleanValue()) {
                        }
                        interfaceC5042c2.mo350c(new Integer((int) (((j8 - j9) + 999) / 1000)));
                        if (j9 < j8) {
                            return C0900B.f3255a;
                        }
                    }
                }
            }
        }
        c8070d = new C8070d(abstractC3097c);
        Object obj2 = c8070d.f34020t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c8070d.f34021u;
        if (i9 != 0) {
        }
    }

    /* renamed from: Y */
    public static final void m11646Y(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11647Z(Context context, C5359i2 c5359i2, C5411w c5411w, Integer num, float f8, AbstractC3097c abstractC3097c) {
        C9799X4 c9799x4;
        int i8;
        if (abstractC3097c instanceof C9799X4) {
            c9799x4 = (C9799X4) abstractC3097c;
            int i9 = c9799x4.f41577q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9799x4.f41577q = i9 - Integer.MIN_VALUE;
                Object obj = c9799x4.f41576p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9799x4.f41577q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9808Y4 c9808y4 = new C9808Y4(c5359i2, c5411w, num, f8, context, null);
                    c9799x4.f41577q = 1;
                    obj = AbstractC7635F.m13218J(5000L, c9808y4, c9799x4);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C0900B.f3255a;
            }
        }
        c9799x4 = new C9799X4(abstractC3097c);
        Object obj2 = c9799x4.f41576p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9799x4.f41577q;
        if (i8 != 0) {
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0088  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11648a(String str, EnumC9062H4 enumC9062H4, InterfaceC7738q interfaceC7738q, C9132P2 c9132p2, C5155q c5155q, int i8, int i9) {
        int i10;
        C9132P2 c9132p22;
        int i11;
        int i12;
        boolean z8;
        C9132P2 c9132p23;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        AbstractC5444k.m9028h(interfaceC7738q, "modifier");
        c5155q.m8509a0(1191040004);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8516e(enumC9062H4.ordinal()) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i13 = i9 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            c9132p22 = c9132p2;
            i10 |= c5155q.m8520g(c9132p22) ? 2048 : 1024;
            i11 = i10;
            if ((i11 & 1171) == 1170 || !c5155q.m8487E()) {
                C9132P2 c9132p24 = i13 == 0 ? null : c9132p22;
                C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(interfaceC7738q, c9180u6.f38628i, AbstractC10513V.f44630a);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(interfaceC5040a);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                AbstractC4239F0.m7398b(enumC9062H4 != EnumC9062H4.f37943x ? m11640S(c9132p24) : AbstractC4002a.m7177s(), null, AbstractC6079e.m10221l(C7735n.f31624m, 40), c9180u6.f38620a, c5155q, 432, 0);
                c5155q.m8506Y(204456330);
                if (AbstractC7049p.m12354c1(str)) {
                    c5155q.m8506Y(-1633490746);
                    boolean m8520g = c5155q.m8520g(context) | ((i11 & 14) == 4);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = AbstractC9778V1.m15960v(context, str, null, null);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    z8 = true;
                    AbstractC7585p.m13184c((C10781h) m8497O, null, AbstractC6079e.f24408c, null, C1029i.f3680b, c5155q, 1573296, 4024);
                } else {
                    z8 = true;
                }
                c5155q.m8536q(false);
                c5155q.m8536q(z8);
                c9132p23 = c9132p24;
            } else {
                c5155q.m8500S();
                c9132p23 = c9132p22;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C5842z(str, enumC9062H4, interfaceC7738q, c9132p23, i8, i9);
                return;
            }
            return;
        }
        c9132p22 = c9132p2;
        i11 = i10;
        if ((i11 & 1171) == 1170) {
        }
        if (i13 == 0) {
        }
        C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
        Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(interfaceC7738q, c9180u62.f38628i, AbstractC10513V.f44630a);
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
        i12 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b2);
        InterfaceC1392l.f4899d.getClass();
        InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q, i12, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
        AbstractC4239F0.m7398b(enumC9062H4 != EnumC9062H4.f37943x ? m11640S(c9132p24) : AbstractC4002a.m7177s(), null, AbstractC6079e.m10221l(C7735n.f31624m, 40), c9180u62.f38620a, c5155q, 432, 0);
        c5155q.m8506Y(204456330);
        if (AbstractC7049p.m12354c1(str)) {
        }
        c5155q.m8536q(false);
        c5155q.m8536q(z8);
        c9132p23 = c9132p24;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: a0 */
    public static String m11649a0(C6680b2 c6680b2) {
        StringBuilder sb = new StringBuilder(c6680b2.mo11911h());
        for (int i8 = 0; i8 < c6680b2.mo11911h(); i8++) {
            byte mo11909a = c6680b2.mo11909a(i8);
            if (mo11909a == 34) {
                sb.append("\\\"");
            } else if (mo11909a == 39) {
                sb.append("\\'");
            } else if (mo11909a != 92) {
                switch (mo11909a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        sb.append("\\f");
                        break;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        sb.append("\\r");
                        break;
                    default:
                        if (mo11909a < 32 || mo11909a > 126) {
                            sb.append('\\');
                            sb.append((char) (((mo11909a >>> 6) & 3) + 48));
                            sb.append((char) (((mo11909a >>> 3) & 7) + 48));
                            sb.append((char) ((mo11909a & 7) + 48));
                            break;
                        } else {
                            sb.append((char) mo11909a);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0138, code lost:
    
        if (r15.f39081a == r5.f37946m) goto L59;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11650b(final C9181U7 c9181u7, final boolean z8, C5155q c5155q, int i8) {
        C9181U7 c9181u72;
        boolean z9;
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(766200096);
        int i9 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8522h(z8) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            z9 = z8;
        } else {
            final C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            EnumC9062H4 enumC9062H4 = EnumC9062H4.f37943x;
            EnumC9062H4 enumC9062H42 = c9181u7.f38639a;
            final boolean z10 = enumC9062H42 == enumC9062H4;
            Context applicationContext = ((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b)).getApplicationContext();
            c5155q.m8506Y(5004770);
            final C9193W1 c9193w1 = c9181u7.f38640b;
            boolean m8520g = c5155q.m8520g(c9193w1);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            String m15348p = c9193w1.m15348p();
            Boolean valueOf = Boolean.valueOf(c9193w1.m15346n().isEmpty());
            c5155q.m8506Y(-1746271574);
            boolean m8520g2 = c5155q.m8520g(c9193w1) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(applicationContext);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                m8497O2 = new C9589A0(c9193w1, applicationContext, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(c9193w1, m15348p, valueOf, (InterfaceC5044e) m8497O2, c5155q);
            final C9199W7 m15347o = c9193w1.m15347o();
            final List list = m15347o != null ? m15347o.f38775a : null;
            if (list == null) {
                list = C1157z.f3959m;
            }
            c5155q.m8506Y(5004770);
            int i10 = i9 & 14;
            boolean z11 = i10 == 4;
            Object m8497O3 = c5155q.m8497O();
            if (z11 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8552G(new C6971Q(c9181u7, 27, c9193w1));
                c5155q.m8525i0(m8497O3);
            }
            final InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) m8497O3;
            c5155q.m8536q(false);
            int i11 = ((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15632b() ? z8 ? 8 : 4 : z8 ? 6 : 3;
            List m2318d1 = z10 ? AbstractC1147p.m2318d1(C9466z1.f39970d, "New releases") : C9466z1.f39972f;
            C9271e3 c9271e3 = (C9271e3) AbstractC5157r.m8606z(ListeningService.f26593C, c5155q).getValue();
            if (c9271e3 != null) {
            }
            c9271e3 = null;
            FillElement fillElement = AbstractC6079e.f24408c;
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, AbstractC9778V1.f41432j, 7);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = (i10 == 4) | c5155q.m8524i(m2318d1) | c5155q.m8522h(z10) | c5155q.m8520g(c9271e3) | c5155q.m8520g(c9180u6) | c5155q.m8524i(list) | ((i9 & 112) == 32) | c5155q.m8520g(c9193w1) | c5155q.m8520g(interfaceC5113U0) | c5155q.m8516e(i11) | c5155q.m8524i(m15347o);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i || m8497O4 == obj) {
                final List list2 = m2318d1;
                final int i12 = i11;
                final C9271e3 c9271e32 = c9271e3;
                Object obj2 = new InterfaceC5042c() { // from class: l5.v0
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        C9181U7 c9181u73 = c9181u7;
                        AbstractC0203L.m501b(interfaceC0425y, "top", new C6928a(new C9616D0(0, c9181u73), true, 1363999924), 2);
                        List list3 = list2;
                        boolean z12 = z10;
                        AbstractC0203L.m501b(interfaceC0425y, "categories", new C6928a(new C9634F0(list3, c9181u73, z12), true, -534195029), 2);
                        C9271e3 c9271e33 = C9271e3.this;
                        C9180U6 c9180u62 = c9180u6;
                        if (c9271e33 != null) {
                            AbstractC0203L.m501b(interfaceC0425y, "now-playing", new C6928a(new C3947s(c9181u73, c9271e33, z12, c9180u62, 6), true, -852898865), 2);
                        }
                        List list4 = list;
                        boolean isEmpty = list4.isEmpty();
                        boolean z13 = z8;
                        if (!isEmpty) {
                            AbstractC0203L.m501b(interfaceC0425y, "featured", new C6928a(new C9634F0(c9181u73, z13, list4, 1), true, -670152442), 2);
                        }
                        C9193W1 c9193w12 = c9193w1;
                        if (c9193w12.m15346n().isEmpty()) {
                            AbstractC0203L.m501b(interfaceC0425y, "status", new C6928a(new C4081I1(c9193w12, c9180u62, z12), true, 53137991), 2);
                        }
                        InterfaceC5113U0 interfaceC5113U02 = interfaceC5113U0;
                        boolean isEmpty2 = ((List) interfaceC5113U02.getValue()).isEmpty();
                        int i13 = i12;
                        if (!isEmpty2) {
                            AbstractC0203L.m501b(interfaceC0425y, "continue", new C6928a(new C9643G0(c9181u73, i13, interfaceC5113U02, 0), true, 776428424), 2);
                        }
                        C9199W7 c9199w7 = m15347o;
                        if (z12) {
                            AbstractC0203L.m501b(interfaceC0425y, "playlists", new C6928a(new C9616D0(3, c9181u73), true, 1499718857), 2);
                            AbstractC0203L.m501b(interfaceC0425y, "mixes", new C6928a(new C9652H0(c9181u73, c9193w12), true, -1566539200), 2);
                            AbstractC0203L.m501b(interfaceC0425y, "albums", new C6928a(new C9598B0(c9181u73, c9199w7, i13, 5), true, -1317260799), 2);
                            AbstractC0203L.m501b(interfaceC0425y, "tracks", new C6928a(new C9598B0(c9181u73, c9199w7, i13, 0), true, -1067982398), 2);
                            AbstractC0203L.m501b(interfaceC0425y, "artists", new C6928a(new C9598B0(c9181u73, c9199w7, i13, 1), true, -818703997), 2);
                        } else {
                            AbstractC0203L.m501b(interfaceC0425y, "recent", new C6928a(new C9598B0(c9181u73, c9199w7, i13, 2), true, 518982418), 2);
                            if (c9199w7 != null) {
                                AbstractC0203L.m501b(interfaceC0425y, "catalogues", new C6928a(new C9607C0(c9181u73, z13, 0), true, 410252397), 2);
                            }
                            AbstractC0203L.m501b(interfaceC0425y, "science-fiction", new C6928a(new C9598B0(c9181u73, c9199w7, i13, 3), true, -757949879), 2);
                            AbstractC0203L.m501b(interfaceC0425y, "mystery", new C6928a(new C9598B0(c9181u73, c9199w7, i13, 4), true, -56015286), 2);
                        }
                        return C0900B.f3255a;
                    }
                };
                c9181u72 = c9181u7;
                z9 = z8;
                c5155q.m8525i0(obj2);
                m8497O4 = obj2;
            } else {
                c9181u72 = c9181u7;
                z9 = z8;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(fillElement, c9181u72.f38657s, m10192c, null, null, null, false, (InterfaceC5042c) m8497O4, c5155q, 390, 248);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10024w0(i8, 0, c9181u72, z9);
        }
    }

    /* renamed from: b0 */
    public static boolean m11651b0(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(62:15|(1:17)(1:146)|18|(1:20)(1:145)|21|(50:23|(2:25|(1:27))(1:143)|29|30|(5:127|128|129|(1:139)(1:137)|138)|33|(1:126)|36|(1:38)|39|(1:41)|42|(1:125)(1:45)|46|(2:48|(2:50|(22:54|(1:123)(1:58)|59|(1:61)|62|(3:118|(1:120)(1:122)|121)(1:65)|66|(7:105|(1:107)(1:117)|(1:109)(1:116)|110|(2:113|111)|114|115)(1:69)|70|(1:72)(2:97|(1:104)(1:(1:102)(1:103)))|73|(1:75)(1:96)|76|(1:95)(1:79)|80|(1:82)(1:94)|83|84|(1:86)|87|(1:93)(1:91)|92)))|124|(1:56)|123|59|(0)|62|(0)|118|(0)(0)|121|66|(0)|105|(0)(0)|(0)(0)|110|(1:111)|114|115|70|(0)(0)|73|(0)(0)|76|(0)|95|80|(0)(0)|83|84|(0)|87|(1:89)|93|92)(1:144)|142|30|(0)|127|128|129|(1:131)|139|138|33|(0)|126|36|(0)|39|(0)|42|(0)|125|46|(0)|124|(0)|123|59|(0)|62|(0)|118|(0)(0)|121|66|(0)|105|(0)(0)|(0)(0)|110|(1:111)|114|115|70|(0)(0)|73|(0)(0)|76|(0)|95|80|(0)(0)|83|84|(0)|87|(0)|93|92) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x00b5, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (p320k5.C9042F2.f37834d.contains(r4) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0294 A[LOOP:0: B:111:0x028e->B:113:0x0294, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0310 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b9  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11652c(final C9181U7 c9181u7, C5155q c5155q, int i8) {
        char c6;
        String str;
        final String m15314k;
        boolean m15184o;
        boolean m8520g;
        Object m8497O;
        C5112U c5112u;
        boolean m8520g2;
        Object m8497O2;
        final boolean z8;
        Object m8497O3;
        C5130d0 c5130d0;
        Object m8497O4;
        C9193W1 c9193w1;
        boolean m8520g3;
        Object m8497O5;
        boolean z9;
        C9193W1 c9193w12;
        String str2;
        C5130d0 c5130d02;
        boolean z10;
        List list;
        C5130d0 c5130d03;
        boolean m8516e;
        Object m8497O6;
        List list2;
        List list3;
        boolean m8520g4;
        Object m8497O7;
        List list4;
        Iterator it;
        String str3;
        boolean z11;
        Object m8497O8;
        C5112U c5112u2;
        boolean m8524i;
        Object m8497O9;
        C5155q c5155q2;
        C9181U7 c9181u72;
        int i9;
        c5155q.m8509a0(-521556019);
        int i10 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2);
        if ((i10 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i9 = 0;
        } else {
            final Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            final C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            boolean z12 = c9181u7.f38639a == EnumC9062H4.f37943x;
            List m2318d1 = z12 ? AbstractC1147p.m2318d1(C9466z1.f39970d, "New releases") : C9466z1.f39972f;
            String str4 = (String) c9181u7.f38662x.getValue();
            if (str4 != null) {
                if (m2318d1.contains(str4)) {
                    c6 = 2;
                } else {
                    c6 = 2;
                    if (z12) {
                    }
                }
                str = str4;
                m15314k = c9181u7.m15314k();
                m15184o = AbstractC9053G4.m15184o(m15314k);
                c5155q.m8506Y(5004770);
                m8520g = c5155q.m8520g(m15314k);
                m8497O = c5155q.m8497O();
                c5112u = C5145l.f20694a;
                if (!m8520g || m8497O == c5112u) {
                    String obj = AbstractC7049p.m12333E1(m15314k).toString();
                    AbstractC5444k.m9028h(obj, "<this>");
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, obj);
                    C12505z c12505z = c12504y.m19777d();
                    m8497O = (c12505z == null && c12505z.f52741j && c12505z.f52733b.length() == 0 && c12505z.f52734c.length() == 0) ? c12505z : null;
                    c5155q.m8525i0(m8497O);
                }
                final C12505z c12505z2 = (C12505z) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                m8520g2 = c5155q.m8520g(m15314k);
                m8497O2 = c5155q.m8497O();
                if (!m8520g2 || m8497O2 == c5112u) {
                    m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q.m8525i0(m8497O2);
                }
                final InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                c5155q.m8536q(false);
                z8 = z12;
                Object[] objArr = new Object[0];
                c5155q.m8506Y(1849434622);
                m8497O3 = c5155q.m8497O();
                if (m8497O3 == c5112u) {
                    m8497O3 = new C9405s3(10);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                final List list5 = m2318d1;
                c5130d0 = (C5130d0) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O3, c5155q, 3072, 6);
                m8497O4 = c5155q.m8497O();
                if (m8497O4 == c5112u) {
                    m8497O4 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                }
                final C10207e c10207e = ((C5171y) m8497O4).f20858m;
                Integer valueOf = Integer.valueOf(c5130d0.m8389f());
                Object[] objArr2 = new Object[4];
                objArr2[0] = c9181u7;
                objArr2[1] = m15314k;
                objArr2[c6] = str;
                objArr2[3] = valueOf;
                c5155q.m8506Y(-1224400529);
                boolean m8522h = c5155q.m8522h(m15184o) | c5155q.m8520g(m15314k);
                c9193w1 = c9181u7.f38640b;
                m8520g3 = m8522h | c5155q.m8520g(c9193w1) | c5155q.m8520g(str) | c5155q.m8520g(c5130d0);
                m8497O5 = c5155q.m8497O();
                if (!m8520g3 || m8497O5 == c5112u) {
                    String str5 = str;
                    m8497O5 = new C9670J0(m15184o, m15314k, c9193w1, str5, c5130d0, null);
                    z9 = m15184o;
                    c9193w12 = c9193w1;
                    str2 = str5;
                    c5130d02 = c5130d0;
                    c5155q.m8525i0(m8497O5);
                } else {
                    c9193w12 = c9193w1;
                    z9 = m15184o;
                    str2 = str;
                    c5130d02 = c5130d0;
                }
                final C5130d0 c5130d04 = c5130d02;
                c5155q.m8536q(false);
                AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O5, c5155q);
                if (!z9) {
                    c9193w12.getClass();
                    C9059H1 c9059h1 = (C9059H1) c9193w12.f38741o.getValue();
                    if (c9059h1 != null) {
                        if (AbstractC5444k.m9023c(c9059h1.f37918a, AbstractC7049p.m12333E1(m15314k).toString()) && AbstractC5444k.m9023c(c9059h1.f37919b, str2)) {
                            z10 = true;
                            boolean z13 = z10 || ((Boolean) c9193w12.f38747u.getValue()).booleanValue();
                            list = C1157z.f3959m;
                            if (z10) {
                                list = (List) c9193w12.f38745s.getValue();
                            }
                            final boolean z14 = z10;
                            c5130d03 = c9181u7.f38663y;
                            int m8389f = c5130d03.m8389f();
                            final boolean z15 = z13;
                            c5155q.m8506Y(-1633490746);
                            m8516e = c5155q.m8516e(m8389f) | c5155q.m8520g(list);
                            m8497O6 = c5155q.m8497O();
                            if (!m8516e || m8497O6 == c5112u) {
                                if (c5130d03.m8389f() == 3) {
                                    list2 = list;
                                    m8497O6 = AbstractC1147p.m2324j1(list, new C9661I0(1));
                                } else {
                                    list2 = list;
                                    m8497O6 = list2;
                                }
                                c5155q.m8525i0(m8497O6);
                            } else {
                                list2 = list;
                            }
                            list3 = (List) m8497O6;
                            c5155q.m8536q(false);
                            C9199W7 m15347o = c9193w12.m15347o();
                            c5155q.m8506Y(5004770);
                            m8520g4 = c5155q.m8520g(m15347o);
                            m8497O7 = c5155q.m8497O();
                            if (!m8520g4 || m8497O7 == c5112u) {
                                C9199W7 m15347o2 = c9193w12.m15347o();
                                List list6 = m15347o2 != null ? m15347o2.f38775a : null;
                                List list7 = list6 == null ? list : list6;
                                list4 = list3;
                                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list7, 10));
                                it = list7.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C9132P2) it.next()).f38352c);
                                }
                                m8497O7 = AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList), 6);
                                c5155q.m8525i0(m8497O7);
                            } else {
                                list4 = list3;
                            }
                            final List list8 = (List) m8497O7;
                            c5155q.m8536q(false);
                            if (!z8) {
                                str3 = "AUDIOBOOKS";
                            } else if (AbstractC1147p.m2294F0(C9042F2.f37834d, str2) || AbstractC5444k.m9023c(str2, "New releases")) {
                                str3 = "TRACKS";
                            } else if (str2 != null) {
                                str3 = str2.toUpperCase(Locale.ROOT);
                                AbstractC5444k.m9027g(str3, "toUpperCase(...)");
                            } else {
                                str3 = "TITLES";
                            }
                            Integer valueOf2 = Integer.valueOf(c5130d03.m8389f());
                            Object[] objArr3 = new Object[4];
                            objArr3[0] = c9181u7;
                            objArr3[1] = m15314k;
                            objArr3[c6] = str2;
                            objArr3[3] = valueOf2;
                            c5155q.m8506Y(5004770);
                            int i11 = i10 & 14;
                            final String str6 = str3;
                            z11 = i11 == 4;
                            m8497O8 = c5155q.m8497O();
                            if (!z11 || m8497O8 == c5112u) {
                                c5112u2 = c5112u;
                                m8497O8 = new C9679K0(c9181u7, null);
                                c5155q.m8525i0(m8497O8);
                            } else {
                                c5112u2 = c5112u;
                            }
                            c5155q.m8536q(false);
                            AbstractC5157r.m8590j(objArr3, (InterfaceC5044e) m8497O8, c5155q);
                            C0494b c0494b = new C0494b(((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15632b() ? 72 : 100);
                            InterfaceC7738q m549k = AbstractC0220b.m549k(AbstractC6079e.f24408c);
                            float f8 = 16;
                            C0253r0 m10192c = AbstractC6075a.m10192c(f8, 0.0f, f8, AbstractC9778V1.f41432j, 2);
                            C0230g m577h = AbstractC0240l.m577h(12);
                            C0230g m577h2 = AbstractC0240l.m577h(8);
                            c5155q.m8506Y(-1224400529);
                            boolean m8520g5 = c5155q.m8520g(m15314k) | c5155q.m8522h(z8) | (i11 == 4) | c5155q.m8522h(z9) | c5155q.m8524i(c12505z2) | c5155q.m8524i(c10207e) | c5155q.m8524i(context) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c9193w12) | c5155q.m8520g(c9180u6) | c5155q.m8520g(str2) | c5155q.m8524i(list8) | c5155q.m8524i(list5) | c5155q.m8522h(z15);
                            final List list9 = list2;
                            boolean m8524i2 = m8520g5 | c5155q.m8524i(list9) | c5155q.m8520g(str6);
                            final List list10 = list4;
                            m8524i = m8524i2 | c5155q.m8524i(list10) | c5155q.m8522h(z14) | c5155q.m8520g(c5130d04);
                            m8497O9 = c5155q.m8497O();
                            if (!m8524i || m8497O9 == c5112u2) {
                                final boolean z16 = z9;
                                final String str7 = str2;
                                final C9193W1 c9193w13 = c9193w12;
                                m8497O9 = new InterfaceC5042c() { // from class: l5.x0
                                    @Override // p186V6.InterfaceC5042c
                                    /* renamed from: c */
                                    public final Object mo350c(Object obj2) {
                                        C0507o c0507o = (C0507o) obj2;
                                        AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                                        C9906j c9906j = new C9906j(10);
                                        String str8 = m15314k;
                                        C9181U7 c9181u73 = c9181u7;
                                        C10207e c10207e2 = c10207e;
                                        String str9 = str6;
                                        boolean z17 = z8;
                                        boolean z18 = z16;
                                        C12505z c12505z3 = c12505z2;
                                        C10207e c10207e3 = c10207e2;
                                        Context context2 = context;
                                        InterfaceC5122Z interfaceC5122Z2 = interfaceC5122Z;
                                        C9193W1 c9193w14 = c9193w13;
                                        C9180U6 c9180u62 = c9180u6;
                                        String str10 = str7;
                                        List list11 = list8;
                                        List list12 = list5;
                                        boolean z19 = z15;
                                        List list13 = list9;
                                        AbstractC0165m.m409u(c0507o, "head", c9906j, new C6928a(new C9750S0(str8, z17, c9181u73, z18, c12505z3, c10207e3, context2, interfaceC5122Z2, c9193w14, c9180u62, str10, list11, list12, z19, list13, str9), true, -474547237), 4);
                                        if (!z18) {
                                            C9759T0 c9759t0 = C9759T0.f41283t;
                                            List list14 = list10;
                                            c0507o.m1269r(list14.size(), new C7295r1(13, list14), new C7295r1(14, list14, false), new C6928a(new C4158j0(list14, c9193w14, c9181u73, 6), true, 699646206));
                                            boolean z20 = z14;
                                            if (z20 && ((String) c9193w14.f38752z.getValue()) != null) {
                                                C9906j c9906j2 = new C9906j(11);
                                                C3869c1 c3869c1 = new C3869c1(list13, c5130d04, c10207e3, c9193w14, 17);
                                                c10207e3 = c10207e3;
                                                c9193w14 = c9193w14;
                                                AbstractC0165m.m409u(c0507o, "retry", c9906j2, new C6928a(c3869c1, true, 1033828561), 4);
                                            } else if (z20 && list13.isEmpty() && !z19) {
                                                AbstractC0165m.m409u(c0507o, null, new C9906j(12), new C6928a(new C9669J(2, c9180u62), true, 419934138), 5);
                                            }
                                            if (z20 && ((Boolean) c9193w14.f38749w.getValue()).booleanValue() && ((String) c9193w14.f38752z.getValue()) == null) {
                                                AbstractC0165m.m409u(c0507o, "next", new C9906j(13), new C6928a(new C4801z(list13, str8, str10, c9193w14, c9180u62, c10207e3), true, -1170386296), 4);
                                            }
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q2 = c5155q;
                                c9181u72 = c9181u7;
                                c5155q2.m8525i0(m8497O9);
                            } else {
                                c9181u72 = c9181u7;
                                c5155q2 = c5155q;
                            }
                            i9 = 0;
                            c5155q2.m8536q(false);
                            AbstractC4881d.m8095b(c0494b, m549k, c9181u72.f38658t, m10192c, m577h2, m577h, null, false, (InterfaceC5042c) m8497O9, c5155q2, 1772544, 400);
                        }
                    }
                }
                z10 = false;
                if (z10) {
                }
                list = C1157z.f3959m;
                if (z10) {
                }
                final boolean z142 = z10;
                c5130d03 = c9181u7.f38663y;
                int m8389f2 = c5130d03.m8389f();
                final boolean z152 = z13;
                c5155q.m8506Y(-1633490746);
                m8516e = c5155q.m8516e(m8389f2) | c5155q.m8520g(list);
                m8497O6 = c5155q.m8497O();
                if (m8516e) {
                }
                if (c5130d03.m8389f() == 3) {
                }
                c5155q.m8525i0(m8497O6);
                list3 = (List) m8497O6;
                c5155q.m8536q(false);
                C9199W7 m15347o3 = c9193w12.m15347o();
                c5155q.m8506Y(5004770);
                m8520g4 = c5155q.m8520g(m15347o3);
                m8497O7 = c5155q.m8497O();
                if (m8520g4) {
                }
                C9199W7 m15347o22 = c9193w12.m15347o();
                if (m15347o22 != null) {
                }
                List list72 = list6 == null ? list : list6;
                list4 = list3;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list72, 10));
                it = list72.iterator();
                while (it.hasNext()) {
                }
                m8497O7 = AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList2), 6);
                c5155q.m8525i0(m8497O7);
                final List list82 = (List) m8497O7;
                c5155q.m8536q(false);
                if (!z8) {
                }
                Integer valueOf22 = Integer.valueOf(c5130d03.m8389f());
                Object[] objArr32 = new Object[4];
                objArr32[0] = c9181u7;
                objArr32[1] = m15314k;
                objArr32[c6] = str2;
                objArr32[3] = valueOf22;
                c5155q.m8506Y(5004770);
                int i112 = i10 & 14;
                final String str62 = str3;
                if (i112 == 4) {
                }
                m8497O8 = c5155q.m8497O();
                if (z11) {
                }
                c5112u2 = c5112u;
                m8497O8 = new C9679K0(c9181u7, null);
                c5155q.m8525i0(m8497O8);
                c5155q.m8536q(false);
                AbstractC5157r.m8590j(objArr32, (InterfaceC5044e) m8497O8, c5155q);
                C0494b c0494b2 = new C0494b(((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15632b() ? 72 : 100);
                InterfaceC7738q m549k2 = AbstractC0220b.m549k(AbstractC6079e.f24408c);
                float f82 = 16;
                C0253r0 m10192c2 = AbstractC6075a.m10192c(f82, 0.0f, f82, AbstractC9778V1.f41432j, 2);
                C0230g m577h3 = AbstractC0240l.m577h(12);
                C0230g m577h22 = AbstractC0240l.m577h(8);
                c5155q.m8506Y(-1224400529);
                boolean m8520g52 = c5155q.m8520g(m15314k) | c5155q.m8522h(z8) | (i112 == 4) | c5155q.m8522h(z9) | c5155q.m8524i(c12505z2) | c5155q.m8524i(c10207e) | c5155q.m8524i(context) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c9193w12) | c5155q.m8520g(c9180u6) | c5155q.m8520g(str2) | c5155q.m8524i(list82) | c5155q.m8524i(list5) | c5155q.m8522h(z152);
                final List list92 = list2;
                boolean m8524i22 = m8520g52 | c5155q.m8524i(list92) | c5155q.m8520g(str62);
                final List list102 = list4;
                m8524i = m8524i22 | c5155q.m8524i(list102) | c5155q.m8522h(z142) | c5155q.m8520g(c5130d04);
                m8497O9 = c5155q.m8497O();
                if (m8524i) {
                }
                final boolean z162 = z9;
                final String str72 = str2;
                final C9193W1 c9193w132 = c9193w12;
                m8497O9 = new InterfaceC5042c() { // from class: l5.x0
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj2) {
                        C0507o c0507o = (C0507o) obj2;
                        AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                        C9906j c9906j = new C9906j(10);
                        String str8 = m15314k;
                        C9181U7 c9181u73 = c9181u7;
                        C10207e c10207e2 = c10207e;
                        String str9 = str62;
                        boolean z17 = z8;
                        boolean z18 = z162;
                        C12505z c12505z3 = c12505z2;
                        C10207e c10207e3 = c10207e2;
                        Context context2 = context;
                        InterfaceC5122Z interfaceC5122Z2 = interfaceC5122Z;
                        C9193W1 c9193w14 = c9193w132;
                        C9180U6 c9180u62 = c9180u6;
                        String str10 = str72;
                        List list11 = list82;
                        List list12 = list5;
                        boolean z19 = z152;
                        List list13 = list92;
                        AbstractC0165m.m409u(c0507o, "head", c9906j, new C6928a(new C9750S0(str8, z17, c9181u73, z18, c12505z3, c10207e3, context2, interfaceC5122Z2, c9193w14, c9180u62, str10, list11, list12, z19, list13, str9), true, -474547237), 4);
                        if (!z18) {
                            C9759T0 c9759t0 = C9759T0.f41283t;
                            List list14 = list102;
                            c0507o.m1269r(list14.size(), new C7295r1(13, list14), new C7295r1(14, list14, false), new C6928a(new C4158j0(list14, c9193w14, c9181u73, 6), true, 699646206));
                            boolean z20 = z142;
                            if (z20 && ((String) c9193w14.f38752z.getValue()) != null) {
                                C9906j c9906j2 = new C9906j(11);
                                C3869c1 c3869c1 = new C3869c1(list13, c5130d04, c10207e3, c9193w14, 17);
                                c10207e3 = c10207e3;
                                c9193w14 = c9193w14;
                                AbstractC0165m.m409u(c0507o, "retry", c9906j2, new C6928a(c3869c1, true, 1033828561), 4);
                            } else if (z20 && list13.isEmpty() && !z19) {
                                AbstractC0165m.m409u(c0507o, null, new C9906j(12), new C6928a(new C9669J(2, c9180u62), true, 419934138), 5);
                            }
                            if (z20 && ((Boolean) c9193w14.f38749w.getValue()).booleanValue() && ((String) c9193w14.f38752z.getValue()) == null) {
                                AbstractC0165m.m409u(c0507o, "next", new C9906j(13), new C6928a(new C4801z(list13, str8, str10, c9193w14, c9180u62, c10207e3), true, -1170386296), 4);
                            }
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q2 = c5155q;
                c9181u72 = c9181u7;
                c5155q2.m8525i0(m8497O9);
                i9 = 0;
                c5155q2.m8536q(false);
                AbstractC4881d.m8095b(c0494b2, m549k2, c9181u72.f38658t, m10192c2, m577h22, m577h3, null, false, (InterfaceC5042c) m8497O9, c5155q2, 1772544, 400);
            } else {
                c6 = 2;
            }
            str = null;
            m15314k = c9181u7.m15314k();
            m15184o = AbstractC9053G4.m15184o(m15314k);
            c5155q.m8506Y(5004770);
            m8520g = c5155q.m8520g(m15314k);
            m8497O = c5155q.m8497O();
            c5112u = C5145l.f20694a;
            if (!m8520g) {
            }
            String obj2 = AbstractC7049p.m12333E1(m15314k).toString();
            AbstractC5444k.m9028h(obj2, "<this>");
            C12504y c12504y2 = new C12504y();
            c12504y2.m19782i(null, obj2);
            C12505z c12505z3 = c12504y2.m19777d();
            if (c12505z3 == null) {
            }
            c5155q.m8525i0(m8497O);
            final C12505z c12505z22 = (C12505z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            m8520g2 = c5155q.m8520g(m15314k);
            m8497O2 = c5155q.m8497O();
            if (!m8520g2) {
            }
            m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            c5155q.m8525i0(m8497O2);
            final InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            z8 = z12;
            Object[] objArr4 = new Object[0];
            c5155q.m8506Y(1849434622);
            m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
            }
            c5155q.m8536q(false);
            final List list52 = m2318d1;
            c5130d0 = (C5130d0) AbstractC3489c.m6472m0(objArr4, null, (InterfaceC5040a) m8497O3, c5155q, 3072, 6);
            m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
            }
            final C10207e c10207e2 = ((C5171y) m8497O4).f20858m;
            Integer valueOf3 = Integer.valueOf(c5130d0.m8389f());
            Object[] objArr22 = new Object[4];
            objArr22[0] = c9181u7;
            objArr22[1] = m15314k;
            objArr22[c6] = str;
            objArr22[3] = valueOf3;
            c5155q.m8506Y(-1224400529);
            boolean m8522h2 = c5155q.m8522h(m15184o) | c5155q.m8520g(m15314k);
            c9193w1 = c9181u7.f38640b;
            m8520g3 = m8522h2 | c5155q.m8520g(c9193w1) | c5155q.m8520g(str) | c5155q.m8520g(c5130d0);
            m8497O5 = c5155q.m8497O();
            if (m8520g3) {
            }
            String str52 = str;
            m8497O5 = new C9670J0(m15184o, m15314k, c9193w1, str52, c5130d0, null);
            z9 = m15184o;
            c9193w12 = c9193w1;
            str2 = str52;
            c5130d02 = c5130d0;
            c5155q.m8525i0(m8497O5);
            final C5130d0 c5130d042 = c5130d02;
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr22, (InterfaceC5044e) m8497O5, c5155q);
            if (!z9) {
            }
            z10 = false;
            if (z10) {
            }
            list = C1157z.f3959m;
            if (z10) {
            }
            final boolean z1422 = z10;
            c5130d03 = c9181u7.f38663y;
            int m8389f22 = c5130d03.m8389f();
            final boolean z1522 = z13;
            c5155q.m8506Y(-1633490746);
            m8516e = c5155q.m8516e(m8389f22) | c5155q.m8520g(list);
            m8497O6 = c5155q.m8497O();
            if (m8516e) {
            }
            if (c5130d03.m8389f() == 3) {
            }
            c5155q.m8525i0(m8497O6);
            list3 = (List) m8497O6;
            c5155q.m8536q(false);
            C9199W7 m15347o32 = c9193w12.m15347o();
            c5155q.m8506Y(5004770);
            m8520g4 = c5155q.m8520g(m15347o32);
            m8497O7 = c5155q.m8497O();
            if (m8520g4) {
            }
            C9199W7 m15347o222 = c9193w12.m15347o();
            if (m15347o222 != null) {
            }
            List list722 = list6 == null ? list : list6;
            list4 = list3;
            ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(list722, 10));
            it = list722.iterator();
            while (it.hasNext()) {
            }
            m8497O7 = AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList22), 6);
            c5155q.m8525i0(m8497O7);
            final List list822 = (List) m8497O7;
            c5155q.m8536q(false);
            if (!z8) {
            }
            Integer valueOf222 = Integer.valueOf(c5130d03.m8389f());
            Object[] objArr322 = new Object[4];
            objArr322[0] = c9181u7;
            objArr322[1] = m15314k;
            objArr322[c6] = str2;
            objArr322[3] = valueOf222;
            c5155q.m8506Y(5004770);
            int i1122 = i10 & 14;
            final String str622 = str3;
            if (i1122 == 4) {
            }
            m8497O8 = c5155q.m8497O();
            if (z11) {
            }
            c5112u2 = c5112u;
            m8497O8 = new C9679K0(c9181u7, null);
            c5155q.m8525i0(m8497O8);
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr322, (InterfaceC5044e) m8497O8, c5155q);
            C0494b c0494b22 = new C0494b(((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15632b() ? 72 : 100);
            InterfaceC7738q m549k22 = AbstractC0220b.m549k(AbstractC6079e.f24408c);
            float f822 = 16;
            C0253r0 m10192c22 = AbstractC6075a.m10192c(f822, 0.0f, f822, AbstractC9778V1.f41432j, 2);
            C0230g m577h32 = AbstractC0240l.m577h(12);
            C0230g m577h222 = AbstractC0240l.m577h(8);
            c5155q.m8506Y(-1224400529);
            boolean m8520g522 = c5155q.m8520g(m15314k) | c5155q.m8522h(z8) | (i1122 == 4) | c5155q.m8522h(z9) | c5155q.m8524i(c12505z22) | c5155q.m8524i(c10207e2) | c5155q.m8524i(context) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(c9193w12) | c5155q.m8520g(c9180u6) | c5155q.m8520g(str2) | c5155q.m8524i(list822) | c5155q.m8524i(list52) | c5155q.m8522h(z1522);
            final List list922 = list2;
            boolean m8524i222 = m8520g522 | c5155q.m8524i(list922) | c5155q.m8520g(str622);
            final List list1022 = list4;
            m8524i = m8524i222 | c5155q.m8524i(list1022) | c5155q.m8522h(z1422) | c5155q.m8520g(c5130d042);
            m8497O9 = c5155q.m8497O();
            if (m8524i) {
            }
            final boolean z1622 = z9;
            final String str722 = str2;
            final C9193W1 c9193w1322 = c9193w12;
            m8497O9 = new InterfaceC5042c() { // from class: l5.x0
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj22) {
                    C0507o c0507o = (C0507o) obj22;
                    AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                    C9906j c9906j = new C9906j(10);
                    String str8 = m15314k;
                    C9181U7 c9181u73 = c9181u7;
                    C10207e c10207e22 = c10207e2;
                    String str9 = str622;
                    boolean z17 = z8;
                    boolean z18 = z1622;
                    C12505z c12505z32 = c12505z22;
                    C10207e c10207e3 = c10207e22;
                    Context context2 = context;
                    InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z2;
                    C9193W1 c9193w14 = c9193w1322;
                    C9180U6 c9180u62 = c9180u6;
                    String str10 = str722;
                    List list11 = list822;
                    List list12 = list52;
                    boolean z19 = z1522;
                    List list13 = list922;
                    AbstractC0165m.m409u(c0507o, "head", c9906j, new C6928a(new C9750S0(str8, z17, c9181u73, z18, c12505z32, c10207e3, context2, interfaceC5122Z22, c9193w14, c9180u62, str10, list11, list12, z19, list13, str9), true, -474547237), 4);
                    if (!z18) {
                        C9759T0 c9759t0 = C9759T0.f41283t;
                        List list14 = list1022;
                        c0507o.m1269r(list14.size(), new C7295r1(13, list14), new C7295r1(14, list14, false), new C6928a(new C4158j0(list14, c9193w14, c9181u73, 6), true, 699646206));
                        boolean z20 = z1422;
                        if (z20 && ((String) c9193w14.f38752z.getValue()) != null) {
                            C9906j c9906j2 = new C9906j(11);
                            C3869c1 c3869c1 = new C3869c1(list13, c5130d042, c10207e3, c9193w14, 17);
                            c10207e3 = c10207e3;
                            c9193w14 = c9193w14;
                            AbstractC0165m.m409u(c0507o, "retry", c9906j2, new C6928a(c3869c1, true, 1033828561), 4);
                        } else if (z20 && list13.isEmpty() && !z19) {
                            AbstractC0165m.m409u(c0507o, null, new C9906j(12), new C6928a(new C9669J(2, c9180u62), true, 419934138), 5);
                        }
                        if (z20 && ((Boolean) c9193w14.f38749w.getValue()).booleanValue() && ((String) c9193w14.f38752z.getValue()) == null) {
                            AbstractC0165m.m409u(c0507o, "next", new C9906j(13), new C6928a(new C4801z(list13, str8, str10, c9193w14, c9180u62, c10207e3), true, -1170386296), 4);
                        }
                    }
                    return C0900B.f3255a;
                }
            };
            c5155q2 = c5155q;
            c9181u72 = c9181u7;
            c5155q2.m8525i0(m8497O9);
            i9 = 0;
            c5155q2.m8536q(false);
            AbstractC4881d.m8095b(c0494b22, m549k22, c9181u72.f38658t, m10192c22, m577h222, m577h32, null, false, (InterfaceC5042c) m8497O9, c5155q2, 1772544, 400);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u72, i8, i9);
        }
    }

    /* renamed from: d */
    public static final void m11653d(C9181U7 c9181u7, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        C9181U7 c9181u72;
        C9180U6 c9180u6;
        C9181U7 c9181u73 = c9181u7;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1947653764);
        int i9 = i8 | (c5155q2.m8520g(c9181u73) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q2.m8506Y(5004770);
            int i10 = i9 & 14;
            boolean z8 = i10 == 4;
            Object m8497O2 = c5155q2.m8497O();
            if (z8 || m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S("", C5112U.f20651r);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            C7521b c7521b = new C7521b(3);
            c5155q2.m8506Y(-1224400529);
            boolean m8524i = c5155q2.m8524i(c10207e) | c5155q2.m8524i(context) | (i10 == 4) | c5155q2.m8520g(interfaceC5122Z2);
            Object m8497O3 = c5155q2.m8497O();
            if (m8524i || m8497O3 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                C2657w c2657w = new C2657w(c10207e, c9181u73, context, interfaceC5122Z, 18);
                c9181u72 = c9181u73;
                c5155q2.m8525i0(c2657w);
                m8497O3 = c2657w;
            } else {
                c9181u72 = c9181u73;
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q2.m8536q(false);
            C6922j m6382Y = AbstractC3488b.m6382Y(c7521b, (InterfaceC5042c) m8497O3, c5155q2, 0);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 12, 1);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31611y, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10199j);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            EnumC9062H4 enumC9062H4 = EnumC9062H4.f37943x;
            EnumC9062H4 enumC9062H42 = c9181u72.f38639a;
            boolean z9 = enumC9062H42 == enumC9062H4;
            List m2345h0 = z9 ? AbstractC1148q.m2345h0("YouTube Music", "Audius", "AudioAZ", "Deezer", "Bandcamp", "Internet Archive") : C9466z1.f39972f;
            InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
            AbstractC4237E3.m7395b(AbstractC4069E1.m7231q(enumC9062H42.m15198a(), m2345h0.size(), " SOURCES · "), null, c9180u62.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1572864, 65530);
            AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(m2345h0, " · ", null, null, 0, null, null, 62), null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1572864, 65530);
            c5155q2 = c5155q;
            c5155q2.m8506Y(1618943146);
            if (z9) {
                c9180u6 = c9180u62;
                AbstractC4237E3.m7395b("Find artists, albums and playlists through YouTube Music and Deezer. Frog-Source matches full recordings for playback.", null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 6, 1572864, 65530);
                c5155q2 = c5155q;
            } else {
                c9180u6 = c9180u62;
            }
            boolean z10 = false;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1633490746);
            boolean m8524i2 = c5155q2.m8524i(m6382Y) | c5155q2.m8520g(interfaceC5122Z3);
            Object m8497O4 = c5155q2.m8497O();
            if (m8524i2 || m8497O4 == c5112u) {
                m8497O4 = new C6373Y(m6382Y, interfaceC5122Z3, 2);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            AbstractC9778V1.m15952n("Add audio files", null, (InterfaceC5040a) m8497O4, null, false, false, c5155q2, 24630, 40);
            c5155q2.m8506Y(1618959452);
            if (((String) interfaceC5122Z3.getValue()).length() > 0) {
                AbstractC4237E3.m7395b((String) interfaceC5122Z3.getValue(), null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                c5155q2 = c5155q;
                z10 = false;
            }
            c5155q2.m8536q(z10);
            c5155q2.m8536q(true);
            c9181u73 = c9181u7;
            AbstractC6537b.m11506k(c9181u73, c5155q2, i10);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u73, i8, 1);
        }
    }

    /* renamed from: e */
    public static final void m11654e(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1098865767);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5157r.m8572a(AbstractC4244G0.f15954a.mo8381a(new C6450e(Float.NaN)), c6928a, c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean, int] */
    /* renamed from: f */
    public static final void m11655f(C9181U7 c9181u7, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC11884a interfaceC11884a;
        float f8;
        C7735n c7735n;
        EnumC9336k8 enumC9336k8;
        C9180U6 c9180u6;
        InterfaceC11884a interfaceC11884a2;
        float f9;
        ?? r62;
        InterfaceC7738q interfaceC7738q2;
        InterfaceC11884a interfaceC11884a3;
        C9180U6 c9180u62;
        C5155q c5155q2;
        C5155q c5155q3;
        C9181U7 c9181u72 = c9181u7;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(-1289700115);
        int i9 = 4;
        int i10 = i8 | (c5155q4.m8520g(c9181u72) ? 4 : 2) | (c5155q4.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            c5155q3 = c5155q4;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            C9180U6 c9180u63 = (C9180U6) c5155q4.m8530l(AbstractC9778V1.f41423a);
            InterfaceC11884a interfaceC11884a4 = (InterfaceC11884a) c5155q4.m8530l(AbstractC1652w0.f5730j);
            WeakHashMap weakHashMap = C0194G0.f664w;
            float f10 = 12;
            float f11 = 8;
            float f12 = f11;
            C9180U6 c9180u64 = c9180u63;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC9778V1.m15964z(AbstractC6079e.m10216g(AbstractC6079e.m10214e(AbstractC6079e.m10227r(AbstractC6075a.m10201l(AbstractC0200J0.m493a(interfaceC7738q, new C0241l0(C0222c.m557f(c5155q4).f675k, 32)), f10, 0.0f, f10, f11, 2), 0.0f, 520, 1), 1.0f), 60), c9180u64, 16, C10548x.m17061c(0.96f, c9180u63.f38627h), C10548x.m17061c(0.7f, c9180u63.f38620a), false, true, 16), 6, 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
            int i11 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n = c5155q4.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10199j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
                c5155q4.m8532m(c1388j);
            } else {
                c5155q4.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q4, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
            c5155q4.m8506Y(-1422909970);
            C3208b c3208b = EnumC9336k8.f39331r;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            C5155q c5155q5 = c5155q4;
            while (m16464r.hasNext()) {
                EnumC9336k8 enumC9336k82 = (EnumC9336k8) m16464r.next();
                boolean z8 = c9181u72.m15317n() == enumC9336k82;
                if (z8) {
                    interfaceC11884a = interfaceC11884a4;
                    f8 = 2.1f;
                } else {
                    interfaceC11884a = interfaceC11884a4;
                    f8 = 1.0f;
                }
                float f13 = f12;
                InterfaceC11884a interfaceC11884a5 = interfaceC11884a;
                float floatValue = ((Number) AbstractC11371g.m18591b(f8, AbstractC11365d.m18586q(0.8f, 500.0f, i9, null), "navw", c5155q5, 3120, 20).getValue()).floatValue();
                if (floatValue <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", floatValue, "; must be greater than zero").toString());
                }
                if (floatValue > Float.MAX_VALUE) {
                    floatValue = Float.MAX_VALUE;
                }
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10212c(new LayoutWeightElement(floatValue, true), 1.0f), 3, f13);
                if (z8) {
                    long j8 = c9180u64.f38620a;
                    enumC9336k8 = enumC9336k82;
                    C9180U6 c9180u65 = c9180u64;
                    f9 = f13;
                    interfaceC11884a2 = interfaceC11884a5;
                    r62 = 0;
                    interfaceC7738q2 = AbstractC9778V1.m15964z(c7735n2, c9180u65, 9, j8, j8, false, false, 192);
                    c7735n = c7735n2;
                    c9180u6 = c9180u65;
                } else {
                    c7735n = c7735n2;
                    enumC9336k8 = enumC9336k82;
                    c9180u6 = c9180u64;
                    interfaceC11884a2 = interfaceC11884a5;
                    f9 = f13;
                    r62 = 0;
                    interfaceC7738q2 = c7735n;
                }
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC9778V1.m15938B(9, r62, c5155q5, m10198i.mo483j(interfaceC7738q2)), AbstractC9778V1.f41431i);
                c5155q5.m8506Y(1849434622);
                Object m8497O = c5155q5.m8497O();
                Object obj = C5145l.f20694a;
                if (m8497O == obj) {
                    m8497O = AbstractC10303E.m16463q(c5155q5);
                }
                C0013n c0013n = (C0013n) m8497O;
                c5155q5.m8536q(r62);
                C3220h c3220h = new C3220h(4);
                c5155q5.m8506Y(-1746271574);
                boolean m8516e = c5155q5.m8516e(enumC9336k8.ordinal()) | ((i10 & 14) == 4) | c5155q5.m8524i(interfaceC11884a2);
                Object m8497O2 = c5155q5.m8497O();
                if (m8516e || m8497O2 == obj) {
                    m8497O2 = new C7854G(c9181u72, enumC9336k8, interfaceC11884a2, 15);
                    c5155q5.m8525i0(m8497O2);
                }
                c5155q5.m8536q(r62);
                InterfaceC7738q m10242b = AbstractC6086c.m10242b(m16047N, z8, c0013n, null, false, c3220h, (InterfaceC5040a) m8497O2, 8);
                c5155q5.m8506Y(5004770);
                boolean m8516e2 = c5155q5.m8516e(enumC9336k8.ordinal());
                Object m8497O3 = c5155q5.m8497O();
                if (m8516e2 || m8497O3 == obj) {
                    m8497O3 = new C5370l1(26, enumC9336k8);
                    c5155q5.m8525i0(m8497O3);
                }
                c5155q5.m8536q(r62);
                InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10242b, r62, (InterfaceC5042c) m8497O3);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, r62);
                int i12 = c5155q5.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q5.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q5, m5612a);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q5.m8513c0();
                if (c5155q5.f20739O) {
                    c5155q5.m8532m(c1388j2);
                } else {
                    c5155q5.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q5, i12, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c2);
                if (z8) {
                    c5155q5.m8506Y(-231215633);
                    interfaceC11884a3 = interfaceC11884a2;
                    c9180u62 = c9180u6;
                    AbstractC4237E3.m7395b(enumC9336k8.f39332m, null, c9180u6.f38624e, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, C3617M.m6723a(AbstractC9820Z7.f41707f, 0L, AbstractC3488b.m6368I(14), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q, 0, 3456, 53242);
                    C5155q c5155q6 = c5155q;
                    c5155q6.m8536q(false);
                    c5155q2 = c5155q6;
                } else {
                    interfaceC11884a3 = interfaceC11884a2;
                    c9180u62 = c9180u6;
                    c5155q5.m8506Y(-146001766);
                    m11672w(enumC9336k8, c9180u62.f38630k, c5155q5, 0);
                    c5155q5.m8536q(false);
                    c5155q2 = c5155q5;
                }
                c5155q2.m8536q(true);
                i9 = 4;
                c9180u64 = c9180u62;
                interfaceC11884a4 = interfaceC11884a3;
                f12 = f9;
                c7735n2 = c7735n;
                c9181u72 = c9181u7;
                c5155q5 = c5155q2;
            }
            c5155q5.m8536q(false);
            c5155q5.m8536q(true);
            c5155q3 = c5155q5;
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c9181u7, interfaceC7738q, i8, 25);
        }
    }

    /* renamed from: g */
    public static final void m11656g(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(987178840);
        if (((i8 | (c5155q.m8520g(interfaceC7738q) ? 4 : 2)) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m507h);
            }
            C5130d0 c5130d02 = (C5130d0) m507h;
            c5155q.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1633490746);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C9810Y6(c5130d0, c5130d02, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, c0900b);
            AbstractC4237E3.m7395b(c5130d0.m8389f() + " fps · worst " + c5130d02.m8389f() + "ms", AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, AbstractC9778V1.f41430h), C10548x.m17061c(0.7f, C10548x.f44714b), AbstractC10513V.f44630a), 8, 4), C10548x.f44717e, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(AbstractC9820Z7.f41709h, 0L, 0L, null, null, AbstractC3488b.m6368I(0), null, null, 0, 0L, null, 16777087), c5155q, 384, 0, 65528);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3857a(interfaceC7738q, i8, 12);
        }
    }

    /* renamed from: h */
    public static final void m11657h(EnumC9062H4 enumC9062H4, int i8, float f8, boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i9) {
        Object c9819z6;
        C11363c c11363c;
        int i10;
        int i11;
        boolean z9;
        C11428g c11428g;
        int i12 = 6;
        c5155q.m8509a0(-638131768);
        int i13 = i9 | (c5155q.m8516e(enumC9062H4.ordinal()) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8514d(f8) ? 256 : 128) | (c5155q.m8522h(z8) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a) ? 16384 : 8192);
        if ((i13 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean m15637g = ((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC11365d.m18570a((z8 || m15637g) ? 1.0f : 0.0f);
                c5155q.m8525i0(m8497O);
            }
            C11363c c11363c2 = (C11363c) m8497O;
            c5155q.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1224400529);
            int i14 = i13 & 7168;
            boolean m8522h = (i14 == 2048) | c5155q.m8522h(m15637g) | ((i13 & 112) == 32) | c5155q.m8524i(c11363c2);
            Object m8497O2 = c5155q.m8497O();
            if (m8522h || m8497O2 == obj) {
                c11363c = c11363c2;
                i10 = i13;
                i11 = 1849434622;
                z9 = z8;
                c9819z6 = new C9819Z6(z9, m15637g, i8, c11363c, null);
                c5155q.m8525i0(c9819z6);
            } else {
                z9 = z8;
                c9819z6 = m8497O2;
                i10 = i13;
                c11363c = c11363c2;
                i11 = 1849434622;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) c9819z6, c5155q, c0900b);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10222m = AbstractC6079e.m10222m(c7735n, f8, 58);
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c11363c);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                m8497O3 = new C3878e0(c11363c, i12);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(m10222m, (InterfaceC5042c) m8497O3);
            c5155q.m8506Y(i11);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj) {
                m8497O4 = AbstractC10303E.m16463q(c5155q);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10178d = AbstractC6065a.m10178d(m10266a, (C0013n) m8497O4, null, false, null, null, interfaceC5040a, 28);
            c5155q.m8506Y(-1633490746);
            int i15 = i10 & 14;
            boolean z10 = (i14 == 2048) | (i15 == 4);
            Object m8497O5 = c5155q.m8497O();
            if (z10 || m8497O5 == obj) {
                m8497O5 = new C2673x1(z9, enumC9062H4, 8);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10178d, false, (InterfaceC5042c) m8497O5);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i16 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m5612a);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q, i16, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C6076b c6076b = C6076b.f24403a;
            AbstractC10108l.m16106I(AbstractC4759u.m7873Q(enumC9062H4.f37947n, 0, c5155q), null, AbstractC6079e.m10221l(c7735n, 0.8518519f * f8), null, null, 0.0f, AbstractC9910j3.m16017b(enumC9062H4), c5155q, 48, 56);
            if (z8) {
                c5155q.m8506Y(-2010490577);
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31606t), 0.0f, 0.0f, 0.0f, 1, 7);
                float f9 = 3;
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), C7723b.f31608v, c5155q, 6);
                int i17 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(interfaceC5040a2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                    AbstractC10303E.m16437A(i17, c5155q, i17, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                c5155q.m8506Y(-632421375);
                for (int i18 = 0; i18 < 3; i18++) {
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10222m(c7735n, 10, f9), enumC9062H4.f37949p.f38620a, AbstractC10513V.f44630a), c5155q, 0);
                }
                AbstractC5147m.m8422A(c5155q, false, true, false);
            } else {
                c5155q.m8506Y(-2010482951);
                switch (enumC9062H4.ordinal()) {
                    case 0:
                        c11428g = AbstractC1302e.f4461n;
                        if (c11428g == null) {
                            C11427f c11427f = new C11427f("Filled.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i19 = AbstractC11418H.f48460a;
                            C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                            C5144k0 c5144k0 = new C5144k0(3);
                            c5144k0.m8413q(19.0f, 9.0f);
                            c5144k0.m8412p(1.25f, -2.75f);
                            c5144k0.m8411o(23.0f, 5.0f);
                            c5144k0.m8412p(-2.75f, -1.25f);
                            c5144k0.m8411o(19.0f, 1.0f);
                            c5144k0.m8412p(-1.25f, 2.75f);
                            c5144k0.m8411o(15.0f, 5.0f);
                            c5144k0.m8412p(2.75f, 1.25f);
                            c5144k0.m8411o(19.0f, 9.0f);
                            c5144k0.m8405i();
                            c5144k0.m8413q(11.5f, 9.5f);
                            c5144k0.m8411o(9.0f, 4.0f);
                            c5144k0.m8411o(6.5f, 9.5f);
                            c5144k0.m8411o(1.0f, 12.0f);
                            c5144k0.m8412p(5.5f, 2.5f);
                            c5144k0.m8411o(9.0f, 20.0f);
                            c5144k0.m8412p(2.5f, -5.5f);
                            c5144k0.m8411o(17.0f, 12.0f);
                            c5144k0.m8412p(-5.5f, -2.5f);
                            c5144k0.m8405i();
                            c5144k0.m8413q(19.0f, 15.0f);
                            c5144k0.m8412p(-1.25f, 2.75f);
                            c5144k0.m8411o(15.0f, 19.0f);
                            c5144k0.m8412p(2.75f, 1.25f);
                            c5144k0.m8411o(19.0f, 23.0f);
                            c5144k0.m8412p(1.25f, -2.75f);
                            c5144k0.m8411o(23.0f, 19.0f);
                            c5144k0.m8412p(-2.75f, -1.25f);
                            c5144k0.m8411o(19.0f, 15.0f);
                            c5144k0.m8405i();
                            C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                            c11428g = c11427f.m18651b();
                            AbstractC1302e.f4461n = c11428g;
                            break;
                        }
                        break;
                    case 1:
                        c11428g = AbstractC5852a.f23063a;
                        if (c11428g == null) {
                            C11427f c11427f2 = new C11427f("AutoMirrored.Filled.MenuBook", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                            int i20 = AbstractC11418H.f48460a;
                            long j8 = C10548x.f44714b;
                            C10525d0 c10525d02 = new C10525d0(j8);
                            C5144k0 m504e = AbstractC0203L.m504e(21.0f, 5.0f);
                            m504e.m8407k(-1.11f, -0.35f, -2.33f, -0.5f, -3.5f, -0.5f);
                            m504e.m8407k(-1.95f, 0.0f, -4.05f, 0.4f, -5.5f, 1.5f);
                            m504e.m8407k(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
                            m504e.m8414r(2.45f, 4.9f, 1.0f, 6.0f);
                            m504e.m8421y(14.65f);
                            m504e.m8407k(0.0f, 0.25f, 0.25f, 0.5f, 0.5f, 0.5f);
                            m504e.m8407k(0.1f, 0.0f, 0.15f, -0.05f, 0.25f, -0.05f);
                            m504e.m8406j(3.1f, 20.45f, 5.05f, 20.0f, 6.5f, 20.0f);
                            m504e.m8407k(1.95f, 0.0f, 4.05f, 0.4f, 5.5f, 1.5f);
                            m504e.m8407k(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
                            m504e.m8407k(1.65f, 0.0f, 3.35f, 0.3f, 4.75f, 1.05f);
                            m504e.m8407k(0.1f, 0.05f, 0.15f, 0.05f, 0.25f, 0.05f);
                            m504e.m8407k(0.25f, 0.0f, 0.5f, -0.25f, 0.5f, -0.5f);
                            m504e.m8420x(6.0f);
                            m504e.m8406j(22.4f, 5.55f, 21.75f, 5.25f, 21.0f, 5.0f);
                            m504e.m8405i();
                            m504e.m8413q(21.0f, 18.5f);
                            m504e.m8407k(-1.1f, -0.35f, -2.3f, -0.5f, -3.5f, -0.5f);
                            m504e.m8407k(-1.7f, 0.0f, -4.15f, 0.65f, -5.5f, 1.5f);
                            m504e.m8420x(8.0f);
                            m504e.m8407k(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
                            m504e.m8407k(1.2f, 0.0f, 2.4f, 0.15f, 3.5f, 0.5f);
                            m504e.m8420x(18.5f);
                            m504e.m8405i();
                            C11427f.m18650a(c11427f2, m504e.f20693a, 0, c10525d02);
                            C10525d0 c10525d03 = new C10525d0(j8);
                            ArrayList arrayList = new ArrayList(32);
                            arrayList.add(new C11436o(17.5f, 10.5f));
                            arrayList.add(new C11441t(0.88f, 0.0f, 1.73f, 0.09f, 2.5f, 0.26f));
                            arrayList.add(new C11412B(9.24f));
                            arrayList.add(new C11433l(19.21f, 9.09f, 18.36f, 9.0f, 17.5f, 9.0f));
                            arrayList.add(new C11441t(-1.7f, 0.0f, -3.24f, 0.29f, -4.5f, 0.83f));
                            arrayList.add(new C11411A(1.66f));
                            arrayList.add(new C11433l(14.13f, 10.85f, 15.7f, 10.5f, 17.5f, 10.5f));
                            C11432k c11432k = C11432k.f48571c;
                            arrayList.add(c11432k);
                            C11427f.m18650a(c11427f2, arrayList, 0, c10525d03);
                            C10525d0 c10525d04 = new C10525d0(j8);
                            ArrayList arrayList2 = new ArrayList(32);
                            arrayList2.add(new C11436o(13.0f, 12.49f));
                            arrayList2.add(new C11411A(1.66f));
                            arrayList2.add(new C11441t(1.13f, -0.64f, 2.7f, -0.99f, 4.5f, -0.99f));
                            arrayList2.add(new C11441t(0.88f, 0.0f, 1.73f, 0.09f, 2.5f, 0.26f));
                            arrayList2.add(new C11412B(11.9f));
                            arrayList2.add(new C11441t(-0.79f, -0.15f, -1.64f, -0.24f, -2.5f, -0.24f));
                            arrayList2.add(new C11433l(15.8f, 11.66f, 14.26f, 11.96f, 13.0f, 12.49f));
                            arrayList2.add(c11432k);
                            C11427f.m18650a(c11427f2, arrayList2, 0, c10525d04);
                            C10525d0 c10525d05 = new C10525d0(j8);
                            ArrayList arrayList3 = new ArrayList(32);
                            arrayList3.add(new C11436o(17.5f, 14.33f));
                            arrayList3.add(new C11441t(-1.7f, 0.0f, -3.24f, 0.29f, -4.5f, 0.83f));
                            arrayList3.add(new C11411A(1.66f));
                            arrayList3.add(new C11441t(1.13f, -0.64f, 2.7f, -0.99f, 4.5f, -0.99f));
                            arrayList3.add(new C11441t(0.88f, 0.0f, 1.73f, 0.09f, 2.5f, 0.26f));
                            arrayList3.add(new C11411A(-1.52f));
                            arrayList3.add(new C11433l(19.21f, 14.41f, 18.36f, 14.33f, 17.5f, 14.33f));
                            arrayList3.add(c11432k);
                            C11427f.m18650a(c11427f2, arrayList3, 0, c10525d05);
                            c11428g = c11427f2.m18651b();
                            AbstractC5852a.f23063a = c11428g;
                            break;
                        }
                        break;
                    case 2:
                        c11428g = AbstractC7972S3.f33319g;
                        if (c11428g == null) {
                            C11427f c11427f3 = new C11427f("Filled.Movie", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i21 = AbstractC11418H.f48460a;
                            C10525d0 c10525d06 = new C10525d0(C10548x.f44714b);
                            C5144k0 c5144k02 = new C5144k0(3);
                            c5144k02.m8413q(18.0f, 4.0f);
                            c5144k02.m8412p(2.0f, 4.0f);
                            c5144k02.m8410n(-3.0f);
                            c5144k02.m8412p(-2.0f, -4.0f);
                            c5144k02.m8410n(-2.0f);
                            c5144k02.m8412p(2.0f, 4.0f);
                            c5144k02.m8410n(-3.0f);
                            c5144k02.m8412p(-2.0f, -4.0f);
                            c5144k02.m8409m(8.0f);
                            c5144k02.m8412p(2.0f, 4.0f);
                            c5144k02.m8409m(7.0f);
                            c5144k02.m8411o(5.0f, 4.0f);
                            c5144k02.m8409m(4.0f);
                            c5144k02.m8407k(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                            c5144k02.m8411o(2.0f, 18.0f);
                            c5144k02.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            c5144k02.m8410n(16.0f);
                            c5144k02.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            c5144k02.m8420x(4.0f);
                            c5144k02.m8410n(-4.0f);
                            c5144k02.m8405i();
                            C11427f.m18650a(c11427f3, c5144k02.f20693a, 0, c10525d06);
                            c11428g = c11427f3.m18651b();
                            AbstractC7972S3.f33319g = c11428g;
                            break;
                        }
                        break;
                    case 3:
                        c11428g = AbstractC1965l.m4099A();
                        break;
                    case 4:
                        c11428g = AbstractC1965l.f7096f;
                        if (c11428g == null) {
                            C11427f c11427f4 = new C11427f("Filled.LiveTv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i22 = AbstractC11418H.f48460a;
                            C10525d0 c10525d07 = new C10525d0(C10548x.f44714b);
                            C5144k0 c5144k03 = new C5144k0(3);
                            c5144k03.m8413q(21.0f, 6.0f);
                            c5144k03.m8410n(-7.59f);
                            c5144k03.m8412p(3.29f, -3.29f);
                            c5144k03.m8411o(16.0f, 2.0f);
                            c5144k03.m8412p(-4.0f, 4.0f);
                            c5144k03.m8412p(-4.0f, -4.0f);
                            c5144k03.m8412p(-0.71f, 0.71f);
                            c5144k03.m8411o(10.59f, 6.0f);
                            c5144k03.m8411o(3.0f, 6.0f);
                            c5144k03.m8407k(-1.1f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
                            c5144k03.m8421y(12.0f);
                            c5144k03.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            c5144k03.m8410n(18.0f);
                            c5144k03.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            c5144k03.m8411o(23.0f, 8.0f);
                            c5144k03.m8407k(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
                            c5144k03.m8405i();
                            c5144k03.m8413q(21.0f, 20.0f);
                            c5144k03.m8411o(3.0f, 20.0f);
                            c5144k03.m8411o(3.0f, 8.0f);
                            c5144k03.m8410n(18.0f);
                            c5144k03.m8421y(12.0f);
                            c5144k03.m8405i();
                            c5144k03.m8413q(9.0f, 10.0f);
                            c5144k03.m8421y(8.0f);
                            c5144k03.m8412p(7.0f, -4.0f);
                            c5144k03.m8405i();
                            C11427f.m18650a(c11427f4, c5144k03.f20693a, 0, c10525d07);
                            c11428g = c11427f4.m18651b();
                            AbstractC1965l.f7096f = c11428g;
                            break;
                        }
                        break;
                    case 5:
                        c11428g = AbstractC5427e.f22079i;
                        if (c11428g == null) {
                            C11427f c11427f5 = new C11427f("Filled.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i23 = AbstractC11418H.f48460a;
                            C10525d0 c10525d08 = new C10525d0(C10548x.f44714b);
                            C5144k0 m504e2 = AbstractC0203L.m504e(6.0f, 10.0f);
                            m504e2.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            m504e2.m8415s(0.9f, 2.0f, 2.0f, 2.0f);
                            m504e2.m8415s(2.0f, -0.9f, 2.0f, -2.0f);
                            m504e2.m8415s(-0.9f, -2.0f, -2.0f, -2.0f);
                            m504e2.m8405i();
                            m504e2.m8413q(18.0f, 10.0f);
                            m504e2.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            m504e2.m8415s(0.9f, 2.0f, 2.0f, 2.0f);
                            m504e2.m8415s(2.0f, -0.9f, 2.0f, -2.0f);
                            m504e2.m8415s(-0.9f, -2.0f, -2.0f, -2.0f);
                            m504e2.m8405i();
                            m504e2.m8413q(12.0f, 10.0f);
                            m504e2.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            m504e2.m8415s(0.9f, 2.0f, 2.0f, 2.0f);
                            m504e2.m8415s(2.0f, -0.9f, 2.0f, -2.0f);
                            m504e2.m8415s(-0.9f, -2.0f, -2.0f, -2.0f);
                            m504e2.m8405i();
                            C11427f.m18650a(c11427f5, m504e2.f20693a, 0, c10525d08);
                            c11428g = c11427f5.m18651b();
                            AbstractC5427e.f22079i = c11428g;
                            break;
                        }
                        break;
                    case 6:
                        c11428g = AbstractC1302e.m2696D();
                        break;
                    case 7:
                        c11428g = AbstractC4002a.m7177s();
                        break;
                    default:
                        throw new C0907f();
                }
                AbstractC9910j3.m16016a(enumC9062H4, c11428g, AbstractC6079e.m10221l(c6076b.mo590a(c7735n, C7723b.f31607u), 18), c5155q, i15);
                c5155q.m8536q(false);
            }
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3951s3(enumC9062H4, i8, f8, z8, interfaceC5040a, i9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x01cf, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r26.m8497O(), java.lang.Integer.valueOf(r10)) == false) goto L53;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11658i(C9181U7 c9181u7, C5155q c5155q, int i8) {
        int i9;
        C9180U6 c9180u6;
        C5155q c5155q2;
        EnumC9062H4 enumC9062H4;
        C9180U6 c9180u62;
        C9181U7 c9181u72;
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(-137343744);
        int i10 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8;
        if ((i10 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            c5155q2 = c5155q;
        } else {
            C9180U6 c9180u63 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            C9402s0 c9402s0 = (C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            ArrayList m15167b = c9402s0.m15633c().m15167b();
            List list = (List) c9181u7.f38640b.f38726K.getValue();
            if ((list instanceof Collection) && list.isEmpty()) {
                i9 = 0;
            } else {
                Iterator it = list.iterator();
                i9 = 0;
                while (it.hasNext()) {
                    if (!((Set) c9181u7.f38641c.f38005m.getValue()).contains(Integer.valueOf(((C9132P2) it.next()).f38350a)) && (i9 = i9 + 1) < 0) {
                        AbstractC1148q.m2352o0();
                        throw null;
                    }
                }
            }
            InterfaceC1600f interfaceC1600f = (InterfaceC1600f) c5155q.m8530l(AbstractC1652w0.f5721a);
            Boolean bool = (Boolean) interfaceC5122Z.getValue();
            bool.booleanValue();
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(interfaceC1600f);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C9829a7(interfaceC1600f, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(bool, interfaceC1600f, (InterfaceC5044e) m8497O2, c5155q);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C9718O3(29, interfaceC5122Z);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(booleanValue, (InterfaceC5040a) m8497O3, c5155q, 48, 0);
            c5155q.m8506Y(1156671198);
            boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            C7735n c7735n = C7735n.f31624m;
            if (booleanValue2) {
                float f8 = 16;
                AbstractC12295c.m19524a(AbstractC6075a.m10200k(AbstractC6079e.m10214e(c7735n, 1.0f), f8, 8, f8, 6), null, false, AbstractC6929b.m12224b(1878699503, new C3869c1(21, m15167b, c9181u7, c9402s0, interfaceC5122Z, false), c5155q), c5155q, 3072, 6);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C10042y0(c9181u7, i8, 16);
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            float f9 = 8;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 0.0f, 2), 0.0f, f9, 0.0f, 6, 5);
            C7729h c7729h = C7723b.f31609w;
            C0222c c0222c = AbstractC0240l.f806a;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c, c7729h, c5155q, 48);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O) {
                c9180u6 = c9180u63;
            } else {
                c9180u6 = c9180u63;
            }
            AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            c5155q.m8506Y(5004770);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj) {
                m8497O4 = new C9801X6(0, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            int i12 = i10 & 14;
            m11660k(c9181u7, (InterfaceC5040a) m8497O4, c5155q, i12 | 48);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n, 12));
            int i13 = i9;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(c0269z0.mo536a(c7735n, 1.0f, true), 58);
            C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c, c7729h, c5155q, 48);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10216g);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c0269z0.mo536a(c7735n, 1.0f, true), 0.0f, 0.0f, f9, 0.0f, 11);
            EnumC9062H4 enumC9062H42 = c9181u7.f38639a;
            m11659j(enumC9062H42, m10201l2, c5155q, 0);
            c5155q.m8506Y(2003447744);
            EnumC9062H4 enumC9062H43 = EnumC9062H4.f37942w;
            if (enumC9062H42 != enumC9062H43) {
                c5155q.m8506Y(5004770);
                boolean z8 = i12 == 4;
                Object m8497O5 = c5155q.m8497O();
                if (z8 || m8497O5 == obj) {
                    m8497O5 = new C9897i(19, c9181u7);
                    c5155q.m8525i0(m8497O5);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O5;
                boolean m17939u = AbstractC10980c.m17939u(5004770, i13, c5155q, false);
                Object m8497O6 = c5155q.m8497O();
                if (m17939u || m8497O6 == obj) {
                    m8497O6 = new C0800C(i13, 7);
                    c5155q.m8525i0(m8497O6);
                }
                c5155q.m8536q(false);
                c9180u62 = c9180u6;
                c5155q2 = c5155q;
                enumC9062H4 = enumC9062H42;
                c9181u72 = c9181u7;
                AbstractC9778V1.m15948j("Notifications", interfaceC5040a2, AbstractC3225m.m5612a(c7735n, false, (InterfaceC5042c) m8497O6), 0.0f, i13 > 0, AbstractC6929b.m12224b(264193060, new C9952o0(6, c9180u62), c5155q), c5155q2, 196614, 8);
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, f9));
            } else {
                c5155q2 = c5155q;
                enumC9062H4 = enumC9062H42;
                c9180u62 = c9180u6;
                c9181u72 = c9181u7;
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean z9 = i12 == 4;
            Object m8497O7 = c5155q2.m8497O();
            if (z9 || m8497O7 == obj) {
                m8497O7 = new C9897i(20, c9181u72);
                c5155q2.m8525i0(m8497O7);
            }
            c5155q2.m8536q(false);
            AbstractC9778V1.m15948j("Roulette", (InterfaceC5040a) m8497O7, null, 0.0f, false, AbstractC6929b.m12224b(1480495455, new C9952o0(7, c9180u62), c5155q2), c5155q2, 196614, 28);
            c5155q2.m8506Y(2003465994);
            EnumC9062H4 enumC9062H44 = enumC9062H4;
            if (enumC9062H44 != enumC9062H43 && !enumC9062H44.m15199b()) {
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, f9));
                c5155q2.m8506Y(5004770);
                boolean z10 = i12 == 4;
                Object m8497O8 = c5155q2.m8497O();
                if (z10 || m8497O8 == obj) {
                    m8497O8 = new C9897i(21, c9181u72);
                    c5155q2.m8525i0(m8497O8);
                }
                c5155q2.m8536q(false);
                AbstractC9778V1.m15948j("Schedule", (InterfaceC5040a) m8497O8, null, 0.0f, false, AbstractC6929b.m12224b(-193888691, new C9952o0(8, c9180u62), c5155q2), c5155q2, 196614, 28);
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C10042y0(c9181u72, i8, 17);
        }
    }

    /* renamed from: j */
    public static final void m11659j(EnumC9062H4 enumC9062H4, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        EnumC9062H4 enumC9062H42;
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2;
        c5155q.m8509a0(-1084479901);
        int i9 = (c5155q.m8516e(enumC9062H4.ordinal()) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            enumC9062H42 = enumC9062H4;
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
        } else {
            enumC9062H42 = enumC9062H4;
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
            AbstractC12295c.m19524a(interfaceC7738q2, null, false, AbstractC6929b.m12224b(1788481741, new C3869c1(AbstractC5427e.m8899L(c5155q), enumC9062H42, (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f), (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a), 22), c5155q), c5155q2, ((i9 >> 3) & 14) | 3072, 6);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9792W6(enumC9062H42, interfaceC7738q2, i8, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x016a, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r7.m8497O(), java.lang.Integer.valueOf(r15)) == false) goto L43;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11660k(C9181U7 c9181u7, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        C5130d0 c5130d0;
        C1386i c1386i;
        C1386i c1386i2;
        C5130d0 c5130d02;
        C9180U6 c9180u6;
        long j8;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1905351246);
        int i9 = i8 | (c5155q2.m8520g(c9181u7) ? 4 : 2);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            InterfaceC11884a interfaceC11884a = (InterfaceC11884a) c5155q2.m8530l(AbstractC1652w0.f5730j);
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m8497O);
            }
            C5130d0 c5130d03 = (C5130d0) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8563R(0L);
                c5155q2.m8525i0(m507h);
            }
            C5132e0 c5132e0 = (C5132e0) m507h;
            c5155q2.m8536q(false);
            InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(c5130d03.m8389f() > 0 ? 0.86f : 1.0f, AbstractC11365d.m18586q(0.45f, 600.0f, 4, null), "logo", c5155q2, 3120, 20);
            Integer valueOf = Integer.valueOf(c5130d03.m8389f());
            Long valueOf2 = Long.valueOf(c5132e0.m8391f());
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == obj) {
                c5130d0 = c5130d03;
                m8497O2 = new C9849c7(c5130d0, null);
                c5155q2.m8525i0(m8497O2);
            } else {
                c5130d0 = c5130d03;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(valueOf, valueOf2, (InterfaceC5044e) m8497O2, c5155q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = AbstractC11365d.m18570a(1.0f);
                c5155q2.m8525i0(m8497O3);
            }
            C11363c c11363c = (C11363c) m8497O3;
            c5155q2.m8536q(false);
            boolean m15637g = ((C9402s0) c5155q2.m8530l(AbstractC9778V1.f41425c)).m15637g();
            Boolean valueOf3 = Boolean.valueOf(m15637g);
            c5155q2.m8506Y(-1633490746);
            boolean m8522h = c5155q2.m8522h(m15637g) | c5155q2.m8524i(c11363c);
            Object m8497O4 = c5155q2.m8497O();
            if (m8522h || m8497O4 == obj) {
                m8497O4 = new C9859d7(null, c11363c, m15637g);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q2, valueOf3);
            C7735n c7735n = C7735n.f31624m;
            float f8 = 44;
            InterfaceC7738q m10222m = AbstractC6079e.m10222m(c7735n, f8, 58);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10222m);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            C9180U6 c9180u63 = c9180u62;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i3 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m587e);
            C1386i c1386i4 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n);
            C1386i c1386i5 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                c1386i = c1386i3;
            } else {
                c1386i = c1386i3;
            }
            AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i5);
            C1386i c1386i6 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            AbstractC11205b m7873Q = AbstractC4759u.m7873Q(c9181u7.f38639a.f37947n, 0, c5155q2);
            C10550z m16017b = AbstractC9910j3.m16017b(c9181u7.f38639a);
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, f8);
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(m18591b) | c5155q2.m8524i(c11363c);
            Object m8497O5 = c5155q2.m8497O();
            if (m8520g || m8497O5 == obj) {
                m8497O5 = new C6554s(c11363c, 28, m18591b);
                c5155q2.m8525i0(m8497O5);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(m10221l, (InterfaceC5042c) m8497O5);
            c5155q2.m8506Y(-1633490746);
            Object m8497O6 = c5155q2.m8497O();
            if (m8497O6 == obj) {
                m8497O6 = new C4088L(interfaceC5040a, 5, c5130d0);
                c5155q2.m8525i0(m8497O6);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10266a, (InterfaceC5042c) m8497O6);
            c5155q2.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O7 = c5155q2.m8497O();
            if (z8 || m8497O7 == obj) {
                m8497O7 = new C9888h(2, c9181u7);
                c5155q2.m8525i0(m8497O7);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10269b, false, (InterfaceC5042c) m8497O7);
            c5155q2.m8506Y(1849434622);
            Object m8497O8 = c5155q2.m8497O();
            if (m8497O8 == obj) {
                m8497O8 = AbstractC10303E.m16463q(c5155q2);
            }
            C0013n c0013n = (C0013n) m8497O8;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1224400529);
            boolean m8524i = c5155q2.m8524i(interfaceC11884a);
            Object m8497O9 = c5155q2.m8497O();
            if (m8524i || m8497O9 == obj) {
                C5130d0 c5130d04 = c5130d0;
                c1386i2 = c1386i5;
                C4066D1 c4066d1 = new C4066D1(interfaceC11884a, interfaceC5040a, c5132e0, c5130d04, 27);
                c5130d02 = c5130d04;
                c5155q2.m8525i0(c4066d1);
                m8497O9 = c4066d1;
            } else {
                c5130d02 = c5130d0;
                c1386i2 = c1386i5;
            }
            c5155q2.m8536q(false);
            AbstractC10108l.m16106I(m7873Q, null, AbstractC6065a.m10178d(m5612a, c0013n, null, false, null, null, (InterfaceC5040a) m8497O9, 28), null, null, 0.0f, m16017b, c5155q, 48, 56);
            c5155q2 = c5155q;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31606t), 0.0f, 0.0f, 0.0f, 1, 7);
            float f9 = 3;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), C7723b.f31608v, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i2);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c2);
            c5155q2.m8506Y(1137216985);
            int i12 = 0;
            while (i12 < 3) {
                InterfaceC7738q m10222m2 = AbstractC6079e.m10222m(c7735n, 10, f9);
                if (i12 < c5130d02.m8389f()) {
                    c9180u6 = c9180u63;
                    j8 = c9180u6.f38620a;
                } else {
                    c9180u6 = c9180u63;
                    j8 = c9180u6.f38629j;
                }
                AbstractC0254s.m583a(AbstractC6065a.m10176b(m10222m2, j8, AbstractC10513V.f44630a), c5155q2, 0);
                i12++;
                c9180u63 = c9180u6;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c9181u7, interfaceC5040a, i8, 26);
        }
    }

    /* renamed from: l */
    public static final void m11661l(final C9181U7 c9181u7, final ArrayList arrayList, C5155q c5155q, final int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-2081852349);
        int i9 = (c5155q2.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q2.m8524i(arrayList) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            if (arrayList.isEmpty()) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e(c9181u7, arrayList, i8, i10) { // from class: l5.u0

                        /* renamed from: m */
                        public final /* synthetic */ int f42895m;

                        /* renamed from: n */
                        public final /* synthetic */ C9181U7 f42896n;

                        /* renamed from: o */
                        public final /* synthetic */ ArrayList f42897o;

                        {
                            this.f42895m = i10;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = this.f42895m;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i11) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                    AbstractC6569A.m11661l(this.f42896n, this.f42897o, c5155q3, m8587h0);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                    AbstractC6569A.m11661l(this.f42896n, this.f42897o, c5155q3, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C0230g m577h = AbstractC0240l.m577h(6);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(m577h, C7723b.f31611y, c5155q2, 6);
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            float f8 = 16;
            AbstractC9778V1.m15956r("Full recordings", AbstractC6075a.m10199j(c7735n, f8, 0.0f, 2), null, c5155q2, 54, 12);
            C0253r0 m10190a = AbstractC6075a.m10190a(2, f8);
            C0230g m577h2 = AbstractC0240l.m577h(8);
            c5155q2.m8506Y(-1633490746);
            boolean m8524i = c5155q2.m8524i(arrayList) | ((i9 & 14) == 4);
            Object m8497O = c5155q2.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C6554s(arrayList, 21, c9181u7);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC12295c.m19527d(null, null, m10190a, false, m577h2, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            m8541v2.f20721d = new InterfaceC5044e(c9181u7, arrayList, i8, i12) { // from class: l5.u0

                /* renamed from: m */
                public final /* synthetic */ int f42895m;

                /* renamed from: n */
                public final /* synthetic */ C9181U7 f42896n;

                /* renamed from: o */
                public final /* synthetic */ ArrayList f42897o;

                {
                    this.f42895m = i12;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i112 = this.f42895m;
                    C5155q c5155q3 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i112) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            AbstractC6569A.m11661l(this.f42896n, this.f42897o, c5155q3, m8587h0);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            AbstractC6569A.m11661l(this.f42896n, this.f42897o, c5155q3, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: m */
    public static final void m11662m(EnumC9062H4 enumC9062H4, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        c5155q2.m8509a0(655170097);
        if (((i8 | (c5155q2.m8516e(enumC9062H4.ordinal()) ? 4 : 2) | 48) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f8 = 6;
            C9180U6 c9180u6 = enumC9062H4.f37949p;
            long m17061c = C10548x.m17061c(0.16f, c9180u6.f38620a);
            long j8 = c9180u6.f38620a;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC9778V1.m15964z(c7735n, c9180u6, f8, m17061c, C10548x.m17061c(0.6f, j8), false, false, 224), 8, 4);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i9 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10221l(c7735n, f8), j8, AbstractC10513V.f44630a), c5155q2, 0);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, f8));
            AbstractC4237E3.m7395b(enumC9062H4.m15198a(), null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(AbstractC9820Z7.f41709h, 0L, AbstractC3488b.m6368I(12), null, null, AbstractC3488b.m6368I(0), null, null, 0, 0L, null, 16777085), c5155q, 0, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9792W6(enumC9062H4, interfaceC7738q2, i8, 1);
        }
    }

    /* renamed from: n */
    public static final void m11663n(C9402s0 c9402s0, C5155q c5155q, int i8) {
        c5155q.m8509a0(930850368);
        int i9 = (c5155q.m8520g(c9402s0) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC11365d.m18570a(1.0f);
                c5155q.m8525i0(m8497O);
            }
            C11363c c11363c = (C11363c) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            EnumC9062H4 m15636f = c9402s0.m15636f();
            c5155q.m8506Y(-1746271574);
            boolean m8524i = ((i9 & 14) == 4) | c5155q.m8524i(c11363c);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C9869e7(c9402s0, c11363c, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, m15636f);
            long j8 = c9402s0.m15636f().f37949p.f38620a;
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = c5155q.m8524i(c11363c) | c5155q.m8518f(j8);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                m8497O3 = new C3839V1(c11363c, j8, 1);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(6, (InterfaceC5042c) m8497O3, c5155q, fillElement);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9981r2(i8, 3, c9402s0);
        }
    }

    /* renamed from: o */
    public static final void m11664o(C9181U7 c9181u7, C5155q c5155q, int i8) {
        char c6;
        c5155q.m8509a0(-1791276696);
        if ((((c5155q.m8520g(c9181u7) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC9110M7 interfaceC9110M7 = (InterfaceC9110M7) AbstractC1147p.m2308T0(c9181u7.f38650l);
            boolean z8 = interfaceC9110M7 != null ? interfaceC9110M7 instanceof C9092K7 : c9181u7.m15317n() == EnumC9336k8.f39329p;
            EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
            C9180U6 c9180u6 = z8 ? EnumC9062H4.f37937r.f37949p : enumC9062H4.f37949p;
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c9180u6);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                long j8 = c9180u6.f38620a;
                C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                long j9 = AbstractC4822c.f19204n;
                long j10 = AbstractC4822c.f19198h;
                long j11 = AbstractC4822c.f19194d;
                long j12 = AbstractC4822c.f19199i;
                long j13 = AbstractC4822c.f19206p;
                long j14 = AbstractC4822c.f19200j;
                long j15 = AbstractC4822c.f19214x;
                long j16 = AbstractC4822c.f19201k;
                long j17 = AbstractC4822c.f19215y;
                long j18 = AbstractC4822c.f19202l;
                long j19 = AbstractC4822c.f19195e;
                long j20 = AbstractC4822c.f19193c;
                long j21 = AbstractC4822c.f19191a;
                long j22 = AbstractC4822c.f19196f;
                long j23 = AbstractC4822c.f19192b;
                long j24 = AbstractC4822c.f19197g;
                long j25 = AbstractC4822c.f19203m;
                long j26 = AbstractC4822c.f19205o;
                long j27 = AbstractC4822c.f19207q;
                long j28 = AbstractC4822c.f19208r;
                long j29 = AbstractC4822c.f19209s;
                long j30 = AbstractC4822c.f19210t;
                long j31 = AbstractC4822c.f19211u;
                long j32 = AbstractC4822c.f19212v;
                long j33 = AbstractC4822c.f19213w;
                long j34 = c9180u6.f38624e;
                long j35 = c9180u6.f38621b;
                c6 = 1;
                long j36 = c9180u6.f38625f;
                long j37 = c9180u6.f38630k;
                Object c4370i0 = new C4370i0(j8, j34, j9, j10, j11, j35, j12, j13, j14, j15, j16, j17, j18, j36, j37, c9180u6.f38627h, j37, c9180u6.f38628i, c9180u6.f38631l, j8, j19, j20, j21, j22, j23, j24, c9180u6.f38629j, j25, j26, j27, j33, j28, j29, j30, j31, j32);
                c5155q.m8525i0(c4370i0);
                m8497O = c4370i0;
            } else {
                c6 = 1;
            }
            c5155q.m8536q(false);
            C5150n0 mo8381a = AbstractC9778V1.f41423a.mo8381a(c9180u6);
            C5150n0 mo8381a2 = AbstractC9778V1.f41424b.mo8381a(enumC9062H4);
            C5150n0[] c5150n0Arr = new C5150n0[2];
            c5150n0Arr[0] = mo8381a;
            c5150n0Arr[c6] = mo8381a2;
            AbstractC5157r.m8574b(c5150n0Arr, AbstractC6929b.m12224b(790617256, new C3920m2((C4370i0) m8497O, c9181u7, c9180u6, 22), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 13);
        }
    }

    /* renamed from: p */
    public static final void m11665p(String str, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        int i9;
        String str2;
        c5155q.m8509a0(1017366846);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if (((i9 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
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
            int i10 = c5155q.f20740P;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            List list = C9042F2.f37834d;
            if (AbstractC1147p.m2294F0(list, str)) {
                AbstractC5444k.m9025e(str);
                str2 = str;
            } else {
                str2 = "Genres";
            }
            boolean m2294F0 = AbstractC1147p.m2294F0(list, str);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C7829D4(25, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c(str2, m2294F0, (InterfaceC5040a) m8497O2, null, 0, c5155q, 384, 24);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C7829D4(26, interfaceC5122Z);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(415509993, new C3016L(interfaceC5042c, 19, interfaceC5122Z), c5155q), c5155q, 48, 2044);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10051z0(str, interfaceC5042c, i8, 0);
        }
    }

    /* renamed from: q */
    public static final void m11666q(C9181U7 c9181u7, C5155q c5155q, int i8) {
        c5155q.m8509a0(-703226212);
        if ((((c5155q.m8520g(c9181u7) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Integer num = (Integer) c9181u7.f38652n.getValue();
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(num, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            if (num != null) {
                interfaceC5122Z.setValue(num);
            }
            Integer num2 = (Integer) interfaceC5122Z.getValue();
            C9132P2 m15345m = num2 != null ? c9181u7.f38640b.m15345m(num2.intValue()) : null;
            AbstractC6063a.m10171d(num != null, null, AbstractC11155I.m18401b(AbstractC11365d.m18587r(140, 0, null, 6), 2), AbstractC11155I.m18402c(AbstractC11365d.m18587r(160, 0, null, 6), 2), null, AbstractC6929b.m12224b(-1578335884, new C9616D0(6, c9181u7), c5155q), c5155q, 200064, 18);
            boolean z8 = num != null;
            FillElement fillElement = AbstractC6079e.f24408c;
            C11368e0 m18586q = AbstractC11365d.m18586q(0.82f, 520.0f, 4, null);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C9894h5(7);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            C11160N m18405a = new C11160N(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) m8497O2, 4), m18586q), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18405a(AbstractC11155I.m18401b(AbstractC11365d.m18587r(120, 0, null, 6), 2));
            C11326B0 m18587r = AbstractC11365d.m18587r(180, 0, null, 6);
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C9894h5(8);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC6063a.m10171d(z8, fillElement, m18405a, new C11161O(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) m8497O3, 6), m18587r), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18406a(AbstractC11155I.m18402c(AbstractC11365d.m18587r(140, 0, null, 6), 2)), null, AbstractC6929b.m12224b(798510059, new C4079I(m15345m, c9180u6, c9181u7, 26), c5155q), c5155q, 200112, 16);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 14);
        }
    }

    /* renamed from: r */
    public static final void m11667r(List list, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        Iterable iterable;
        boolean z9;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(list, "entries");
        AbstractC5444k.m9028h(interfaceC5042c, "onOpenSection");
        c5155q2.m8509a0(487998978);
        int i9 = i8 | (c5155q2.m8524i(list) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S("", C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(AbstractC2810G.f9926d, c5155q2);
            String str = (String) interfaceC5122Z.getValue();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(str) | c5155q2.m8520g(list);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = AbstractC6773z.m12094v(8, (String) interfaceC5122Z.getValue(), list);
                c5155q2.m8525i0(m8497O2);
            }
            List<C7283n1> list2 = (List) m8497O2;
            c5155q2.m8536q(false);
            String str2 = (String) interfaceC5122Z.getValue();
            List list3 = (List) m8606z.getValue();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g2 = c5155q2.m8520g(str2) | c5155q2.m8520g(list3);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g2 || m8497O3 == obj) {
                String obj2 = AbstractC7049p.m12333E1((String) interfaceC5122Z.getValue()).toString();
                if (obj2.length() == 0) {
                    iterable = C1157z.f3959m;
                } else {
                    List list4 = (List) m8606z.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list4) {
                        String str3 = (String) obj3;
                        if (AbstractC7049p.m12340O0(str3, obj2, true) && !str3.equalsIgnoreCase(obj2)) {
                            arrayList.add(obj3);
                        }
                    }
                    iterable = arrayList;
                }
                m8497O3 = AbstractC1147p.m2326l1(iterable, 3);
                c5155q2.m8525i0(m8497O3);
            }
            List<String> list5 = (List) m8497O3;
            c5155q2.m8536q(false);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(6), C7723b.f31611y, c5155q2, 6);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            String str4 = (String) interfaceC5122Z.getValue();
            c5155q2.m8506Y(5004770);
            Object m8497O4 = c5155q2.m8497O();
            if (m8497O4 == obj) {
                m8497O4 = new C6371W(18, interfaceC5122Z);
                c5155q2.m8525i0(m8497O4);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O4;
            c5155q2.m8536q(false);
            AbstractC3780G1.m6997M(48, 16, interfaceC5042c2, c5155q2, null, str4, z8 ? "Buscar ajustes" : "Search settings", z8 ? "Borrar búsqueda" : "Clear search");
            c5155q2.m8506Y(14785758);
            for (String str5 : list5) {
                String str6 = z8 ? "Búsqueda reciente" : "Recent search";
                c5155q2.m8506Y(-1633490746);
                boolean m8520g3 = c5155q2.m8520g(str5);
                Object m8497O5 = c5155q2.m8497O();
                if (m8520g3 || m8497O5 == obj) {
                    m8497O5 = new C4781f(str5, interfaceC5122Z, 3);
                    c5155q2.m8525i0(m8497O5);
                }
                c5155q2.m8536q(false);
                m11668s(str5, str6, (InterfaceC5040a) m8497O5, AbstractC7296s.f29938a, AbstractC6929b.m12224b(630745724, new C5001o(str5, z8, 3), c5155q2), c5155q2, 27648, 0);
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(14829880);
            for (C7283n1 c7283n1 : list2) {
                String str7 = c7283n1.f29687c;
                c5155q2.m8506Y(-1746271574);
                boolean m8524i = ((i9 & 896) == 256) | c5155q2.m8524i(c7283n1);
                Object m8497O6 = c5155q2.m8497O();
                if (m8524i || m8497O6 == obj) {
                    m8497O6 = new C2492k2(interfaceC5042c, c7283n1, interfaceC5122Z, 29);
                    c5155q2.m8525i0(m8497O6);
                }
                c5155q2.m8536q(false);
                m11668s(str7, c7283n1.f29686b, (InterfaceC5040a) m8497O6, null, null, c5155q2, 0, 24);
            }
            if (AbstractC7049p.m12354c1((String) AbstractC10303E.m16465s(c5155q2, false, 14840854, interfaceC5122Z)) || !list2.isEmpty()) {
                c5155q2 = c5155q2;
                z9 = false;
            } else {
                float f8 = 4;
                String str8 = z8 ? "Ningún ajuste coincide." : "No setting matches that.";
                z9 = false;
                AbstractC4237E3.m7395b(str8, AbstractC6075a.m10201l(c7735n, f8, 2, 0.0f, f8, 4), AbstractC7504j.m13023a(c5155q2).f30949b, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q2, 48, 0, 65528);
                c5155q2 = c5155q2;
            }
            c5155q2.m8536q(z9);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(list, z8, interfaceC5042c, interfaceC7738q, i8, 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0056  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11668s(String str, String str2, InterfaceC5040a interfaceC5040a, C6928a c6928a, C6928a c6928a2, C5155q c5155q, int i8, int i9) {
        C6928a c6928a3;
        int i10;
        C6928a c6928a4;
        C6928a c6928a5;
        C6928a c6928a6;
        C5154p0 m8541v;
        c5155q.m8509a0(-2065005148);
        int i11 = (c5155q.m8520g(str) ? 4 : 2) | i8 | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        int i12 = i9 & 8;
        if (i12 != 0) {
            i11 |= 3072;
        } else if ((i8 & 3072) == 0) {
            c6928a3 = c6928a;
            i11 |= c5155q.m8524i(c6928a3) ? 2048 : 1024;
            i10 = i9 & 16;
            if (i10 == 0) {
                i11 |= 24576;
            } else if ((i8 & 24576) == 0) {
                c6928a4 = c6928a2;
                i11 |= c5155q.m8524i(c6928a4) ? 16384 : 8192;
                if ((i11 & 9363) == 9362 || !c5155q.m8487E()) {
                    C6928a c6928a7 = i12 != 0 ? null : c6928a3;
                    C6928a c6928a8 = i10 != 0 ? null : c6928a4;
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    float f8 = 12;
                    C6928a c6928a9 = c6928a7;
                    C6928a c6928a10 = c6928a8;
                    AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), false, null, new C3220h(0), interfaceC5040a, 3), AbstractC1523g.m3266b(f8), m6858c.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1391425729, new C5354h1(c6928a9, c6928a10, m6858c, str, str2), c5155q), c5155q, 12582912, 112);
                    c6928a5 = c6928a9;
                    c6928a6 = c6928a10;
                } else {
                    c5155q.m8500S();
                    c6928a6 = c6928a4;
                    c6928a5 = c6928a3;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3864b1(str, str2, interfaceC5040a, c6928a5, c6928a6, i8, i9);
                    return;
                }
                return;
            }
            c6928a4 = c6928a2;
            if ((i11 & 9363) == 9362) {
            }
            if (i12 != 0) {
            }
            if (i10 != 0) {
            }
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
            float f82 = 12;
            C6928a c6928a92 = c6928a7;
            C6928a c6928a102 = c6928a8;
            AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m6858c2, AbstractC1523g.m3266b(f82), 0.0f, c5155q, 6, 4), false, null, new C3220h(0), interfaceC5040a, 3), AbstractC1523g.m3266b(f82), m6858c2.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c2.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1391425729, new C5354h1(c6928a92, c6928a102, m6858c2, str, str2), c5155q), c5155q, 12582912, 112);
            c6928a5 = c6928a92;
            c6928a6 = c6928a102;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        c6928a3 = c6928a;
        i10 = i9 & 16;
        if (i10 == 0) {
        }
        c6928a4 = c6928a2;
        if ((i11 & 9363) == 9362) {
        }
        if (i12 != 0) {
        }
        if (i10 != 0) {
        }
        C3693q m6858c22 = AbstractC3692p.m6858c(c5155q);
        float f822 = 12;
        C6928a c6928a922 = c6928a7;
        C6928a c6928a1022 = c6928a8;
        AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m6858c22, AbstractC1523g.m3266b(f822), 0.0f, c5155q, 6, 4), false, null, new C3220h(0), interfaceC5040a, 3), AbstractC1523g.m3266b(f822), m6858c22.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c22.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1391425729, new C5354h1(c6928a922, c6928a1022, m6858c22, str, str2), c5155q), c5155q, 12582912, 112);
        c6928a5 = c6928a922;
        c6928a6 = c6928a1022;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: t */
    public static final void m11669t(C9402s0 c9402s0, C5155q c5155q, int i8) {
        int i9 = 2;
        AbstractC5444k.m9028h(c9402s0, "app");
        c5155q.m8509a0(-1188049795);
        if ((((c5155q.m8520g(c9402s0) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5148m0 abstractC5148m0 = AbstractC1652w0.f5726f;
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(abstractC5148m0);
            Float f8 = (Float) c9402s0.f39702u.getValue();
            float floatValue = f8 != null ? f8.floatValue() : c9402s0.f39701t.m8386f();
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(interfaceC6447b) | c5155q.m8514d(floatValue);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C6448c(interfaceC6447b.mo615b() * floatValue, interfaceC6447b.mo625p());
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC9778V1.f41425c.mo8381a(c9402s0), abstractC5148m0.mo8381a((InterfaceC6447b) m8497O)}, AbstractC6929b.m12224b(-1382010947, new C9397r4(c9402s0, i9), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9981r2(i8, i9, c9402s0);
        }
    }

    /* renamed from: u */
    public static final void m11670u(final C7586q c7586q, final InterfaceC7738q interfaceC7738q, final InterfaceC5042c interfaceC5042c, final C7267i0 c7267i0, final InterfaceC7725d interfaceC7725d, final InterfaceC1031j interfaceC1031j, final C6928a c6928a, C5155q c5155q, final int i8, final int i9) {
        int i10;
        C6928a c6928a2;
        int i11 = 0;
        c5155q.m8509a0(-605638725);
        int i12 = i8 | (c5155q.m8520g(c7586q) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q.m8524i(c7267i0) ? 16384 : 8192) | (c5155q.m8514d(1.0f) ? 8388608 : 4194304) | (c5155q.m8520g(null) ? 67108864 : 33554432) | (c5155q.m8516e(1) ? 536870912 : 268435456);
        if ((i9 & 14) == 0) {
            i10 = i9 | (c5155q.m8522h(true) ? 4 : 2);
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((1533916891 & i12) == 306783378 && (i10 & 91) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C10781h m13174b = AbstractC7569D.m13174b(c7586q.f31324a, interfaceC1031j, c5155q);
            int i13 = i12 >> 3;
            C7583n m13187f = AbstractC7585p.m13187f(m13174b, c7586q.f31326c, interfaceC5042c, c7267i0, interfaceC1031j, null, c5155q, (i13 & 7168) | (i13 & 896) | 72 | 24576 | ((i12 >> 12) & 458752), 64);
            InterfaceC10887i interfaceC10887i = m13174b.f45928x;
            boolean z8 = interfaceC10887i instanceof C7590u;
            Object obj = C5145l.f20694a;
            if (z8) {
                c5155q.m8507Z(-2079329304);
                C3930o2 c3930o2 = new C3930o2(interfaceC10887i, c6928a, m13187f, interfaceC7725d, interfaceC1031j, 6);
                c5155q.m8504W(Integer.rotateLeft(-888190719, 1), AbstractC6929b.f27766a);
                Object m8497O = c5155q.m8497O();
                if (m8497O == obj) {
                    c6928a2 = new C6928a(c3930o2, true, -888190719);
                    c5155q.m8525i0(c6928a2);
                } else {
                    AbstractC5444k.m9026f(m8497O, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
                    c6928a2 = (C6928a) m8497O;
                    c6928a2.m12222k(c3930o2);
                }
                C6928a c6928a3 = c6928a2;
                c5155q.m8536q(false);
                AbstractC12295c.m19524a(interfaceC7738q, interfaceC7725d, true, c6928a3, c5155q, 3510, 0);
                c5155q.m8536q(false);
            } else {
                c5155q.m8507Z(-2080018031);
                c5155q.m8507Z(733328855);
                HashMap hashMap = AbstractC0254s.f848a;
                AbstractC5444k.m9023c(interfaceC7725d, C7723b.f31599m);
                c5155q.m8506Y(-1710100211);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj) {
                    m8497O2 = new C0260v(interfaceC7725d, true);
                    c5155q.m8525i0(m8497O2);
                }
                C0260v c0260v = (C0260v) m8497O2;
                c5155q.m8536q(false);
                c5155q.m8507Z(-1323940314);
                int i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                C6928a c6928a4 = new C6928a(new C1043t(i11, interfaceC7738q), true, -1586257396);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(interfaceC5040a);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c0260v);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
                }
                c6928a4.mo360e(new C5076B0(c5155q), c5155q, 0);
                c5155q.m8507Z(2058660585);
                c6928a.mo360e(new C7595z(C6076b.f24403a, m13187f, interfaceC7725d, interfaceC1031j), c5155q, Integer.valueOf(i10 & 112));
                c5155q.m8536q(false);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
                c5155q.m8536q(false);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(interfaceC7738q, interfaceC5042c, c7267i0, interfaceC7725d, interfaceC1031j, c6928a, i8, i9) { // from class: h4.B

                /* renamed from: n */
                public final /* synthetic */ InterfaceC7738q f31261n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f31262o;

                /* renamed from: p */
                public final /* synthetic */ C7267i0 f31263p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC7725d f31264q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC1031j f31265r;

                /* renamed from: s */
                public final /* synthetic */ C6928a f31266s;

                /* renamed from: t */
                public final /* synthetic */ int f31267t;

                {
                    this.f31267t = i9;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1769905);
                    int m8587h02 = AbstractC5157r.m8587h0(this.f31267t);
                    C7586q c7586q2 = C7586q.this;
                    C6928a c6928a5 = this.f31266s;
                    AbstractC6569A.m11670u(c7586q2, this.f31261n, this.f31262o, this.f31263p, this.f31264q, this.f31265r, c6928a5, (C5155q) obj2, m8587h0, m8587h02);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: v */
    public static final void m11671v(C7595z c7595z, C7735n c7735n, C7583n c7583n, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8, boolean z8, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n2;
        C7583n c7583n2;
        InterfaceC7725d interfaceC7725d2;
        InterfaceC1031j interfaceC1031j2;
        float f9;
        boolean z9;
        C7735n c7735n3;
        C7583n c7583n3;
        InterfaceC7725d interfaceC7725d3;
        InterfaceC1031j interfaceC1031j3;
        float f10;
        boolean z10;
        c5155q.m8509a0(880638523);
        if ((i8 & 14) == 0) {
            i9 = (c5155q.m8520g(c7595z) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i10 = i9 | 176;
        if ((i8 & 7168) == 0) {
            i10 = i9 | 1200;
        }
        if ((57344 & i8) == 0) {
            i10 |= 8192;
        }
        if ((458752 & i8) == 0) {
            i10 |= 65536;
        }
        if ((3670016 & i8) == 0) {
            i10 |= 524288;
        }
        if ((29360128 & i8) == 0) {
            i10 |= 4194304;
        }
        if ((234881024 & i8) == 0) {
            i10 |= 33554432;
        }
        if ((191739611 & i10) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n3 = c7735n;
            c7583n3 = c7583n;
            interfaceC7725d3 = interfaceC7725d;
            interfaceC1031j3 = interfaceC1031j;
            f10 = f8;
            z10 = z8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                c7735n2 = C7735n.f31624m;
                c7583n2 = c7595z.f31351b;
                c7595z.getClass();
                interfaceC7725d2 = c7595z.f31352c;
                interfaceC1031j2 = c7595z.f31353d;
                c7595z.getClass();
                c7595z.getClass();
                c7595z.getClass();
                f9 = 1.0f;
                z9 = true;
            } else {
                c5155q.m8500S();
                c7735n2 = c7735n;
                c7583n2 = c7583n;
                interfaceC7725d2 = interfaceC7725d;
                interfaceC1031j2 = interfaceC1031j;
                f9 = f8;
                z9 = z8;
            }
            c5155q.m8537r();
            C10883e c10883e = AbstractC7569D.f31270b;
            InterfaceC7738q mo483j = (z9 ? AbstractC10102f.m16048O(c7735n2) : c7735n2).mo483j(new ContentPainterElement(c7583n2, interfaceC7725d2, interfaceC1031j2, f9));
            C7568C c7568c = C7568C.f31268a;
            c5155q.m8507Z(544976794);
            int i11 = c5155q.f20740P;
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8507Z(1405779621);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(new C0399L(21, c1388j));
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c7568c);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            }
            AbstractC5147m.m8422A(c5155q, true, false, false);
            c7735n3 = c7735n2;
            c7583n3 = c7583n2;
            interfaceC7725d3 = interfaceC7725d2;
            interfaceC1031j3 = interfaceC1031j2;
            f10 = f9;
            z10 = z9;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7566A(c7595z, c7735n3, c7583n3, interfaceC7725d3, interfaceC1031j3, f10, z10, i8);
        }
    }

    /* renamed from: w */
    public static final void m11672w(EnumC9336k8 enumC9336k8, long j8, C5155q c5155q, int i8) {
        c5155q.m8509a0(288338288);
        int i9 = (c5155q.m8516e(enumC9336k8.ordinal()) ? 4 : 2) | i8 | (c5155q.m8518f(j8) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int ordinal = enumC9336k8.ordinal();
            C7735n c7735n = C7735n.f31624m;
            if (ordinal == 0) {
                c5155q.m8506Y(-48557625);
                AbstractC4239F0.m7398b(AbstractC3488b.m6365F(), null, AbstractC6079e.m10221l(c7735n, 24), j8, c5155q, ((i9 << 6) & 7168) | 432, 0);
                c5155q.m8536q(false);
            } else if (ordinal == 1) {
                c5155q.m8506Y(-48460347);
                AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, AbstractC6079e.m10221l(c7735n, 24), j8, c5155q, ((i9 << 6) & 7168) | 432, 0);
                c5155q.m8536q(false);
            } else if (ordinal == 2) {
                c5155q.m8506Y(-2079769959);
                AbstractC9778V1.m15946h(j8, AbstractC6079e.m10221l(c7735n, 21), c5155q, ((i9 >> 3) & 14) | 48);
                c5155q.m8536q(false);
            } else if (ordinal == 3) {
                c5155q.m8506Y(-2079767975);
                AbstractC9778V1.m15940b(j8, AbstractC6079e.m10221l(c7735n, 21), c5155q, ((i9 >> 3) & 14) | 48);
                c5155q.m8536q(false);
            } else {
                if (ordinal != 4) {
                    throw AbstractC0165m.m411w(-2079777041, c5155q, false);
                }
                c5155q.m8506Y(-48231133);
                AbstractC4239F0.m7398b(AbstractC3487a.m6313R(), null, AbstractC6079e.m10221l(c7735n, 23), j8, c5155q, ((i9 << 6) & 7168) | 432, 0);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4175p(enumC9336k8, j8, i8);
        }
    }

    /* renamed from: x */
    public static final void m11673x(C9181U7 c9181u7, C5155q c5155q, int i8) {
        C5155q c5155q2;
        c5155q.m8509a0(1760198593);
        if ((((c5155q.m8520g(c9181u7) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q2 = c5155q;
            AbstractC12295c.m19524a(AbstractC6079e.f24408c, null, false, AbstractC6929b.m12224b(814255019, new C9616D0(7, c9181u7), c5155q), c5155q2, 3078, 6);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 15);
        }
    }

    /* renamed from: y */
    public static final void m11674y(int i8, C5155q c5155q, String str, boolean z8) {
        c5155q.m8509a0(54373696);
        if ((((c5155q.m8520g(str) ? 4 : 2) | i8 | (c5155q.m8522h(z8) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4358f3.m7462a(AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 56, 0.0f, 2), AbstractC1523g.m3266b(10), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p, 0L, 0.0f, 0.0f, AbstractC10108l.m16105H(2, ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a), AbstractC6929b.m12224b(1824878811, new C5001o(str, z8, 4), c5155q), c5155q, 12582918, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3909k1(str, z8, i8, 3);
        }
    }

    /* renamed from: z */
    public static final void m11675z(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(-316795116);
        if ((((c5155q.m8522h(z8) ? 4 : 2) | i8) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            float f8 = 10;
            AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC6079e.m10218i(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), 56, 0.0f, 2), m6858c, AbstractC1523g.m3266b(f8), 1.02f, c5155q, 3072, 0), false, null, new C3220h(0), interfaceC5040a, 3), AbstractC1523g.m3266b(f8), m6858c.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(685000537, new C3984z1(m6858c, z8), c5155q), c5155q, 12582912, 112);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3868c0(z8, interfaceC5040a, interfaceC7738q, i8);
        }
    }

    /* renamed from: K */
    public abstract int mo11676K(C10197v c10197v);
}
