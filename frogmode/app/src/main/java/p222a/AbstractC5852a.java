package p222a;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.UserAvatar;
import com.anilili.data.model.Viewer;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0399L;
import p039E4.C0834f0;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.AbstractC1022e0;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1519c;
import p069I.C1520d;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.C1616k0;
import p085J7.AbstractC1957d;
import p091K4.AbstractC2410e4;
import p091K4.C2477j1;
import p091K4.C2513l9;
import p091K4.C2527m9;
import p091K4.C2535n3;
import p093K6.C2715b;
import p102L6.EnumC2975a;
import p109M4.C3010F;
import p109M4.C3011G;
import p109M4.C3012H;
import p109M4.C3015K;
import p109M4.C3017M;
import p109M4.C3018N;
import p109M4.C3023T;
import p109M4.C3036d;
import p111M6.AbstractC3097c;
import p121O0.C3220h;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3513d;
import p133P4.C3518i;
import p133P4.C3529t;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.AbstractC3780G1;
import p150R4.C3844W2;
import p150R4.C3859a1;
import p150R4.C3862b;
import p150R4.C3865b2;
import p150R4.C3875d2;
import p150R4.C3883f0;
import p150R4.C3900i2;
import p150R4.C3974x1;
import p153R7.AbstractC4002a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4283O0;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.C4370i0;
import p167T4.AbstractC4582z;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p175U4.C4771G;
import p175U4.C4782g;
import p178U7.C4807b;
import p180V0.C4871t;
import p181V1.C4883f;
import p181V1.C4888k;
import p184V4.AbstractC4925I1;
import p184V4.C4989k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5176B;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p205X7.AbstractC5693p;
import p205X7.C5682e;
import p205X7.C5683f;
import p205X7.C5700w;
import p219Z4.C5842z;
import p222a.AbstractC5852a;
import p228a5.AbstractC5927D0;
import p228a5.AbstractC5988i;
import p228a5.AbstractC6002p;
import p228a5.C5956S0;
import p228a5.C5958T0;
import p228a5.C5959U;
import p228a5.C5960U0;
import p228a5.C5962V0;
import p228a5.C5963W;
import p228a5.C5964W0;
import p228a5.C5966X0;
import p228a5.C5971a;
import p228a5.C5990j;
import p228a5.C6011t0;
import p228a5.EnumC6008s;
import p228a5.EnumC6014v;
import p239b5.C6365P;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p266e7.C7047n;
import p282g5.AbstractC7501g;
import p282g5.AbstractC7504j;
import p285h.C7521b;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p304j$.util.stream.Collectors;
import p304j$.util.stream.Stream;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p380r4.C10780g;
import p380r4.C10781h;
import p404u4.InterfaceC11312e;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11442u;
import p408v0.C11443v;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: a.a */
/* loaded from: classes3.dex */
public abstract class AbstractC5852a {

    /* renamed from: a */
    public static C11428g f23063a;

    /* renamed from: b */
    public static C11428g f23064b;

    /* renamed from: c */
    public static C11428g f23065c;

    /* renamed from: d */
    public static C11428g f23066d;

    /* renamed from: e */
    public static C11428g f23067e;

    /* renamed from: f */
    public static C11428g f23068f;

    /* renamed from: g */
    public static C11428g f23069g;

    /* renamed from: h */
    public static C11428g f23070h;

    /* renamed from: i */
    public static C11428g f23071i;

    /* renamed from: j */
    public static C11428g f23072j;

    /* renamed from: k */
    public static Boolean f23073k;

    /* renamed from: l */
    public static Boolean f23074l;

    /* renamed from: m */
    public static Boolean f23075m;

    /* renamed from: n */
    public static Boolean f23076n;

    /* renamed from: A */
    public static final float m9638A(long j8) {
        return Float.intBitsToFloat((int) (j8 >> 32));
    }

    /* renamed from: B */
    public static final C11428g m9639B() {
        C11428g c11428g = f23067e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.FilterList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(10.0f, 18.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 6.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(18.0f);
        c5144k0.m8411o(21.0f, 6.0f);
        c5144k0.m8411o(3.0f, 6.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 6.0f, 13.0f, 12.0f, -2.0f);
        AbstractC0165m.m380C(c5144k0, 6.0f, 11.0f, 2.0f);
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23067e = m18651b;
        return m18651b;
    }

    /* renamed from: C */
    public static final C11428g m9640C() {
        C11428g c11428g = f23068f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(7.41f, 8.59f));
        arrayList.add(new C11435n(12.0f, 13.17f));
        arrayList.add(new C11443v(4.59f, -4.58f));
        arrayList.add(new C11435n(18.0f, 10.0f));
        arrayList.add(new C11443v(-6.0f, 6.0f));
        arrayList.add(new C11443v(-6.0f, -6.0f));
        arrayList.add(new C11443v(1.41f, -1.41f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23068f = m18651b;
        return m18651b;
    }

    /* renamed from: D */
    public static float m9641D(ByteBuffer byteBuffer, boolean z8, boolean z9) {
        if (z9) {
            if (z8) {
                return byteBuffer.getShort();
            }
            float f8 = byteBuffer.getFloat();
            return AbstractC5617G.m9296h(f8 * (f8 < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z8) {
            return byteBuffer.getFloat();
        }
        short s7 = byteBuffer.getShort();
        return s7 / (s7 < 0 ? 32768 : 32767);
    }

    /* renamed from: E */
    public static final C11428g m9642E() {
        C11428g c11428g = f23072j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.PlayCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(10.0f, 16.5f);
        c5144k0.m8412p(6.0f, -4.5f);
        c5144k0.m8412p(-6.0f, -4.5f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 2.0f);
        c5144k0.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        c5144k0.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        c5144k0.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        c5144k0.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 20.0f);
        c5144k0.m8407k(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        c5144k0.m8415s(3.59f, -8.0f, 8.0f, -8.0f);
        c5144k0.m8415s(8.0f, 3.59f, 8.0f, 8.0f);
        c5144k0.m8415s(-3.59f, 8.0f, -8.0f, 8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23072j = m18651b;
        return m18651b;
    }

    /* renamed from: F */
    public static final C11428g m9643F() {
        C11428g c11428g = f23070h;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.RemoveCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(7.0f, 11.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(7.0f, 11.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 2.0f);
        c5144k0.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        c5144k0.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        c5144k0.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        c5144k0.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 20.0f);
        c5144k0.m8407k(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        c5144k0.m8415s(3.59f, -8.0f, 8.0f, -8.0f);
        c5144k0.m8415s(8.0f, 3.59f, 8.0f, 8.0f);
        c5144k0.m8415s(-3.59f, 8.0f, -8.0f, 8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23070h = m18651b;
        return m18651b;
    }

    /* renamed from: G */
    public static final C11428g m9644G() {
        C11428g c11428g = f23071i;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.SportsEsports", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(21.58f, 16.09f);
        c5144k0.m8412p(-1.09f, -7.66f);
        c5144k0.m8406j(20.21f, 6.46f, 18.52f, 5.0f, 16.53f, 5.0f);
        c5144k0.m8409m(7.47f);
        c5144k0.m8406j(5.48f, 5.0f, 3.79f, 6.46f, 3.51f, 8.43f);
        c5144k0.m8412p(-1.09f, 7.66f);
        c5144k0.m8406j(2.2f, 17.63f, 3.39f, 19.0f, 4.94f, 19.0f);
        c5144k0.m8410n(0.0f);
        c5144k0.m8407k(0.68f, 0.0f, 1.32f, -0.27f, 1.8f, -0.75f);
        c5144k0.m8411o(9.0f, 16.0f);
        c5144k0.m8410n(6.0f);
        c5144k0.m8412p(2.25f, 2.25f);
        c5144k0.m8407k(0.48f, 0.48f, 1.13f, 0.75f, 1.8f, 0.75f);
        c5144k0.m8410n(0.0f);
        c5144k0.m8406j(20.61f, 19.0f, 21.8f, 17.63f, 21.58f, 16.09f);
        c5144k0.m8405i();
        c5144k0.m8413q(11.0f, 11.0f);
        c5144k0.m8409m(9.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8409m(8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8409m(6.0f);
        c5144k0.m8421y(-1.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8420x(8.0f);
        c5144k0.m8410n(1.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8420x(11.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(15.0f, 10.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c5144k0.m8407k(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c5144k0.m8415s(1.0f, 0.45f, 1.0f, 1.0f);
        c5144k0.m8406j(16.0f, 9.55f, 15.55f, 10.0f, 15.0f, 10.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(17.0f, 13.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c5144k0.m8407k(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c5144k0.m8415s(1.0f, 0.45f, 1.0f, 1.0f);
        c5144k0.m8406j(18.0f, 12.55f, 17.55f, 13.0f, 17.0f, 13.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23071i = m18651b;
        return m18651b;
    }

    /* renamed from: H */
    public static final boolean m9645H(long j8) {
        return ((int) (j8 & 4294967295L)) != 0;
    }

    /* renamed from: I */
    public static boolean m9646I(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f23073k == null) {
            f23073k = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (f23073k.booleanValue() && Build.VERSION.SDK_INT < 24) {
            return true;
        }
        if (f23074l == null) {
            f23074l = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f23074l.booleanValue()) {
            return !AbstractC7972S3.m13611z() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    /* renamed from: J */
    public static final boolean m9647J(String str) {
        String obj;
        boolean z8;
        if (str != null && (obj = AbstractC7049p.m12337I1(str).toString()) != null) {
            C7042i c7042i = (C7042i) AbstractC7049p.m12358g1(obj).iterator();
            if (c7042i.hasNext() && AbstractC5444k.m9023c(AbstractC7049p.m12333E1((String) c7042i.next()).toString(), "#EXTM3U")) {
                loop0: while (true) {
                    while (c7042i.hasNext()) {
                        String obj2 = AbstractC7049p.m12333E1((String) c7042i.next()).toString();
                        if (z8 && obj2.length() > 0 && !AbstractC7049p.m12371t1(obj2, '#')) {
                            return true;
                        }
                        z8 = AbstractC7056w.m12391I0(obj2, "#EXT-X-STREAM-INF:", false) || AbstractC7056w.m12391I0(obj2, "#EXTINF:", false);
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: K */
    public static final LinkedHashMap m9648K(Map map, Map map2) {
        AbstractC5444k.m9028h(map, "local");
        AbstractC5444k.m9028h(map2, "account");
        LinkedHashSet m2242U = AbstractC1130L.m2242U(map.keySet(), map2.keySet());
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2242U, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj : m2242U) {
            long longValue = ((Number) obj).longValue();
            Integer num = (Integer) map.get(Long.valueOf(longValue));
            int i8 = 0;
            int intValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) map2.get(Long.valueOf(longValue));
            if (num2 != null) {
                i8 = num2.intValue();
            }
            linkedHashMap.put(obj, Integer.valueOf(Math.max(intValue, i8)));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    /* renamed from: L */
    public static void m9649L(ByteBuffer byteBuffer, C4883f c4883f, ByteBuffer byteBuffer2, C4883f c4883f2, C4888k c4888k, int i8, boolean z8) {
        boolean z9 = c4883f.f19513c == 2;
        boolean z10 = c4883f2.f19513c == 2;
        int i9 = c4888k.f19525a;
        float[] fArr = new float[i9];
        int i10 = c4888k.f19526b;
        float[] fArr2 = new float[i10];
        for (int i11 = 0; i11 < i8; i11++) {
            if (z8) {
                int position = byteBuffer2.position();
                for (int i12 = 0; i12 < i10; i12++) {
                    fArr2[i12] = m9641D(byteBuffer2, z10, z10);
                }
                byteBuffer2.position(position);
            }
            for (int i13 = 0; i13 < i9; i13++) {
                fArr[i13] = m9641D(byteBuffer, z9, z10);
            }
            for (int i14 = 0; i14 < i10; i14++) {
                for (int i15 = 0; i15 < i9; i15++) {
                    fArr2[i14] = (c4888k.f19527c[(i15 * i10) + i14] * fArr[i15]) + fArr2[i14];
                }
                if (z10) {
                    byteBuffer2.putShort((short) AbstractC5617G.m9296h(fArr2[i14], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(AbstractC5617G.m9296h(fArr2[i14], -1.0f, 1.0f));
                }
                fArr2[i14] = 0.0f;
            }
        }
    }

    /* renamed from: M */
    public static final long m9650M(float f8, long j8) {
        return (Float.isNaN(f8) || f8 >= 1.0f) ? j8 : C10548x.m17061c(C10548x.m17063e(j8) * f8, j8);
    }

    /* renamed from: N */
    public static final byte[] m9651N(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m9683v(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC5444k.m9027g(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* renamed from: O */
    public static final C0911j m9652O(int i8, int i9, List list) {
        Integer num;
        Integer num2;
        AbstractC5444k.m9028h(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2477j1 c2477j1 = (C2477j1) it.next();
            if (i9 >= c2477j1.f8957a && ((num = c2477j1.f8958b) == null || i9 <= num.intValue())) {
                int i10 = (i9 - c2477j1.f8957a) + c2477j1.f8960d;
                if (i10 >= 1 && ((num2 = c2477j1.f8961e) == null || i10 <= num2.intValue())) {
                    int i11 = c2477j1.f8959c;
                    if (i11 != i8 || i10 != i9) {
                        return new C0911j(Integer.valueOf(i11), Integer.valueOf(i10));
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: P */
    public static final boolean m9653P(C5155q c5155q) {
        c5155q.m8506Y(142400125);
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q.m8506Y(5004770);
        boolean m8520g = c5155q.m8520g(context);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8520g || m8497O == obj) {
            Object systemService = context.getSystemService("accessibility");
            m8497O = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            c5155q.m8525i0(m8497O);
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) m8497O;
        Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == obj) {
            m507h = AbstractC5157r.m8564S(Boolean.valueOf(m9654Q(accessibilityManager)), C5112U.f20651r);
            c5155q.m8525i0(m507h);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1633490746);
        boolean m8524i = c5155q.m8524i(accessibilityManager);
        Object m8497O2 = c5155q.m8497O();
        if (m8524i || m8497O2 == obj) {
            m8497O2 = new C0163k(accessibilityManager, 14, interfaceC5122Z);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8576c(accessibilityManager, (InterfaceC5042c) m8497O2, c5155q);
        boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        c5155q.m8536q(false);
        return booleanValue;
    }

    /* renamed from: Q */
    public static final boolean m9654Q(AccessibilityManager accessibilityManager) {
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        AbstractC5444k.m9027g(enabledAccessibilityServiceList, "getEnabledAccessibilityServiceList(...)");
        return !enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r11 == r2) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cd, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x004b, code lost:
    
        if (r11 == r2) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v3, types: [V6.e] */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9655R(String str, C2535n3 c2535n3, AbstractC3097c abstractC3097c) {
        C2513l9 c2513l9;
        Object obj;
        int i8;
        C2535n3 c2535n32;
        String str2;
        if (abstractC3097c instanceof C2513l9) {
            c2513l9 = (C2513l9) abstractC3097c;
            int i9 = c2513l9.f9073s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2513l9.f9073s = i9 - Integer.MIN_VALUE;
                obj = c2513l9.f9072r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2513l9.f9073s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2513l9.f9070p = str;
                    c2513l9.f9071q = c2535n3;
                    c2513l9.f9073s = 1;
                    obj = m9656S(c2535n3, str, c2513l9);
                    c2535n32 = c2535n3;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = c2513l9.f9070p;
                        AbstractC4759u.m7881Y(obj);
                        if (((Boolean) obj).booleanValue()) {
                            return str2;
                        }
                        return null;
                    }
                    ?? r10 = c2513l9.f9071q;
                    str = c2513l9.f9070p;
                    AbstractC4759u.m7881Y(obj);
                    c2535n32 = r10;
                }
                if (!((Boolean) obj).booleanValue()) {
                    return str;
                }
                C7047n c7047n = AbstractC2410e4.f8727a;
                AbstractC5444k.m9028h(str, "masterUrl");
                int length = str.length();
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        char charAt = str.charAt(i10);
                        if (charAt == '?' || charAt == '#') {
                            break;
                        }
                        i10++;
                    } else {
                        i10 = -1;
                        break;
                    }
                }
                Integer valueOf = Integer.valueOf(i10);
                if (i10 < 0) {
                    valueOf = null;
                }
                int intValue = valueOf != null ? valueOf.intValue() : str.length();
                String substring = str.substring(0, intValue);
                AbstractC5444k.m9027g(substring, "substring(...)");
                if (AbstractC7056w.m12383A0(substring, "/master.m3u8", false)) {
                    String m12364m1 = AbstractC7049p.m12364m1(substring, "master.m3u8");
                    String substring2 = str.substring(intValue);
                    AbstractC5444k.m9027g(substring2, "substring(...)");
                    str2 = m12364m1 + "index-f1-v1-a1.m3u8" + substring2;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    c2513l9.f9070p = str2;
                    c2513l9.f9071q = null;
                    c2513l9.f9073s = 2;
                    obj = m9656S(c2535n32, str2, c2513l9);
                }
                return null;
            }
        }
        c2513l9 = new C2513l9(abstractC3097c);
        obj = c2513l9.f9072r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2513l9.f9073s;
        if (i8 != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|25|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9656S(InterfaceC5044e interfaceC5044e, String str, AbstractC3097c abstractC3097c) {
        C2527m9 c2527m9;
        int i8;
        if (abstractC3097c instanceof C2527m9) {
            c2527m9 = (C2527m9) abstractC3097c;
            int i9 = c2527m9.f9118q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2527m9.f9118q = i9 - Integer.MIN_VALUE;
                Object obj = c2527m9.f9117p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2527m9.f9118q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2527m9.f9118q = 1;
                    obj = interfaceC5044e.mo3i(str, c2527m9);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                boolean z8 = m9647J((String) obj);
                return Boolean.valueOf(z8);
            }
        }
        c2527m9 = new C2527m9(abstractC3097c);
        Object obj3 = c2527m9.f9117p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2527m9.f9118q;
        if (i8 != 0) {
        }
        boolean z82 = m9647J((String) obj3);
        return Boolean.valueOf(z82);
    }

    /* renamed from: T */
    public static C5682e m9657T(String str, C5060l c5060l) {
        Stream filter;
        AbstractC4587d.m7629G(str);
        AbstractC5693p m9488z = C5700w.m9488z(str);
        if (m9488z.mo9476h()) {
            m9488z.mo9470g();
            filter = AbstractC4002a.m7157H(c5060l, C5060l.class).filter(new C5683f(m9488z, c5060l, 1));
        } else {
            m9488z.mo9470g();
            filter = AbstractC4002a.m7157H(c5060l, C5060l.class).filter(new C5683f(m9488z, c5060l, 0));
        }
        C5682e c5682e = (C5682e) filter.collect(Collectors.toCollection(new C4807b(5)));
        m9488z.mo9470g();
        return c5682e;
    }

    /* renamed from: U */
    public static C5060l m9658U(String str, C5060l c5060l) {
        AbstractC4587d.m7629G(str);
        return AbstractC5427e.m8932p(C5700w.m9488z(str), c5060l);
    }

    /* renamed from: V */
    public static int m9659V(Context context, int i8) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i8});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: W */
    public static final ExtractedText m9660W(C5176B c5176b) {
        ExtractedText extractedText = new ExtractedText();
        String str = c5176b.f20867a.f13147m;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j8 = c5176b.f20868b;
        extractedText.selectionStart = C3616L.m6720e(j8);
        extractedText.selectionEnd = C3616L.m6719d(j8);
        extractedText.flags = !AbstractC7049p.m12341P0(c5176b.f20867a.f13147m, '\n') ? 1 : 0;
        return extractedText;
    }

    /* renamed from: X */
    public static final C10334d m9661X(InterfaceC1041r interfaceC1041r) {
        C10334d m2127e = AbstractC1022e0.m2127e(interfaceC1041r);
        long mo2089f = interfaceC1041r.mo2089f(AbstractC10102f.m16042I(m2127e.f44135a, m2127e.f44136b));
        long mo2089f2 = interfaceC1041r.mo2089f(AbstractC10102f.m16042I(m2127e.f44137c, m2127e.f44138d));
        return new C10334d(C10333c.m16533f(mo2089f), C10333c.m16534g(mo2089f), C10333c.m16533f(mo2089f2), C10333c.m16534g(mo2089f2));
    }

    /* renamed from: a */
    public static final C1519c m9662a(float f8) {
        C1520d c1520d = new C1520d(f8);
        return new C1519c(c1520d, c1520d, c1520d, c1520d);
    }

    /* renamed from: b */
    public static final C1519c m9663b(float f8, float f9, float f10, float f11) {
        return new C1519c(new C1520d(f8), new C1520d(f9), new C1520d(f10), new C1520d(f11));
    }

    /* renamed from: c */
    public static C1519c m9664c(float f8, float f9, float f10, float f11, int i8) {
        if ((i8 & 1) != 0) {
            f8 = 0;
        }
        if ((i8 & 2) != 0) {
            f9 = 0;
        }
        if ((i8 & 4) != 0) {
            f10 = 0;
        }
        if ((i8 & 8) != 0) {
            f11 = 0;
        }
        return m9663b(f8, f9, f10, f11);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0242  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9665d(String str, String str2, String str3, boolean z8, String str4, boolean z9, String str5, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8, int i9) {
        int i10;
        String str6;
        int i11;
        String str7;
        String str8;
        Object m8497O;
        C5112U c5112u;
        Object m507h;
        InterfaceC5122Z interfaceC5122Z;
        Object m507h2;
        Object m8497O2;
        boolean z10;
        boolean m8520g;
        Object m8497O3;
        Uri uri;
        Object m7903z;
        String str9;
        boolean z11;
        Object m8497O4;
        String str10;
        String str11;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(interfaceC5042c, "onSend");
        c5155q.m8509a0(880150463);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        int i12 = i9 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            str6 = str3;
            i10 |= c5155q.m8520g(str6) ? 256 : 128;
            if ((i8 & 3072) == 0) {
                i10 |= c5155q.m8522h(z8) ? 2048 : 1024;
            }
            i11 = i9 & 16;
            if (i11 == 0) {
                i10 |= 24576;
            } else if ((i8 & 24576) == 0) {
                str7 = str4;
                i10 |= c5155q.m8520g(str7) ? 16384 : 8192;
                if ((196608 & i8) == 0) {
                    i10 |= c5155q.m8522h(z9) ? 131072 : 65536;
                }
                if ((1572864 & i8) == 0) {
                    str8 = str5;
                    i10 |= c5155q.m8520g(str8) ? 1048576 : 524288;
                } else {
                    str8 = str5;
                }
                if ((i8 & 12582912) == 0) {
                    i10 |= c5155q.m8524i(interfaceC5040a) ? 8388608 : 4194304;
                }
                if ((i8 & 100663296) == 0) {
                    i10 |= c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432;
                }
                int i13 = i10;
                if ((i10 & 38347923) == 38347922 || !c5155q.m8487E()) {
                    String str12 = i12 != 0 ? null : str6;
                    String str13 = i11 != 0 ? "Cancel" : str7;
                    Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                    c5155q.m8506Y(1849434622);
                    m8497O = c5155q.m8497O();
                    c5112u = C5145l.f20694a;
                    C5112U c5112u2 = C5112U.f20651r;
                    if (m8497O == c5112u) {
                        m8497O = AbstractC5157r.m8564S("", c5112u2);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
                    m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                    if (m507h == c5112u) {
                        m507h = AbstractC5157r.m8564S(null, c5112u2);
                        c5155q.m8525i0(m507h);
                    }
                    interfaceC5122Z = (InterfaceC5122Z) m507h;
                    m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
                    if (m507h2 == c5112u) {
                        m507h2 = Boolean.valueOf(new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType("image/*").resolveActivity(context.getPackageManager()) != null);
                        c5155q.m8525i0(m507h2);
                    }
                    boolean booleanValue = ((Boolean) m507h2).booleanValue();
                    c5155q.m8536q(false);
                    C7521b c7521b = new C7521b(0);
                    c5155q.m8506Y(5004770);
                    m8497O2 = c5155q.m8497O();
                    if (m8497O2 == c5112u) {
                        z10 = booleanValue;
                        m8497O2 = new C3010F(0, interfaceC5122Z);
                        c5155q.m8525i0(m8497O2);
                    } else {
                        z10 = booleanValue;
                    }
                    c5155q.m8536q(false);
                    C6922j m6382Y = AbstractC3488b.m6382Y(c7521b, (InterfaceC5042c) m8497O2, c5155q, 48);
                    Uri uri2 = (Uri) interfaceC5122Z.getValue();
                    c5155q.m8506Y(5004770);
                    m8520g = c5155q.m8520g(uri2);
                    m8497O3 = c5155q.m8497O();
                    if (!m8520g || m8497O3 == c5112u) {
                        uri = (Uri) interfaceC5122Z.getValue();
                        if (uri != null) {
                            try {
                                Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                                if (query != null) {
                                    try {
                                        int columnIndex = query.getColumnIndex("_display_name");
                                        m7903z = (columnIndex < 0 || !query.moveToFirst()) ? null : query.getString(columnIndex);
                                        query.close();
                                    } finally {
                                    }
                                } else {
                                    m7903z = null;
                                }
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            str9 = (String) (m7903z instanceof C0913l ? null : m7903z);
                        } else {
                            str9 = null;
                        }
                        c5155q.m8525i0(str9);
                        m8497O3 = str9;
                    }
                    String str14 = (String) m8497O3;
                    c5155q.m8536q(false);
                    String obj = AbstractC7049p.m12333E1((String) interfaceC5122Z2.getValue()).toString();
                    boolean z12 = z9 && !(z8 && AbstractC7049p.m12354c1(obj));
                    c5155q.m8506Y(-1633490746);
                    z11 = ((i13 & 458752) == 131072) | ((i13 & 29360128) == 8388608);
                    m8497O4 = c5155q.m8497O();
                    if (!z11 || m8497O4 == c5112u) {
                        m8497O4 = new C3011G(z9, interfaceC5040a, 0);
                        c5155q.m8525i0(m8497O4);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O4;
                    c5155q.m8536q(false);
                    String str15 = str13;
                    String str16 = str12;
                    AbstractC4283O0.m7419a(interfaceC5040a2, AbstractC6929b.m12224b(-1763586953, new C3015K(interfaceC5042c, obj, z12, interfaceC5122Z, z9), c5155q), null, AbstractC6929b.m12224b(457147189, new C3017M(z9, interfaceC5040a, str15, 0), c5155q), AbstractC6929b.m12224b(-1617085965, new C3018N(str, 0), c5155q), AbstractC6929b.m12224b(1640764754, new C3023T(str2, z9, z10, str16, str8, interfaceC5122Z2, z8, m6382Y, interfaceC5122Z, str14), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772592, 16276);
                    str10 = str16;
                    str11 = str15;
                } else {
                    c5155q.m8500S();
                    str10 = str6;
                    str11 = str7;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3012H(str, str2, str10, z8, str11, z9, str5, interfaceC5040a, interfaceC5042c, i8, i9);
                    return;
                }
                return;
            }
            str7 = str4;
            if ((196608 & i8) == 0) {
            }
            if ((1572864 & i8) == 0) {
            }
            if ((i8 & 12582912) == 0) {
            }
            if ((i8 & 100663296) == 0) {
            }
            int i132 = i10;
            if ((i10 & 38347923) == 38347922) {
            }
            if (i12 != 0) {
            }
            if (i11 != 0) {
            }
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1849434622);
            m8497O = c5155q.m8497O();
            c5112u = C5145l.f20694a;
            C5112U c5112u22 = C5112U.f20651r;
            if (m8497O == c5112u) {
            }
            InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m8497O;
            m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
            }
            interfaceC5122Z = (InterfaceC5122Z) m507h;
            m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u) {
            }
            boolean booleanValue2 = ((Boolean) m507h2).booleanValue();
            c5155q.m8536q(false);
            C7521b c7521b2 = new C7521b(0);
            c5155q.m8506Y(5004770);
            m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
            }
            c5155q.m8536q(false);
            C6922j m6382Y2 = AbstractC3488b.m6382Y(c7521b2, (InterfaceC5042c) m8497O2, c5155q, 48);
            Uri uri22 = (Uri) interfaceC5122Z.getValue();
            c5155q.m8506Y(5004770);
            m8520g = c5155q.m8520g(uri22);
            m8497O3 = c5155q.m8497O();
            if (!m8520g) {
            }
            uri = (Uri) interfaceC5122Z.getValue();
            if (uri != null) {
            }
            c5155q.m8525i0(str9);
            m8497O3 = str9;
            String str142 = (String) m8497O3;
            c5155q.m8536q(false);
            String obj2 = AbstractC7049p.m12333E1((String) interfaceC5122Z22.getValue()).toString();
            if (z9) {
            }
            c5155q.m8506Y(-1633490746);
            z11 = ((i132 & 458752) == 131072) | ((i132 & 29360128) == 8388608);
            m8497O4 = c5155q.m8497O();
            if (!z11) {
            }
            m8497O4 = new C3011G(z9, interfaceC5040a, 0);
            c5155q.m8525i0(m8497O4);
            InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) m8497O4;
            c5155q.m8536q(false);
            String str152 = str13;
            String str162 = str12;
            AbstractC4283O0.m7419a(interfaceC5040a22, AbstractC6929b.m12224b(-1763586953, new C3015K(interfaceC5042c, obj2, z12, interfaceC5122Z, z9), c5155q), null, AbstractC6929b.m12224b(457147189, new C3017M(z9, interfaceC5040a, str152, 0), c5155q), AbstractC6929b.m12224b(-1617085965, new C3018N(str, 0), c5155q), AbstractC6929b.m12224b(1640764754, new C3023T(str2, z9, z10, str162, str8, interfaceC5122Z22, z8, m6382Y2, interfaceC5122Z, str142), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772592, 16276);
            str10 = str162;
            str11 = str152;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        str6 = str3;
        if ((i8 & 3072) == 0) {
        }
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        str7 = str4;
        if ((196608 & i8) == 0) {
        }
        if ((1572864 & i8) == 0) {
        }
        if ((i8 & 12582912) == 0) {
        }
        if ((i8 & 100663296) == 0) {
        }
        int i1322 = i10;
        if ((i10 & 38347923) == 38347922) {
        }
        if (i12 != 0) {
        }
        if (i11 != 0) {
        }
        Context context22 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q.m8506Y(1849434622);
        m8497O = c5155q.m8497O();
        c5112u = C5145l.f20694a;
        C5112U c5112u222 = C5112U.f20651r;
        if (m8497O == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z222 = (InterfaceC5122Z) m8497O;
        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == c5112u) {
        }
        interfaceC5122Z = (InterfaceC5122Z) m507h;
        m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h2 == c5112u) {
        }
        boolean booleanValue22 = ((Boolean) m507h2).booleanValue();
        c5155q.m8536q(false);
        C7521b c7521b22 = new C7521b(0);
        c5155q.m8506Y(5004770);
        m8497O2 = c5155q.m8497O();
        if (m8497O2 == c5112u) {
        }
        c5155q.m8536q(false);
        C6922j m6382Y22 = AbstractC3488b.m6382Y(c7521b22, (InterfaceC5042c) m8497O2, c5155q, 48);
        Uri uri222 = (Uri) interfaceC5122Z.getValue();
        c5155q.m8506Y(5004770);
        m8520g = c5155q.m8520g(uri222);
        m8497O3 = c5155q.m8497O();
        if (!m8520g) {
        }
        uri = (Uri) interfaceC5122Z.getValue();
        if (uri != null) {
        }
        c5155q.m8525i0(str9);
        m8497O3 = str9;
        String str1422 = (String) m8497O3;
        c5155q.m8536q(false);
        String obj22 = AbstractC7049p.m12333E1((String) interfaceC5122Z222.getValue()).toString();
        if (z9) {
        }
        c5155q.m8506Y(-1633490746);
        z11 = ((i1322 & 458752) == 131072) | ((i1322 & 29360128) == 8388608);
        m8497O4 = c5155q.m8497O();
        if (!z11) {
        }
        m8497O4 = new C3011G(z9, interfaceC5040a, 0);
        c5155q.m8525i0(m8497O4);
        InterfaceC5040a interfaceC5040a222 = (InterfaceC5040a) m8497O4;
        c5155q.m8536q(false);
        String str1522 = str13;
        String str1622 = str12;
        AbstractC4283O0.m7419a(interfaceC5040a222, AbstractC6929b.m12224b(-1763586953, new C3015K(interfaceC5042c, obj22, z12, interfaceC5122Z, z9), c5155q), null, AbstractC6929b.m12224b(457147189, new C3017M(z9, interfaceC5040a, str1522, 0), c5155q), AbstractC6929b.m12224b(-1617085965, new C3018N(str, 0), c5155q), AbstractC6929b.m12224b(1640764754, new C3023T(str2, z9, z10, str1622, str8, interfaceC5122Z222, z8, m6382Y22, interfaceC5122Z, str1422), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772592, 16276);
        str10 = str1622;
        str11 = str1522;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: e */
    public static final long m9666e(int i8) {
        if (i8 > 0) {
            return i8;
        }
        throw new IllegalArgumentException("The span value should be higher than 0");
    }

    /* renamed from: f */
    public static final void m9667f(int i8, C5155q c5155q) {
        c5155q.m8509a0(1721770173);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m16048O = AbstractC10102f.m16048O(AbstractC6079e.m10221l(C7735n.f31624m, 1));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m16048O);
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
            m9668g(0, c5155q);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 4);
        }
    }

    /* renamed from: g */
    public static final void m9668g(int i8, C5155q c5155q) {
        C5155q c5155q2;
        c5155q.m8509a0(-178755823);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            InterfaceC7738q m10219j = AbstractC6079e.m10219j(C7735n.f31624m, 412, 892);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C3518i(3);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C3518i(4);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            AbstractC6102a.m10280a(interfaceC5042c, m10219j, (InterfaceC5042c) m507h, null, c5155q2, 3126, 20);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 5);
        }
    }

    /* renamed from: h */
    public static final void m9669h(String str, String str2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        InterfaceC7738q m13014c;
        InterfaceC7738q m13014c2;
        c5155q.m8509a0(-81728122);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m13013b = AbstractC7501g.m13013b(AbstractC10102f.m16048O(interfaceC7738q));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m13013b);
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
            String str3 = null;
            if (str != null && !AbstractC7049p.m12354c1(str)) {
                str3 = str;
            }
            C1001N c1001n = C1029i.f3679a;
            C5112U c5112u = C5145l.f20694a;
            if (str3 != null) {
                c5155q.m8506Y(-478717565);
                AbstractC7585p.m13184c(str3, null, AbstractC6079e.f24408c, null, c1001n, c5155q, 1573296, 4024);
                c5155q.m8536q(false);
            } else if (str2 == null || AbstractC7049p.m12354c1(str2)) {
                c5155q.m8506Y(-477780094);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-478440301);
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                c5155q.m8506Y(5004770);
                boolean z8 = (i9 & 112) == 32;
                Object m8497O = c5155q.m8497O();
                if (z8 || m8497O == c5112u) {
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = str2;
                    c10780g.m17338b(320, 480);
                    c10780g.f45889i = InterfaceC11312e.f48033a;
                    m8497O = c10780g.m17337a();
                    c5155q.m8525i0(m8497O);
                }
                C10781h c10781h = (C10781h) m8497O;
                c5155q.m8536q(false);
                FillElement fillElement = AbstractC6079e.f24408c;
                c5155q.m8506Y(1849434622);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == c5112u) {
                    m8497O2 = new C5963W(6);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC7585p.m13184c(c10781h, null, AbstractC6096a.m10266a(fillElement, (InterfaceC5042c) m8497O2), null, c1001n, c5155q, 1573296, 4024);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(fillElement, C10548x.m17061c(0.3f, C10548x.f44714b), AbstractC10513V.f44630a), c5155q, 6);
                c5155q.m8536q(false);
            }
            FillElement fillElement2 = AbstractC6079e.f24408c;
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = C5958T0.f23591n;
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            m13014c = AbstractC7501g.m13014c(fillElement2, new C6365P(4), (InterfaceC5042c) m8497O3);
            AbstractC0254s.m583a(m13014c, c5155q, 0);
            c5155q.m8506Y(1849434622);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = C5958T0.f23592o;
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            m13014c2 = AbstractC7501g.m13014c(fillElement2, new C6365P(4), (InterfaceC5042c) m8497O4);
            AbstractC0254s.m583a(m13014c2, c5155q, 0);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3862b(str, str2, interfaceC7738q, i8, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x03ea, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r6.m8497O(), java.lang.Integer.valueOf(r7)) == false) goto L115;
     */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9670i(C5971a c5971a, C5990j c5990j, EnumC6008s enumC6008s, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        C5155q c5155q2;
        InterfaceC5042c interfaceC5042c2;
        int i9;
        boolean z8;
        boolean z9;
        C1326d c1326d;
        boolean z10;
        C5971a c5971a2 = c5971a;
        c5155q.m8509a0(-2139862531);
        int i10 = i8 | (c5155q.m8524i(c5971a2) ? 4 : 2) | (c5155q.m8524i(c5990j) ? 32 : 16) | (c5155q.m8516e(enumC6008s.ordinal()) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            C0834f0 c0834f0 = C0834f0.f2988a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C0834f0.f2993f, c5155q);
            LinkedHashMap linkedHashMap = c5971a2.f23678e;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((EnumC6014v) entry.getKey()) != EnumC6014v.f23915q) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            boolean z11 = AbstractC1147p.m2325k1(linkedHashMap2.values()) == 0;
            int ordinal = enumC6008s.ordinal();
            C5112U c5112u = C5145l.f20694a;
            C7728g c7728g = C7723b.f31611y;
            C0269z0 c0269z0 = C0269z0.f889a;
            C7729h c7729h = C7723b.f31608v;
            C7735n c7735n = C7735n.f31624m;
            ArrayList arrayList = c5971a2.f23679f;
            List list = c5971a2.f23680g;
            if (ordinal != 0) {
                C7730i c7730i = C7723b.f31599m;
                if (ordinal == 1) {
                    c5155q2 = c5155q;
                    c5155q2.m8506Y(1556662343);
                    Map map = (Map) m8606z.getValue();
                    Map map2 = c5990j.f23768i;
                    c5155q2.m8506Y(-1633490746);
                    boolean m8520g = c5155q2.m8520g(map) | c5155q2.m8520g(map2);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        m8497O = m9648K((Map) m8606z.getValue(), c5990j.f23768i);
                        c5155q2.m8525i0(m8497O);
                    }
                    Map map3 = (Map) m8497O;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(881504025);
                    C1326d m7859A = AbstractC4759u.m7859A();
                    m7859A.add(AbstractC6929b.m12224b(-1303475819, new C5960U0(c5971a2, 0), c5155q2));
                    c5155q2.m8506Y(881506512);
                    if (!c5971a2.f23681h.isEmpty()) {
                        m7859A.add(AbstractC6929b.m12224b(334071856, new C5960U0(c5971a2, 1), c5155q2));
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(881511008);
                    if (!arrayList.isEmpty()) {
                        m7859A.add(AbstractC6929b.m12224b(2034670823, new C3883f0(z11, c5971a2, 1), c5155q2));
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(881523673);
                    if (!c5971a2.f23682i.isEmpty()) {
                        m7859A.add(AbstractC6929b.m12224b(1466698600, new C5960U0(c5971a2, 2), c5155q2));
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(881528241);
                    if (!c5971a2.m9854a().isEmpty()) {
                        m7859A.add(AbstractC6929b.m12224b(898726377, new C5960U0(c5971a2, 3), c5155q2));
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(881534670);
                    if (c5971a2.m9855b().isEmpty()) {
                        m7859A.add(AbstractC6002p.f23822a);
                    } else {
                        m7859A.add(AbstractC6929b.m12224b(330754154, new C5960U0(c5971a2, 4), c5155q2));
                    }
                    c5155q2.m8536q(false);
                    C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                    c5155q2.m8536q(false);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(22), c7728g, c5155q2, 6);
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
                    AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
                    C1386i c1386i2 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q2.f20739O) {
                        c1326d = m7898t;
                    } else {
                        c1326d = m7898t;
                    }
                    AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
                    C1386i c1386i4 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                    float f8 = 36;
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), c7729h, c5155q2, 6);
                    int i12 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    C7729h c7729h2 = c7729h;
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
                    AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                    InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, 1.25f, true);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                    int i13 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, mo536a);
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
                    AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n3);
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
                    AbstractC5988i.m9862f(map3, c5990j.f23767h == EnumC12436d.f52428o, c5155q2, 0);
                    c5155q2.m8536q(true);
                    InterfaceC7738q mo536a2 = c0269z0.mo536a(c7735n, 1.0f, true);
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                    int i14 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, mo536a2);
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i, c5155q2, m587e2);
                    AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n4);
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i3);
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c4);
                    c5971a2 = c5971a;
                    AbstractC5988i.m9870n(c5971a2, c5155q2, i10 & 14);
                    ?? r13 = 1;
                    c5155q2.m8536q(true);
                    c5155q2.m8536q(true);
                    c5155q2.m8506Y(1057157371);
                    ArrayList m2293E0 = AbstractC1147p.m2293E0(c1326d, 2);
                    int size = m2293E0.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj = m2293E0.get(i15);
                        i15 += r13;
                        List list2 = (List) obj;
                        C7729h c7729h3 = c7729h2;
                        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), c7729h3, c5155q2, 6);
                        int i16 = c5155q2.f20740P;
                        InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
                        InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, c7735n);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j2 = C1390k.f4891b;
                        c5155q2.m8513c0();
                        ArrayList arrayList2 = m2293E0;
                        if (c5155q2.f20739O) {
                            c5155q2.m8532m(c1388j2);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n5);
                        C1386i c1386i5 = C1390k.f4896g;
                        if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                            AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i5);
                        }
                        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c5);
                        c5155q2.m8506Y(-1442111002);
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) it.next();
                            InterfaceC7738q mo536a3 = c0269z0.mo536a(c7735n, 1.0f, true);
                            InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
                            int i17 = c5155q2.f20740P;
                            InterfaceC5142j0 m8533n6 = c5155q2.m8533n();
                            InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, mo536a3);
                            InterfaceC1392l.f4899d.getClass();
                            Iterator it2 = it;
                            C1388j c1388j3 = C1390k.f4891b;
                            c5155q2.m8513c0();
                            if (c5155q2.f20739O) {
                                c5155q2.m8532m(c1388j3);
                            } else {
                                c5155q2.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e3);
                            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n6);
                            C1386i c1386i6 = C1390k.f4896g;
                            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                                AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i6);
                            }
                            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c6);
                            interfaceC5044e.mo3i(c5155q2, 0);
                            c5155q2.m8536q(true);
                            it = it2;
                        }
                        r13 = 1;
                        c5155q2.m8536q(false);
                        c5155q2.m8506Y(-1442108388);
                        if (list2.size() == 1) {
                            AbstractC4759u.m7893n(c5155q2, c0269z0.mo536a(c7735n, 1.0f, true));
                        }
                        c5155q2.m8536q(false);
                        c5155q2.m8536q(true);
                        c7729h2 = c7729h3;
                        m2293E0 = arrayList2;
                    }
                    AbstractC5147m.m8422A(c5155q2, false, r13, false);
                } else {
                    if (ordinal != 2) {
                        throw AbstractC0165m.m411w(881457834, c5155q, false);
                    }
                    c5155q.m8506Y(1558898466);
                    if (list.isEmpty()) {
                        c5155q.m8506Y(1558925312);
                        z10 = false;
                        AbstractC4237E3.m7395b("Nothing on your list has changed yet.", null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131066);
                        c5155q2 = c5155q;
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2 = c5155q;
                        z10 = false;
                        c5155q2.m8506Y(1559044228);
                        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(6), c7728g, c5155q2, 6);
                        int i18 = c5155q2.f20740P;
                        InterfaceC5142j0 m8533n7 = c5155q2.m8533n();
                        InterfaceC7738q m13360c7 = AbstractC7739r.m13360c(c5155q2, c7735n);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j4 = C1390k.f4891b;
                        c5155q2.m8513c0();
                        if (c5155q2.f20739O) {
                            c5155q2.m8532m(c1388j4);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a2);
                        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n7);
                        C1386i c1386i7 = C1390k.f4896g;
                        if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i18))) {
                            AbstractC10303E.m16437A(i18, c5155q2, i18, c1386i7);
                        }
                        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c7);
                        c5155q2.m8506Y(-991618893);
                        ArrayList m2293E02 = AbstractC1147p.m2293E0(AbstractC1147p.m2326l1(list, 20), 2);
                        int size2 = m2293E02.size();
                        int i19 = 0;
                        while (i19 < size2) {
                            Object obj2 = m2293E02.get(i19);
                            int i20 = i19 + 1;
                            List list3 = (List) obj2;
                            C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(36), c7729h, c5155q2, 6);
                            int i21 = c5155q2.f20740P;
                            InterfaceC5142j0 m8533n8 = c5155q2.m8533n();
                            InterfaceC7738q m13360c8 = AbstractC7739r.m13360c(c5155q2, c7735n);
                            InterfaceC1392l.f4899d.getClass();
                            ArrayList arrayList3 = m2293E02;
                            C1388j c1388j5 = C1390k.f4891b;
                            c5155q2.m8513c0();
                            int i22 = size2;
                            if (c5155q2.f20739O) {
                                c5155q2.m8532m(c1388j5);
                            } else {
                                c5155q2.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b3);
                            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n8);
                            C1386i c1386i8 = C1390k.f4896g;
                            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i21))) {
                                AbstractC10303E.m16437A(i21, c5155q2, i21, c1386i8);
                            }
                            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c8);
                            c5155q2.m8506Y(-1447777932);
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                MediaListEntry mediaListEntry = (MediaListEntry) it3.next();
                                InterfaceC7738q mo536a4 = c0269z0.mo536a(c7735n, 1.0f, true);
                                InterfaceC0997J m587e4 = AbstractC0254s.m587e(c7730i, false);
                                int i23 = c5155q2.f20740P;
                                InterfaceC5142j0 m8533n9 = c5155q2.m8533n();
                                InterfaceC7738q m13360c9 = AbstractC7739r.m13360c(c5155q2, mo536a4);
                                InterfaceC1392l.f4899d.getClass();
                                Iterator it4 = it3;
                                C1388j c1388j6 = C1390k.f4891b;
                                c5155q2.m8513c0();
                                int i24 = i20;
                                if (c5155q2.f20739O) {
                                    c5155q2.m8532m(c1388j6);
                                } else {
                                    c5155q2.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e4);
                                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n9);
                                C1386i c1386i9 = C1390k.f4896g;
                                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i23))) {
                                    AbstractC10303E.m16437A(i23, c5155q2, i23, c1386i9);
                                }
                                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c9);
                                AbstractC5988i.m9863g(mediaListEntry, c5155q2, 0);
                                c5155q2.m8536q(true);
                                it3 = it4;
                                i20 = i24;
                            }
                            int i25 = i20;
                            z10 = false;
                            c5155q2.m8536q(false);
                            c5155q2.m8506Y(-1447774849);
                            if (list3.size() == 1) {
                                AbstractC4759u.m7893n(c5155q2, c0269z0.mo536a(c7735n, 1.0f, true));
                            }
                            c5155q2.m8536q(false);
                            c5155q2.m8536q(true);
                            m2293E02 = arrayList3;
                            size2 = i22;
                            i19 = i25;
                        }
                        AbstractC5147m.m8422A(c5155q2, z10, true, z10);
                    }
                    c5155q2.m8536q(z10);
                }
            } else {
                c5155q2 = c5155q;
                c5155q2.m8506Y(881456244);
                C0265x0 m589b4 = AbstractC0261v0.m589b(AbstractC0240l.m577h(36), c7729h, c5155q2, 6);
                int i26 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n10 = c5155q2.m8533n();
                InterfaceC7738q m13360c10 = AbstractC7739r.m13360c(c5155q2, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j7 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j7);
                } else {
                    c5155q2.m8531l0();
                }
                C1386i c1386i10 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i10, c5155q2, m589b4);
                C1386i c1386i11 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i11, c5155q2, m8533n10);
                C1386i c1386i12 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i26))) {
                    AbstractC10303E.m16437A(i26, c5155q2, i26, c1386i12);
                }
                C1386i c1386i13 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i13, c5155q2, m13360c10);
                InterfaceC7738q mo536a5 = c0269z0.mo536a(c7735n, 1.1f, true);
                C0181A m591a3 = AbstractC0266y.m591a(AbstractC0240l.m577h(24), c7728g, c5155q2, 6);
                int i27 = c5155q2.f20740P;
                boolean z12 = z11;
                InterfaceC5142j0 m8533n11 = c5155q2.m8533n();
                InterfaceC7738q m13360c11 = AbstractC7739r.m13360c(c5155q2, mo536a5);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j7);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i10, c5155q2, m591a3);
                AbstractC5157r.m8579d0(c1386i11, c5155q2, m8533n11);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i27))) {
                    AbstractC10303E.m16437A(i27, c5155q2, i27, c1386i12);
                }
                AbstractC5157r.m8579d0(c1386i13, c5155q2, m13360c11);
                LinkedHashMap linkedHashMap3 = c5971a2.f23678e;
                c5155q2.m8506Y(5004770);
                int i28 = i10 & 7168;
                boolean z13 = i28 == 2048;
                Object m8497O2 = c5155q2.m8497O();
                if (z13 || m8497O2 == c5112u) {
                    interfaceC5042c2 = interfaceC5042c;
                    m8497O2 = new C3974x1(interfaceC5042c2, 13);
                    c5155q2.m8525i0(m8497O2);
                } else {
                    interfaceC5042c2 = interfaceC5042c;
                }
                c5155q2.m8536q(false);
                AbstractC5988i.m9878v(linkedHashMap3, (InterfaceC5040a) m8497O2, c5155q2, 0);
                c5155q2.m8506Y(-1740585810);
                if (arrayList.isEmpty()) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    AbstractC5988i.m9871o("Top genres", z12 ? "Across the titles you plan to watch" : "Across the titles you have started", arrayList, c5155q2, 6);
                }
                c5155q2.m8536q(false);
                c5155q2.m8536q(true);
                InterfaceC7738q mo536a6 = c0269z0.mo536a(c7735n, 1.0f, true);
                C0181A m591a4 = AbstractC0266y.m591a(AbstractC0240l.m577h(i9), c7728g, c5155q2, i9);
                int i29 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n12 = c5155q2.m8533n();
                InterfaceC7738q m13360c12 = AbstractC7739r.m13360c(c5155q2, mo536a6);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j7);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i10, c5155q2, m591a4);
                AbstractC5157r.m8579d0(c1386i11, c5155q2, m8533n12);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i29))) {
                    AbstractC10303E.m16437A(i29, c5155q2, i29, c1386i12);
                }
                AbstractC5157r.m8579d0(c1386i13, c5155q2, m13360c12);
                c5155q2.m8506Y(5004770);
                boolean z14 = i28 == 2048;
                Object m8497O3 = c5155q2.m8497O();
                if (z14 || m8497O3 == c5112u) {
                    m8497O3 = new C3974x1(interfaceC5042c2, 14);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8536q(false);
                AbstractC5988i.m9872p("Recent activity", new C0911j("View all", (InterfaceC5040a) m8497O3), c5155q2, 6, 0);
                if (list.isEmpty()) {
                    c5155q2.m8506Y(-1048175825);
                    z8 = true;
                    AbstractC4237E3.m7395b("Nothing on your list has changed yet.", null, AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131066);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(false);
                    z9 = false;
                } else {
                    z8 = true;
                    c5155q2.m8506Y(-1048062303);
                    Iterator it5 = AbstractC1147p.m2326l1(list, 4).iterator();
                    while (it5.hasNext()) {
                        AbstractC5988i.m9863g((MediaListEntry) it5.next(), c5155q2, 0);
                    }
                    z9 = false;
                    c5155q2.m8536q(false);
                }
                AbstractC5147m.m8422A(c5155q2, z8, z8, z9);
            }
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4989k(c5971a2, c5990j, enumC6008s, interfaceC5042c, i8, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d2, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.m8497O(), java.lang.Integer.valueOf(r10)) == false) goto L36;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9671j(String str, List list, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C1386i c1386i;
        InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list, "options");
        AbstractC5444k.m9028h(interfaceC5042c, "onSelect");
        c5155q2.m8509a0(-504454942);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8524i(list) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q2.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h;
            c5155q2.m8536q(false);
            C1522f m3265a = AbstractC1523g.m3265a();
            long j8 = C10548x.f44717e;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                c1386i = c1386i3;
            } else {
                c1386i = c1386i3;
            }
            AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i4);
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), 40);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C6011t0(18, interfaceC5122Z3);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6093a.m10258c(m10216g, (InterfaceC5042c) m8497O2), m3265a, 0.0f, c5155q2, 0, 6), m3265a), C10548x.m17061c(((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? 0.16f : 0.08f, j8), AbstractC10513V.f44630a), 1, ((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? C10548x.f44720h : C10548x.m17061c(0.16f, j8), m3265a);
            C3220h m412x = AbstractC0165m.m412x(0, 5004770, c5155q2);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C5959U(22, interfaceC5122Z2);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            C1386i c1386i6 = c1386i;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6065a.m10179e(m16044K, false, str, m412x, (InterfaceC5040a) m8497O3, 1), 16, 0.0f, 12, 0.0f, 10);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
            long m6368I = AbstractC3488b.m6368I(14);
            C4871t c4871t = C4871t.f19474u;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j8, m6368I, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, (14 & i9) | 200064, 3120, 120784);
            AbstractC4239F0.m7398b(AbstractC3488b.m6364E(), null, AbstractC6079e.m10221l(c7735n, 18), ((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? j8 : C10548x.m17061c(0.7f, j8), c5155q, 432, 0);
            c5155q.m8536q(true);
            boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O4 = new C5959U(23, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(1001810455, new C3900i2(list, interfaceC5042c, interfaceC5122Z, 1), c5155q), c5155q, 48, 2044);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3865b2(str, list, interfaceC5042c, interfaceC7738q, i8, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0076  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9672k(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        Object m8497O;
        C5112U c5112u;
        Object m8497O2;
        int i12;
        InterfaceC7738q interfaceC7738q3;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1354360369);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8520g(c11428g) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 256 : 128;
        }
        int i13 = i9 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q2.m8520g(interfaceC7738q2) ? 2048 : 1024;
            i11 = i10;
            if ((i11 & 1171) == 1170 || !c5155q2.m8487E()) {
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q interfaceC7738q4 = i13 == 0 ? c7735n : interfaceC7738q2;
                c5155q2.m8506Y(1849434622);
                m8497O = c5155q2.m8497O();
                c5112u = C5145l.f20694a;
                if (m8497O == c5112u) {
                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                c5155q2.m8536q(false);
                C1522f m3265a = AbstractC1523g.m3265a();
                long j8 = C10548x.f44717e;
                InterfaceC7738q m10216g = AbstractC6079e.m10216g(interfaceC7738q4, 44);
                c5155q2.m8506Y(5004770);
                m8497O2 = c5155q2.m8497O();
                if (m8497O2 == c5112u) {
                    m8497O2 = new C6011t0(17, interfaceC5122Z);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10258c = AbstractC6093a.m10258c(m10216g, (InterfaceC5042c) m8497O2);
                InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6065a.m10179e(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6850c(m10258c, m3265a, 0.0f, c5155q2, 0, 6), m3265a), C10548x.m17061c(!((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 0.18f : 0.1f, j8), AbstractC10513V.f44630a), 1, !((Boolean) interfaceC5122Z.getValue()).booleanValue() ? C10548x.f44720h : C10548x.m17061c(0.18f, j8), m3265a), false, str, new C3220h(0), interfaceC5040a, 1), 18, 0.0f, 2);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10199j);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n, 19), j8, c5155q2, (i11 & 14) | 3504, 0);
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 8, 0.0f, 0.0f, 0.0f, 14), j8, AbstractC3488b.m6368I(14), C4871t.f19474u, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, (14 & (i11 >> 3)) | 200112, 3072, 122832);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                interfaceC7738q3 = interfaceC7738q5;
            } else {
                c5155q2.m8500S();
                interfaceC7738q3 = interfaceC7738q2;
            }
            m8541v = c5155q2.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C5842z(c11428g, str, interfaceC5040a, interfaceC7738q3, i8, i9);
                return;
            }
            return;
        }
        interfaceC7738q2 = interfaceC7738q;
        i11 = i10;
        if ((i11 & 1171) == 1170) {
        }
        C7735n c7735n2 = C7735n.f31624m;
        if (i13 == 0) {
        }
        c5155q2.m8506Y(1849434622);
        m8497O = c5155q2.m8497O();
        c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
        c5155q2.m8536q(false);
        C1522f m3265a2 = AbstractC1523g.m3265a();
        long j82 = C10548x.f44717e;
        InterfaceC7738q m10216g2 = AbstractC6079e.m10216g(interfaceC7738q4, 44);
        c5155q2.m8506Y(5004770);
        m8497O2 = c5155q2.m8497O();
        if (m8497O2 == c5112u) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m10258c2 = AbstractC6093a.m10258c(m10216g2, (InterfaceC5042c) m8497O2);
        InterfaceC7738q interfaceC7738q52 = interfaceC7738q4;
        InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(AbstractC6065a.m10179e(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6850c(m10258c2, m3265a2, 0.0f, c5155q2, 0, 6), m3265a2), C10548x.m17061c(!((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.18f : 0.1f, j82), AbstractC10513V.f44630a), 1, !((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? C10548x.f44720h : C10548x.m17061c(0.18f, j82), m3265a2), false, str, new C3220h(0), interfaceC5040a, 1), 18, 0.0f, 2);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
        i12 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10199j2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
        AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n2, 19), j82, c5155q2, (i11 & 14) | 3504, 0);
        AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n2, 8, 0.0f, 0.0f, 0.0f, 14), j82, AbstractC3488b.m6368I(14), C4871t.f19474u, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, (14 & (i11 >> 3)) | 200112, 3072, 122832);
        c5155q2 = c5155q;
        c5155q2.m8536q(true);
        interfaceC7738q3 = interfaceC7738q52;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: l */
    public static final void m9673l(C5971a c5971a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        boolean z8 = false;
        int i9 = 1;
        c5155q2.m8509a0(-1862915262);
        int i10 = 2;
        if (((i8 | (c5155q2.m8524i(c5971a) ? 4 : 2)) & 19) != 18 || !c5155q2.m8487E()) {
            C7735n c7735n = C7735n.f31624m;
            C1326d m7859A = AbstractC4759u.m7859A();
            Locale locale = Locale.US;
            m7859A.add(new C0911j(String.format(locale, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(c5971a.f23674a)}, 1)), "Anime"));
            m7859A.add(new C0911j(String.format(locale, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(c5971a.f23675b)}, 1)), "Episodes"));
            m7859A.add(new C0911j(AbstractC5988i.m9856A(c5971a.f23676c), "Watch time"));
            Double d8 = c5971a.f23677d;
            if (d8 != null) {
                m7859A.add(new C0911j(String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d8.doubleValue())}, 1)), "Mean score"));
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(interfaceC7738q, 58);
            int i11 = 48;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10216g);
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
            c5155q2.m8506Y(-15861643);
            ListIterator listIterator = m7898t.listIterator(0);
            int i13 = 0;
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    c5155q2.m8536q(z8);
                    c5155q2.m8536q(true);
                    break;
                }
                Object next = c1325c.next();
                int i14 = i13 + 1;
                if (i13 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                C0911j c0911j = (C0911j) next;
                String str = (String) c0911j.f3268m;
                String str2 = (String) c0911j.f3269n;
                c5155q2.m8506Y(-15860290);
                if (i13 > 0) {
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10225p(AbstractC6075a.m10199j(c7735n, 20, 0.0f, i10), i9), 34), C10548x.m17061c(0.18f, C10548x.f44717e), AbstractC10513V.f44630a), c5155q2, 6);
                }
                c5155q2.m8536q(z8);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, i11);
                int i15 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                long j8 = C10548x.f44717e;
                AbstractC4237E3.m7395b(str, null, j8, AbstractC3488b.m6368I(26), C4871t.f19476w, null, 0L, null, AbstractC3488b.m6368I(28), 0, false, 1, 0, null, null, c5155q, 200064, 3078, 121810);
                AbstractC4237E3.m7395b(str2, null, C10548x.m17061c(0.66f, j8), AbstractC3488b.m6368I(12), null, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, 3456, 3072, 122866);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                i13 = i14;
                c7735n = c7735n;
                z8 = false;
                i9 = 1;
                i10 = 2;
                i11 = 48;
            }
        } else {
            c5155q2.m8500S();
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c5971a, interfaceC7738q, i8, 11);
        }
    }

    /* renamed from: m */
    public static final void m9674m(String str, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-514752665);
        if (((i8 | 48) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(9), C7723b.f31609w, c5155q2, 54);
            int i9 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, 3), 18), AbstractC1523g.f5359a), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, AbstractC10513V.f44630a), c5155q2, 0);
            AbstractC4237E3.m7395b(str, null, C10548x.m17061c(0.78f, C10548x.f44717e), AbstractC3488b.m6368I(11), C4871t.f19475v, null, AbstractC3488b.m6367H(1.2d), null, 0L, 0, false, 0, 0, null, null, c5155q2, 12782982, 0, 130898);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3875d2(i8, 1, interfaceC7738q2, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x014d, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r52.m8497O(), java.lang.Integer.valueOf(r4)) == false) goto L62;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9675n(InterfaceC3532w interfaceC3532w, final String str, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final boolean z8, final InterfaceC5040a interfaceC5040a3, C10257p c10257p, C7735n c7735n, C5155q c5155q, final int i8) {
        C3679c c3679c;
        C1386i c1386i;
        C10257p c10257p2;
        int i9;
        C7735n c7735n2;
        boolean z9;
        C5155q c5155q2;
        boolean z10;
        C7735n c7735n3;
        C5155q c5155q3;
        C7735n c7735n4;
        final C7735n c7735n5;
        UserAvatar avatar;
        final InterfaceC3532w interfaceC3532w2 = interfaceC3532w;
        C10257p c10257p3 = c10257p;
        AbstractC5444k.m9028h(interfaceC5040a, "onProfile");
        AbstractC5444k.m9028h(interfaceC5040a2, "onSync");
        AbstractC5444k.m9028h(interfaceC5040a3, "onFocusClaimed");
        AbstractC5444k.m9028h(c10257p3, "chipsFocus");
        c5155q.m8509a0(-486734832);
        int i10 = i8 | (c5155q.m8520g(interfaceC3532w2) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024) | (c5155q.m8522h(z8) ? 16384 : 8192) | 12582912;
        if ((4793491 & i10) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n5 = c7735n;
            c5155q3 = c5155q;
        } else {
            C7735n c7735n6 = C7735n.f31624m;
            C3679c c3679c2 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            boolean z11 = interfaceC3532w2 instanceof C3531v;
            C3531v c3531v = z11 ? (C3531v) interfaceC3532w2 : null;
            C5990j c5990j = c3531v != null ? (C5990j) c3531v.f12820a : null;
            Viewer viewer = c5990j != null ? c5990j.f23760a : null;
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c5990j);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                m8497O = c5990j != null ? AbstractC5988i.m9879w(c5990j) : null;
                c5155q.m8525i0(m8497O);
            }
            C5971a c5971a = (C5971a) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p4 = (C10257p) m507h;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1746271574);
            boolean z12 = (57344 & i10) == 16384;
            Object m8497O2 = c5155q.m8497O();
            if (z12 || m8497O2 == c5112u) {
                m8497O2 = new C5962V0(z8, interfaceC5040a3, c10257p4, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n6, 1.0f);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q.f20739O) {
                c3679c = c3679c2;
            } else {
                c3679c = c3679c2;
            }
            AbstractC10303E.m16437A(i11, c5155q, i11, c1386i4);
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c);
            m9669h(viewer != null ? viewer.getBannerImage() : null, str, C6076b.f24403a.m10202b(), c5155q, i10 & 112);
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6079e.m10214e(c7735n6, 1.0f), c3679c.m6840b(), 8, c3679c.m6840b(), 16);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10200k);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c2);
            C7729h c7729h = C7723b.f31609w;
            C0222c c0222c2 = AbstractC0240l.f806a;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q, 48);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, c7735n6);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
            String large = (viewer == null || (avatar = viewer.getAvatar()) == null) ? null : avatar.getLarge();
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n6, 76);
            float f8 = 2;
            long j8 = C10548x.f44717e;
            long m17061c = C10548x.m17061c(0.85f, j8);
            C1522f c1522f = AbstractC1523g.f5359a;
            AbstractC5988i.m9859c(large, AbstractC10102f.m16044K(m10221l, f8, m17061c, c1522f), c1522f, c5155q, 0);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 18, 0.0f, 0.0f, 0.0f, 14);
            C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a2);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
            m9674m("My List", null, c5155q, 6);
            if (z11) {
                c5155q.m8506Y(1475725394);
                String name = viewer != null ? viewer.getName() : null;
                if (name == null) {
                    name = "";
                }
                float f9 = 4;
                c10257p2 = c10257p4;
                z9 = false;
                i9 = 5004770;
                AbstractC4237E3.m7395b(name, AbstractC6075a.m10201l(c7735n6, 0.0f, f9, 0.0f, 0.0f, 13), j8, AbstractC3488b.m6368I(28), C4871t.f19476w, null, 0L, null, AbstractC3488b.m6368I(30), 2, false, 1, 0, null, null, c5155q, 200112, 3126, 119760);
                c5155q2 = c5155q;
                Object obj = ((C3531v) interfaceC3532w).f12820a;
                m9676o(((C5990j) obj).f23767h, AbstractC1145n.m2276j0(new String[]{((C5990j) obj).f23767h.f52431m.concat(" connected"), AbstractC5927D0.m9804K(viewer != null ? viewer.getCreatedAt() : null)}), AbstractC6075a.m10201l(c7735n6, 0.0f, f9, 0.0f, 0.0f, 13), c5155q2, 384);
                c5155q2.m8536q(false);
                z10 = true;
                interfaceC3532w2 = interfaceC3532w;
                c7735n2 = c7735n6;
            } else {
                c10257p2 = c10257p4;
                i9 = 5004770;
                if (interfaceC3532w instanceof C3529t) {
                    c5155q.m8506Y(1476613916);
                    interfaceC3532w2 = interfaceC3532w;
                    z9 = false;
                    AbstractC4237E3.m7395b("Your lists could not be loaded", AbstractC6075a.m10201l(c7735n6, 0.0f, 4, 0.0f, 0.0f, 13), j8, AbstractC3488b.m6368I(22), C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200118, 0, 131024);
                    C3625f m7020e0 = AbstractC3780G1.m7020e0(((C3529t) interfaceC3532w2).f12818a, C10548x.m17061c(0.7f, j8), c5155q);
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n6, 0.0f, f8, 0.0f, 0.0f, 13);
                    c7735n2 = c7735n6;
                    AbstractC4237E3.m7396c(m7020e0, m10201l2, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, null, null, c5155q, 48, 3120, 251900);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(false);
                } else {
                    interfaceC3532w2 = interfaceC3532w;
                    c7735n2 = c7735n6;
                    z9 = false;
                    c5155q.m8506Y(1477373509);
                    AbstractC4237E3.m7395b("Syncing your profile…", AbstractC6075a.m10201l(c7735n2, 0.0f, 6, 0.0f, 0.0f, 13), C10548x.m17061c(0.78f, j8), AbstractC3488b.m6368I(18), null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3510, 0, 131056);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(false);
                }
                z10 = true;
            }
            c5155q2.m8536q(z10);
            c5155q2.m8506Y(-1346698240);
            if (c5971a != null) {
                c7735n3 = c7735n2;
                m9673l(c5971a, AbstractC6075a.m10201l(c7735n3, 24, 0.0f, 0.0f, 0.0f, 14), c5155q2, 48);
            } else {
                c7735n3 = c7735n2;
            }
            c5155q2.m8536q(z9);
            c5155q2.m8536q(true);
            InterfaceC7738q m10201l3 = AbstractC6075a.m10201l(c7735n3, 0.0f, 14, 0.0f, 0.0f, 13);
            C7735n c7735n7 = c7735n3;
            C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q2, 48);
            int i15 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, m10201l3);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b2);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n5);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c5);
            c5155q2.m8506Y(i9);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C3844W2(c10257p2, 6);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(c7735n7, (InterfaceC5042c) m8497O3));
            c5155q2.m8506Y(i9);
            Object m8497O4 = c5155q2.m8497O();
            if (m8497O4 == c5112u) {
                c10257p3 = c10257p;
                m8497O4 = new C3844W2(c10257p3, 7);
                c5155q2.m8525i0(m8497O4);
            } else {
                c10257p3 = c10257p;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10256a = AbstractC6093a.m10256a(m10182a, (InterfaceC5042c) m8497O4);
            C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31608v, c5155q2, 6);
            int i16 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n6 = c5155q2.m8533n();
            InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, m10256a);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b3);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n6);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c6);
            C11428g c11428g = AbstractC1957d.f7067b;
            if (c11428g == null) {
                C11427f c11427f = new C11427f("Filled.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i17 = AbstractC11418H.f48460a;
                long j9 = C10548x.f44714b;
                C10525d0 c10525d0 = new C10525d0(j9);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new C11436o(4.0f, 9.0f));
                arrayList.add(new C11442u(4.0f));
                arrayList.add(new C11411A(11.0f));
                arrayList.add(new C11442u(-4.0f));
                C11432k c11432k = C11432k.f48571c;
                arrayList.add(c11432k);
                C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
                C10525d0 c10525d02 = new C10525d0(j9);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new C11436o(16.0f, 13.0f));
                arrayList2.add(new C11442u(4.0f));
                arrayList2.add(new C11411A(7.0f));
                arrayList2.add(new C11442u(-4.0f));
                arrayList2.add(c11432k);
                C11427f.m18650a(c11427f, arrayList2, 0, c10525d02);
                C10525d0 c10525d03 = new C10525d0(j9);
                ArrayList arrayList3 = new ArrayList(32);
                arrayList3.add(new C11436o(10.0f, 4.0f));
                arrayList3.add(new C11442u(4.0f));
                arrayList3.add(new C11411A(16.0f));
                arrayList3.add(new C11442u(-4.0f));
                arrayList3.add(c11432k);
                C11427f.m18650a(c11427f, arrayList3, 0, c10525d03);
                c11428g = c11427f.m18651b();
                AbstractC1957d.f7067b = c11428g;
            }
            m9672k(c11428g, "Profile & stats", interfaceC5040a, AbstractC6093a.m10257b(c7735n7, c10257p2), c5155q2, 432, 0);
            m9672k(AbstractC5427e.m8940x(), interfaceC3532w2 instanceof C3529t ? "Try again" : "Sync", interfaceC5040a2, null, c5155q, (i10 >> 3) & 896, 8);
            c5155q3 = c5155q;
            c5155q3.m8536q(true);
            c5155q3.m8506Y(135497473);
            if (c5971a == null) {
                c7735n4 = c7735n7;
            } else {
                c7735n4 = c7735n7;
                m9678q(c5971a.f23678e, AbstractC6075a.m10201l(c7735n4, 28, 0.0f, 0.0f, 0.0f, 14), c5155q3, 48);
            }
            c5155q3.m8536q(false);
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
            c7735n5 = c7735n4;
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            final C10257p c10257p5 = c10257p3;
            m8541v.f20721d = new InterfaceC5044e(str, interfaceC5040a, interfaceC5040a2, z8, interfaceC5040a3, c10257p5, c7735n5, i8) { // from class: a5.R0

                /* renamed from: n */
                public final /* synthetic */ String f23569n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5040a f23570o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5040a f23571p;

                /* renamed from: q */
                public final /* synthetic */ boolean f23572q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f23573r;

                /* renamed from: s */
                public final /* synthetic */ C10257p f23574s;

                /* renamed from: t */
                public final /* synthetic */ C7735n f23575t;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1769857);
                    C10257p c10257p6 = this.f23574s;
                    C7735n c7735n8 = this.f23575t;
                    AbstractC5852a.m9675n(InterfaceC3532w.this, this.f23569n, this.f23570o, this.f23571p, this.f23572q, this.f23573r, c10257p6, c7735n8, (C5155q) obj2, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* renamed from: o */
    public static final void m9676o(EnumC12436d enumC12436d, ArrayList arrayList, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-1579600454);
        if (((i8 | (c5155q3.m8516e(enumC12436d == null ? -1 : enumC12436d.ordinal()) ? 4 : 2) | (c5155q3.m8524i(arrayList) ? 32 : 16)) & 147) == 146 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            c5155q2 = c5155q3;
        } else {
            C7735n c7735n = C7735n.f31624m;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(9), C7723b.f31609w, c5155q3, 54);
            int i9 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q3, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            c5155q3.m8506Y(1982369101);
            ?? r14 = 0;
            if (enumC12436d != null) {
                AbstractC10108l.m16106I(AbstractC4759u.m7873Q(enumC12436d == EnumC12436d.f52428o ? com.frogmode.skeleton.R.drawable.ic_brand_anilist : com.frogmode.skeleton.R.drawable.ic_brand_mal, 0, c5155q3), null, AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 16), AbstractC1523g.m3266b(4)), null, null, 0.0f, null, c5155q3, 48, 120);
            }
            c5155q3.m8536q(false);
            c5155q3.m8506Y(1982381402);
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            C5155q c5155q4 = c5155q3;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                int i12 = i11 + 1;
                int i13 = i10 + 1;
                if (i10 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                String str = (String) obj;
                c5155q4.m8506Y(1982382458);
                if (i10 > 0) {
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 3), AbstractC1523g.f5359a), C10548x.m17061c(0.38f, C10548x.f44717e), AbstractC10513V.f44630a), c5155q4, r14);
                }
                c5155q4.m8536q(r14);
                AbstractC4237E3.m7395b(str, null, C10548x.m17061c(0.78f, C10548x.f44717e), AbstractC3488b.m6368I(13), C4871t.f19473t, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, 200064, 3504, 116690);
                c5155q4 = c5155q;
                i11 = i12;
                i10 = i13;
                c7735n = c7735n;
                size = size;
                r14 = 0;
            }
            c5155q4.m8536q(false);
            c5155q4.m8536q(true);
            c5155q2 = c5155q4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(enumC12436d, arrayList, interfaceC7738q, i8, 16);
        }
    }

    /* renamed from: p */
    public static final void m9677p(InterfaceC3532w interfaceC3532w, List list, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, C5155q c5155q, int i8) {
        EnumC12436d m19628b;
        C10257p c10257p;
        C5155q c5155q2;
        C5155q c5155q3;
        AbstractC5444k.m9028h(list, "continueWatching");
        AbstractC5444k.m9028h(interfaceC5042c, "onResume");
        AbstractC5444k.m9028h(interfaceC5042c2, "onOpenDetails");
        AbstractC5444k.m9028h(interfaceC5040a, "onSync");
        AbstractC5444k.m9028h(interfaceC5040a2, "onLogout");
        AbstractC5444k.m9028h(interfaceC5040a3, "onClose");
        c5155q.m8509a0(-112538267);
        int i9 = i8 | (c5155q.m8520g(interfaceC3532w) ? 4 : 2) | (c5155q.m8524i(list) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5040a2) ? 131072 : 65536);
        if ((599187 & i9) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q3 = c5155q;
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            C5990j c5990j = c3531v != null ? (C5990j) c3531v.f12820a : null;
            Viewer viewer = c5990j != null ? c5990j.f23760a : null;
            if (c5990j != null) {
                m19628b = c5990j.f23767h;
            } else {
                EnumC12436d.f52427n.getClass();
                m19628b = C12387i.m19628b();
            }
            String str = m19628b != null ? m19628b.f52431m : "your account";
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c5990j);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                m8497O = c5990j != null ? AbstractC5988i.m9879w(c5990j) : null;
                c5155q.m8525i0(m8497O);
            }
            C5971a c5971a = (C5971a) m8497O;
            c5155q.m8536q(false);
            C1616k0 c1616k0 = (C1616k0) c5155q.m8530l(AbstractC1652w0.f5736p);
            String str2 = str;
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            EnumC12436d enumC12436d = m19628b;
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C4782g(26);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O3, c5155q, 3072, 6);
            c5155q.m8506Y(1849434622);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p2 = (C10257p) m8497O4;
            c5155q.m8536q(false);
            ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).getClass();
            AbstractC3489c.m6447a(false, interfaceC5040a3, c5155q, 48, 1);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == c5112u) {
                m8497O5 = new C5964W0(c10257p2, null);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O5, c5155q, c0900b);
            c5155q.m8506Y(-775058720);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                String m8443n = AbstractC5147m.m8443n("Log out of ", str2, "?");
                String str3 = "This device stops syncing with " + str2 + ", and the lists and progress it brought here leave with it. Your watchlist, custom lists and downloads made on this device stay. Sign in again any time to bring the rest back.";
                c5155q.m8506Y(-1633490746);
                c10257p = c10257p2;
                boolean z8 = (i9 & 458752) == 131072;
                Object m8497O6 = c5155q.m8497O();
                if (z8 || m8497O6 == c5112u) {
                    m8497O6 = new C4771G(interfaceC5040a2, interfaceC5122Z, 4);
                    c5155q.m8525i0(m8497O6);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O6;
                Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
                if (m507h == c5112u) {
                    m507h = new C5959U(24, interfaceC5122Z);
                    c5155q.m8525i0(m507h);
                }
                c5155q.m8536q(false);
                AbstractC4582z.m7604c("Log out", m8443n, str3, "Log out", interfaceC5040a4, (InterfaceC5040a) m507h, null, null, false, false, null, c5155q, 199686, 1984);
                c5155q2 = c5155q;
            } else {
                c10257p = c10257p2;
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m13013b = AbstractC7501g.m13013b(AbstractC6079e.f24408c);
            c5155q2.m8506Y(5004770);
            Object m8497O7 = c5155q2.m8497O();
            if (m8497O7 == c5112u) {
                m8497O7 = new C3513d(4, interfaceC5040a3);
                c5155q2.m8525i0(m8497O7);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m13013b, (InterfaceC5042c) m8497O7);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10269b);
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
            c5155q3 = c5155q;
            AbstractC4925I1.m8191k(AbstractC6929b.m12224b(-1235101258, new C5966X0(c3679c, interfaceC3532w, list, viewer, interfaceC5040a3, c5971a, enumC12436d, interfaceC5040a, c1616k0, interfaceC5122Z2, c10257p, interfaceC5042c, interfaceC5042c2, str2, interfaceC5122Z), c5155q3), c5155q3, 6);
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5956S0(interfaceC3532w, list, interfaceC5042c, interfaceC5042c2, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, i8);
        }
    }

    /* renamed from: q */
    public static final void m9678q(Map map, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(596877946);
        if (((i8 | (c5155q2.m8524i(map) ? 4 : 2)) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C7729h c7729h = C7723b.f31609w;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(16), c7729h, c5155q2, 54);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, interfaceC7738q);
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
            c5155q2.m8506Y(2071839931);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((Number) entry.getValue()).intValue() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                EnumC6014v enumC6014v = (EnumC6014v) entry2.getKey();
                int intValue = ((Number) entry2.getValue()).intValue();
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
                int i10 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 8), AbstractC1523g.f5359a), enumC6014v.f23920n, AbstractC10513V.f44630a), c5155q2, 0);
                String valueOf = String.valueOf(intValue);
                long j8 = C10548x.f44717e;
                AbstractC4237E3.m7395b(valueOf, AbstractC6075a.m10201l(c7735n, 6, 0.0f, 0.0f, 0.0f, 14), j8, AbstractC3488b.m6368I(13), C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200112, 0, 131024);
                AbstractC4237E3.m7395b(" ".concat(enumC6014v.f23919m), null, C10548x.m17061c(0.7f, j8), AbstractC3488b.m6368I(13), null, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, 3456, 3072, 122866);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                c7735n = c7735n;
                c7729h = c7729h;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(map, interfaceC7738q, i8, 10);
        }
    }

    /* renamed from: r */
    public static final int m9679r(LogRecord logRecord) {
        int intValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (intValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }

    /* renamed from: s */
    public static final float m9680s(float f8, C0399L c0399l) {
        return Float.isNaN(f8) ? ((Number) c0399l.mo15a()).floatValue() : f8;
    }

    /* renamed from: t */
    public static boolean m9681t(C4883f c4883f) {
        if (c4883f.f19511a == -1 || c4883f.f19512b == -1) {
            return false;
        }
        int i8 = c4883f.f19513c;
        return i8 == 2 || i8 == 4;
    }

    /* renamed from: u */
    public static final int m9682u(long j8, long j9) {
        boolean m9645H = m9645H(j8);
        return m9645H != m9645H(j9) ? m9645H ? -1 : 1 : (int) Math.signum(m9638A(j8) - m9638A(j9));
    }

    /* renamed from: v */
    public static final long m9683v(InputStream inputStream, OutputStream outputStream) {
        AbstractC5444k.m9028h(inputStream, "<this>");
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        long j8 = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j8 += read;
            read = inputStream.read(bArr);
        }
        return j8;
    }

    /* renamed from: x */
    public static AbstractC5693p m9685x(String str) {
        return C5700w.m9488z(str);
    }

    /* renamed from: y */
    public static final C11428g m9686y() {
        C11428g c11428g = f23064b;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(7.0f, 10.0f));
        arrayList.add(new C11443v(5.0f, 5.0f));
        arrayList.add(new C11443v(5.0f, -5.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23064b = m18651b;
        return m18651b;
    }

    /* renamed from: z */
    public static final C11428g m9687z() {
        C11428g c11428g = f23066d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.DeleteOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(6.0f, 19.0f);
        m504e.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        m504e.m8410n(8.0f);
        m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        m504e.m8411o(18.0f, 7.0f);
        AbstractC0165m.m380C(m504e, 6.0f, 7.0f, 12.0f);
        AbstractC0203L.m522w(m504e, 8.0f, 9.0f, 8.0f, 10.0f);
        m504e.m8411o(8.0f, 19.0f);
        m504e.m8411o(8.0f, 9.0f);
        m504e.m8405i();
        m504e.m8413q(15.5f, 4.0f);
        m504e.m8412p(-1.0f, -1.0f);
        m504e.m8410n(-5.0f);
        m504e.m8412p(-1.0f, 1.0f);
        m504e.m8411o(5.0f, 4.0f);
        m504e.m8421y(2.0f);
        m504e.m8410n(14.0f);
        m504e.m8411o(19.0f, 4.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f23066d = m18651b;
        return m18651b;
    }
}
