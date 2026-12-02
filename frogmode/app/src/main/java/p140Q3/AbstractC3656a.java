package p140Q3;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.webkit.WebView;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.datastore.preferences.protobuf.C6140g;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.versionedparcelable.ParcelImpl;
import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.ScheduleDayCount;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import java.util.zip.Inflater;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import org.chromium.net.UrlRequest;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p012B3.C0331a;
import p013B4.C0340b;
import p035E.C0647D;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.InterfaceC1121C;
import p055G2.C1199F;
import p059G6.C1329g;
import p059G6.C1330h;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p064H2.C1425e;
import p064H2.C1426f;
import p069I.AbstractC1523g;
import p070I0.C1591c;
import p071I1.C1670H;
import p072I2.C1726K;
import p085J7.AbstractC1965l;
import p085J7.C1963j;
import p091K4.C2096H4;
import p091K4.C2294V9;
import p100L4.C2792A;
import p100L4.EnumC2892f2;
import p100L4.EnumC2893g;
import p106M1.C2996a;
import p109M4.C3021Q;
import p109M4.C3036d;
import p109M4.C3055m0;
import p109M4.C3057n0;
import p109M4.C3060p;
import p109M4.C3072v;
import p114N1.AbstractC3166b;
import p117N4.C3171b;
import p117N4.C3172c;
import p117N4.C3173d;
import p117N4.C3174e;
import p117N4.EnumC3170a;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p136P7.AbstractC3580b;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p136P7.C3569E;
import p136P7.C3578N;
import p136P7.C3588j;
import p136P7.C3600v;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p144Q7.C3709e;
import p144Q7.C3710f;
import p144Q7.C3711g;
import p144Q7.C3712h;
import p150R4.C3870c2;
import p150R4.C3874d1;
import p150R4.C3920m2;
import p150R4.C3922n;
import p150R4.C3964v1;
import p150R4.C3968w0;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.C4088L;
import p159S4.C4201x1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4352e2;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p169T7.AbstractC4587d;
import p172U1.C4672X;
import p174U3.AbstractC4759u;
import p175U4.C4770F;
import p175U4.C4785j;
import p180V0.C4871t;
import p180V0.C4876y;
import p184V4.C4974f;
import p184V4.C4986j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.AbstractC5275J0;
import p193W4.AbstractC5392r;
import p193W4.C5253C;
import p193W4.C5269H0;
import p193W4.C5278K0;
import p193W4.C5284M0;
import p193W4.C5287N0;
import p193W4.C5293P0;
import p193W4.C5298R0;
import p193W4.C5301S0;
import p193W4.C5310V0;
import p193W4.C5318Y;
import p193W4.C5319Y0;
import p193W4.C5325a0;
import p193W4.C5340e;
import p193W4.C5354h1;
import p193W4.C5376n;
import p193W4.C5379n2;
import p193W4.C5417y;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5453t;
import p195W6.C5455v;
import p195W6.C5456w;
import p195W6.C5457x;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5671d;
import p219Z4.C5797A;
import p219Z4.C5798B;
import p219Z4.C5799C;
import p219Z4.C5816U;
import p219Z4.C5842z;
import p225a2.C5901y;
import p235b1.C6307i;
import p241b7.C6433e;
import p241b7.C6434f;
import p257d5.AbstractC6858D;
import p257d5.C6871i;
import p259d7.AbstractC6904o;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p316k1.AbstractC8970b;
import p325l1.AbstractC9563k;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10525d0;
import p359p0.C10548x;
import p375q7.C10725c;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11433l;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11441t;
import p408v0.C11443v;
import p408v0.C11446y;
import p411v3.C11478N;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: Q3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3656a {

    /* renamed from: a */
    public static C11428g f13260a;

    /* renamed from: b */
    public static C11428g f13261b;

    /* renamed from: c */
    public static C11428g f13262c;

    /* renamed from: d */
    public static C11428g f13263d;

    /* renamed from: e */
    public static C11428g f13264e;

    /* renamed from: f */
    public static C11428g f13265f;

    /* renamed from: g */
    public static C11428g f13266g;

    /* renamed from: h */
    public static C11428g f13267h;

    /* renamed from: i */
    public static C11428g f13268i;

    /* renamed from: j */
    public static C11428g f13269j;

    /* renamed from: k */
    public static C11428g f13270k;

    /* renamed from: A */
    public static C1591c m6776A(Locale locale) {
        if (C1591c.f5612f == null) {
            C1591c c1591c = new C1591c(1);
            c1591c.f5615d = BreakIterator.getWordInstance(locale);
            C1591c.f5612f = c1591c;
        }
        C1591c c1591c2 = C1591c.f5612f;
        AbstractC5444k.m9026f(c1591c2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
        return c1591c2;
    }

    /* renamed from: B */
    public static final C11428g m6777B() {
        C11428g c11428g = f13265f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.LocalFireDepartment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        long j8 = C10548x.f44714b;
        C10525d0 c10525d0 = new C10525d0(j8);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(12.0f, 12.9f));
        arrayList.add(new C11443v(-2.13f, 2.09f));
        arrayList.add(new C11433l(9.31f, 15.55f, 9.0f, 16.28f, 9.0f, 17.06f));
        arrayList.add(new C11433l(9.0f, 18.68f, 10.35f, 20.0f, 12.0f, 20.0f));
        arrayList.add(new C11446y(3.0f, -1.32f, 3.0f, -2.94f));
        arrayList.add(new C11441t(0.0f, -0.78f, -0.31f, -1.52f, -0.87f, -2.07f));
        arrayList.add(new C11435n(12.0f, 12.9f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C10525d0 c10525d02 = new C10525d0(j8);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(16.0f, 6.0f);
        c5144k0.m8412p(-0.44f, 0.55f);
        c5144k0.m8406j(14.38f, 8.02f, 12.0f, 7.19f, 12.0f, 5.3f);
        c5144k0.m8420x(2.0f);
        c5144k0.m8407k(0.0f, 0.0f, -8.0f, 4.0f, -8.0f, 11.0f);
        c5144k0.m8407k(0.0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f);
        c5144k0.m8406j(7.33f, 19.07f, 7.0f, 18.1f, 7.0f, 17.06f);
        c5144k0.m8407k(0.0f, -1.32f, 0.52f, -2.56f, 1.47f, -3.5f);
        c5144k0.m8411o(12.0f, 10.1f);
        c5144k0.m8412p(3.53f, 3.47f);
        c5144k0.m8407k(0.95f, 0.93f, 1.47f, 2.17f, 1.47f, 3.5f);
        c5144k0.m8407k(0.0f, 1.02f, -0.31f, 1.96f, -0.85f, 2.75f);
        c5144k0.m8407k(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f);
        c5144k0.m8406j(20.52f, 10.97f, 18.79f, 7.62f, 16.0f, 6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d02);
        C11428g m18651b = c11427f.m18651b();
        f13265f = m18651b;
        return m18651b;
    }

    /* renamed from: C */
    public static long m6778C() {
        return C0647D.f2290q;
    }

    /* renamed from: D */
    public static final C11428g m6779D() {
        C11428g c11428g = f13267h;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.SelectAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 5.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(5.0f, 3.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 13.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        AbstractC0165m.m380C(c5144k0, 3.0f, 11.0f, 2.0f);
        AbstractC0203L.m522w(c5144k0, 7.0f, 21.0f, 2.0f, -2.0f);
        AbstractC0165m.m380C(c5144k0, 7.0f, 19.0f, 2.0f);
        c5144k0.m8413q(3.0f, 9.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(5.0f, 7.0f);
        AbstractC0165m.m380C(c5144k0, 3.0f, 7.0f, 2.0f);
        AbstractC0203L.m522w(c5144k0, 13.0f, 3.0f, -2.0f, 2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(13.0f, 3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 3.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(5.0f, 21.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(3.0f, 19.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 17.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        AbstractC0165m.m380C(c5144k0, 3.0f, 15.0f, 2.0f);
        c5144k0.m8413q(9.0f, 3.0f);
        c5144k0.m8411o(7.0f, 3.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(9.0f, 3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(11.0f, 21.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 19.0f, 13.0f, 2.0f, -2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 21.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 9.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(21.0f, 7.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 17.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 15.0f, 21.0f, 2.0f, -2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(15.0f, 5.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(17.0f, 3.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.0f, 17.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8411o(17.0f, 7.0f);
        AbstractC0165m.m380C(c5144k0, 7.0f, 7.0f, 10.0f);
        AbstractC0203L.m522w(c5144k0, 9.0f, 9.0f, 6.0f, 6.0f);
        c5144k0.m8411o(9.0f, 15.0f);
        c5144k0.m8411o(9.0f, 9.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f13267h = m18651b;
        return m18651b;
    }

    /* renamed from: E */
    public static final C11428g m6780E() {
        C11428g c11428g = f13270k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 17.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(6.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(3.0f, 17.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 5.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8411o(13.0f, 5.0f);
        c5144k0.m8411o(3.0f, 5.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 21.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.0f, 9.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8411o(3.0f, 11.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(9.0f, 9.0f);
        c5144k0.m8411o(7.0f, 9.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(21.0f, 13.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(11.0f, 11.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(15.0f, 9.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(17.0f, 7.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8411o(21.0f, 5.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8411o(17.0f, 3.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f13270k = m18651b;
        return m18651b;
    }

    /* renamed from: F */
    public static InterfaceC3659d m6781F(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(AbstractC3656a.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).f25385m;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* renamed from: G */
    public static final C3578N m6782G(AbstractC3594p abstractC3594p, C3565A c3565a) {
        Throwable th;
        Throwable th2;
        int m6579q;
        C3600v mo6619g = abstractC3594p.mo6619g(c3565a);
        try {
            long m6686b = mo6619g.m6686b() - 22;
            if (m6686b < 0) {
                throw new IOException("not a zip: size=" + mo6619g.m6686b());
            }
            long max = Math.max(m6686b - 65536, 0L);
            do {
                C3569E m6625c = AbstractC3580b.m6625c(mo6619g.m6687c(m6686b));
                try {
                    if (m6625c.m6579q() == 101010256) {
                        int m6584z = m6625c.m6584z() & 65535;
                        int m6584z2 = m6625c.m6584z() & 65535;
                        long m6584z3 = m6625c.m6584z() & 65535;
                        if (m6584z3 != (m6625c.m6584z() & 65535) || m6584z != 0 || m6584z2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        m6625c.m6565F(4L);
                        int m6584z4 = m6625c.m6584z() & 65535;
                        C1199F c1199f = new C1199F(m6584z4, m6584z3, 4294967295L & m6625c.m6579q());
                        m6625c.m6561A(m6584z4);
                        m6625c.close();
                        long j8 = m6686b - 20;
                        Throwable th3 = null;
                        if (j8 > 0) {
                            m6625c = AbstractC3580b.m6625c(mo6619g.m6687c(j8));
                            try {
                                if (m6625c.m6579q() == 117853008) {
                                    int m6579q2 = m6625c.m6579q();
                                    long m6581t = m6625c.m6581t();
                                    if (m6625c.m6579q() != 1 || m6579q2 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    m6625c = AbstractC3580b.m6625c(mo6619g.m6687c(m6581t));
                                    try {
                                        m6579q = m6625c.m6579q();
                                    } catch (Throwable th4) {
                                        try {
                                        } catch (Throwable th5) {
                                            AbstractC7972S3.m13597l(th4, th5);
                                        }
                                        th2 = th4;
                                    }
                                    if (m6579q != 101075792) {
                                        throw new IOException("bad zip: expected " + m6819z(101075792) + " but was " + m6819z(m6579q));
                                    }
                                    m6625c.m6565F(12L);
                                    int m6579q3 = m6625c.m6579q();
                                    int m6579q4 = m6625c.m6579q();
                                    long m6581t2 = m6625c.m6581t();
                                    if (m6581t2 != m6625c.m6581t() || m6579q3 != 0 || m6579q4 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    m6625c.m6565F(8L);
                                    try {
                                        th2 = null;
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                    }
                                    c1199f = new C1199F(m6584z4, m6581t2, m6625c.m6581t());
                                    if (th2 != null) {
                                        throw th2;
                                    }
                                }
                                try {
                                    th = null;
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                } catch (Throwable th9) {
                                    AbstractC7972S3.m13597l(th8, th9);
                                }
                                th = th8;
                            }
                            if (th != null) {
                                throw th;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        m6625c = AbstractC3580b.m6625c(mo6619g.m6687c(c1199f.f4108b));
                        try {
                            long j9 = c1199f.f4107a;
                            for (long j10 = 0; j10 < j9; j10++) {
                                C3710f m6786K = m6786K(m6625c);
                                if (m6786K.f13452h >= c1199f.f4108b) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                C3565A c3565a2 = C3709e.f13441e;
                                if (C2792A.m5101c(m6786K.f13445a)) {
                                    arrayList.add(m6786K);
                                }
                            }
                            try {
                            } catch (Throwable th10) {
                                th3 = th10;
                            }
                        } catch (Throwable th11) {
                            try {
                            } catch (Throwable th12) {
                                AbstractC7972S3.m13597l(th11, th12);
                            }
                            th3 = th11;
                        }
                        if (th3 != null) {
                            throw th3;
                        }
                        C3578N c3578n = new C3578N(c3565a, abstractC3594p, m6811r(arrayList));
                        try {
                            mo6619g.close();
                        } catch (Throwable unused) {
                        }
                        return c3578n;
                    }
                    m6625c.close();
                    m6686b--;
                } finally {
                    m6625c.close();
                }
            } while (m6686b >= max);
            throw new IOException("not a zip: end of central directory signature not found");
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x003c, code lost:
    
        if (r3 != 1918990112) goto L4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v14, types: [H2.e] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m6783H(C5642y c5642y) {
        ArrayList arrayList;
        int i8;
        ArrayList arrayList2;
        C5642y c5642y2 = c5642y;
        ArrayList arrayList3 = null;
        if (c5642y2.m9396B() == 0) {
            c5642y2.m9409O(7);
            int m9420n = c5642y2.m9420n();
            if (m9420n == 1684433976) {
                C5642y c5642y3 = new C5642y();
                Inflater inflater = new Inflater(true);
                try {
                    if (!AbstractC5617G.m9269N(c5642y2, c5642y3, inflater)) {
                        return null;
                    }
                    inflater.end();
                    c5642y2 = c5642y3;
                } finally {
                    inflater.end();
                }
            }
            ArrayList arrayList4 = new ArrayList();
            int i9 = c5642y2.f22536b;
            int i10 = c5642y2.f22537c;
            while (i9 < i10) {
                int m9420n2 = c5642y2.m9420n() + i9;
                if (m9420n2 > i9 && m9420n2 <= i10) {
                    if (c5642y2.m9420n() == 1835365224) {
                        int m9420n3 = c5642y2.m9420n();
                        if (m9420n3 <= 10000) {
                            float[] fArr = new float[m9420n3];
                            for (int i11 = 0; i11 < m9420n3; i11++) {
                                fArr[i11] = Float.intBitsToFloat(c5642y2.m9420n());
                            }
                            int m9420n4 = c5642y2.m9420n();
                            if (m9420n4 <= 32000) {
                                double log = Math.log(2.0d);
                                ArrayList arrayList5 = arrayList3;
                                int ceil = (int) Math.ceil(Math.log(m9420n3 * 2.0d) / log);
                                byte[] bArr = c5642y2.f22535a;
                                C1726K c1726k = new C1726K(bArr.length, bArr);
                                c1726k.m3784q(c5642y2.f22536b * 8);
                                float[] fArr2 = new float[m9420n4 * 5];
                                int i12 = 5;
                                int[] iArr = new int[5];
                                arrayList = arrayList5;
                                int i13 = 0;
                                int i14 = 0;
                                while (true) {
                                    if (i13 < m9420n4) {
                                        int i15 = 0;
                                        while (i15 < i12) {
                                            int i16 = iArr[i15];
                                            int m3776i = c1726k.m3776i(ceil);
                                            int i17 = ((m3776i >> 1) ^ (-(m3776i & 1))) + i16;
                                            if (i17 >= m9420n3 || i17 < 0) {
                                                break;
                                            }
                                            fArr2[i14] = fArr[i17];
                                            iArr[i15] = i17;
                                            i15++;
                                            i14++;
                                            i12 = 5;
                                        }
                                        i13++;
                                        i12 = 5;
                                    } else {
                                        c1726k.m3784q((c1726k.m3774g() + 7) & (-8));
                                        int i18 = 32;
                                        int m3776i2 = c1726k.m3776i(32);
                                        C1426f[] c1426fArr = new C1426f[m3776i2];
                                        int i19 = 0;
                                        while (i19 < m3776i2) {
                                            int m3776i3 = c1726k.m3776i(8);
                                            int m3776i4 = c1726k.m3776i(8);
                                            int m3776i5 = c1726k.m3776i(i18);
                                            if (m3776i5 <= 128000) {
                                                int i20 = m3776i2;
                                                float[] fArr3 = fArr2;
                                                int ceil2 = (int) Math.ceil(Math.log(m9420n4 * 2.0d) / log);
                                                float[] fArr4 = new float[m3776i5 * 3];
                                                float[] fArr5 = new float[m3776i5 * 2];
                                                i8 = i10;
                                                int i21 = 0;
                                                int i22 = 0;
                                                while (i21 < m3776i5) {
                                                    int m3776i6 = c1726k.m3776i(ceil2);
                                                    C1726K c1726k2 = c1726k;
                                                    int i23 = ((m3776i6 >> 1) ^ (-(m3776i6 & 1))) + i22;
                                                    if (i23 >= 0 && i23 < m9420n4) {
                                                        int i24 = i21 * 3;
                                                        int i25 = i23 * 5;
                                                        fArr4[i24] = fArr3[i25];
                                                        fArr4[i24 + 1] = fArr3[i25 + 1];
                                                        fArr4[i24 + 2] = fArr3[i25 + 2];
                                                        int i26 = i21 * 2;
                                                        fArr5[i26] = fArr3[i25 + 3];
                                                        fArr5[i26 + 1] = fArr3[i25 + 4];
                                                        i21++;
                                                        i22 = i23;
                                                        c1726k = c1726k2;
                                                    }
                                                }
                                                c1426fArr[i19] = new C1426f(m3776i3, m3776i4, fArr4, fArr5);
                                                i19++;
                                                m3776i2 = i20;
                                                fArr2 = fArr3;
                                                i10 = i8;
                                                c1726k = c1726k;
                                                i18 = 32;
                                            }
                                        }
                                        i8 = i10;
                                        arrayList2 = new C1425e(c1426fArr);
                                    }
                                }
                                i8 = i10;
                                arrayList2 = arrayList;
                                if (arrayList2 != null) {
                                    return arrayList;
                                }
                                arrayList4.add(arrayList2);
                            }
                        }
                        ArrayList arrayList6 = arrayList3;
                        arrayList = arrayList6;
                        i8 = i10;
                        arrayList2 = arrayList6;
                        if (arrayList2 != null) {
                        }
                    } else {
                        arrayList = arrayList3;
                        i8 = i10;
                    }
                    c5642y2.m9408N(m9420n2);
                    i9 = m9420n2;
                    arrayList3 = arrayList;
                    i10 = i8;
                }
            }
            return arrayList4;
        }
        return arrayList3;
    }

    /* renamed from: I */
    public static void m6784I(Bundle bundle, InterfaceC3659d interfaceC3659d) {
        if (interfaceC3659d == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("a", new ParcelImpl(interfaceC3659d));
        bundle.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle2);
    }

    /* renamed from: J */
    public static void m6785J(EnumC3170a enumC3170a, Object[] objArr, String str, Throwable th, Map map, int i8) {
        if ((i8 & 2) != 0) {
            str = null;
        }
        if ((i8 & 4) != 0) {
            th = null;
        }
        if ((i8 & 8) != 0) {
            map = C1119A.f3913m;
        }
        AbstractC5444k.m9028h(enumC3170a, "<this>");
        throw new C3171b(m6789N(enumC3170a, Arrays.copyOf(objArr, objArr.length), str, th, map), th);
    }

    /* renamed from: K */
    public static final C3710f m6786K(C3569E c3569e) {
        int m6579q = c3569e.m6579q();
        if (m6579q != 33639248) {
            throw new IOException("bad zip: expected " + m6819z(33639248) + " but was " + m6819z(m6579q));
        }
        c3569e.m6565F(4L);
        short m6584z = c3569e.m6584z();
        int i8 = m6584z & 65535;
        if ((m6584z & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m6819z(i8));
        }
        int m6584z2 = c3569e.m6584z() & 65535;
        int m6584z3 = c3569e.m6584z() & 65535;
        int m6584z4 = c3569e.m6584z() & 65535;
        long m6579q2 = c3569e.m6579q() & 4294967295L;
        C5456w c5456w = new C5456w();
        c5456w.f22112m = c3569e.m6579q() & 4294967295L;
        C5456w c5456w2 = new C5456w();
        c5456w2.f22112m = c3569e.m6579q() & 4294967295L;
        int m6584z5 = c3569e.m6584z() & 65535;
        int m6584z6 = c3569e.m6584z() & 65535;
        int m6584z7 = 65535 & c3569e.m6584z();
        c3569e.m6565F(8L);
        C5456w c5456w3 = new C5456w();
        c5456w3.f22112m = c3569e.m6579q() & 4294967295L;
        String m6561A = c3569e.m6561A(m6584z5);
        if (AbstractC7049p.m12341P0(m6561A, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j8 = c5456w2.f22112m == 4294967295L ? 8 : 0L;
        long j9 = c5456w.f22112m == 4294967295L ? j8 + 8 : j8;
        if (c5456w3.f22112m == 4294967295L) {
            j9 += 8;
        }
        long j10 = j9;
        C5457x c5457x = new C5457x();
        C5457x c5457x2 = new C5457x();
        C5457x c5457x3 = new C5457x();
        C5453t c5453t = new C5453t();
        m6787L(c3569e, m6584z6, new C3712h(c5453t, j10, c5456w2, c3569e, c5456w, c5456w3, c5457x, c5457x2, c5457x3));
        if (j10 > 0 && !c5453t.f22109m) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String m6561A2 = c3569e.m6561A(m6584z7);
        String str = C3565A.f12929n;
        return new C3710f(C2792A.m5111q("/").m6552d(m6561A), AbstractC7056w.m12383A0(m6561A, "/", false), m6561A2, m6579q2, c5456w.f22112m, c5456w2.f22112m, m6584z2, c5456w3.f22112m, m6584z4, m6584z3, (Long) c5457x.f22113m, (Long) c5457x2.f22113m, (Long) c5457x3.f22113m, 57344);
    }

    /* renamed from: L */
    public static final void m6787L(C3569E c3569e, int i8, InterfaceC5044e interfaceC5044e) {
        long j8 = i8;
        while (j8 != 0) {
            if (j8 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int m6584z = c3569e.m6584z() & 65535;
            long m6584z2 = c3569e.m6584z() & 65535;
            long j9 = j8 - 4;
            if (j9 < m6584z2) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            c3569e.m6564E(m6584z2);
            C3588j c3588j = c3569e.f12942n;
            long j10 = c3588j.f12991n;
            interfaceC5044e.mo3i(Integer.valueOf(m6584z), Long.valueOf(m6584z2));
            long j11 = (c3588j.f12991n + m6584z2) - j10;
            if (j11 < 0) {
                throw new IOException(AbstractC10303E.m16467u(m6584z, "unsupported zip: too many bytes processed for "));
            }
            if (j11 > 0) {
                c3588j.m6650S(j11);
            }
            j8 = j9 - m6584z2;
        }
    }

    /* renamed from: M */
    public static final C3710f m6788M(C3569E c3569e, C3710f c3710f) {
        int m6579q = c3569e.m6579q();
        if (m6579q != 67324752) {
            throw new IOException("bad zip: expected " + m6819z(67324752) + " but was " + m6819z(m6579q));
        }
        c3569e.m6565F(2L);
        short m6584z = c3569e.m6584z();
        int i8 = m6584z & 65535;
        if ((m6584z & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m6819z(i8));
        }
        c3569e.m6565F(18L);
        int m6584z2 = c3569e.m6584z() & 65535;
        c3569e.m6565F(c3569e.m6584z() & 65535);
        if (c3710f == null) {
            c3569e.m6565F(m6584z2);
            return null;
        }
        C5457x c5457x = new C5457x();
        C5457x c5457x2 = new C5457x();
        C5457x c5457x3 = new C5457x();
        m6787L(c3569e, m6584z2, new C3711g(c3569e, c5457x, c5457x2, c5457x3));
        return new C3710f(c3710f.f13445a, c3710f.f13446b, c3710f.f13447c, c3710f.f13448d, c3710f.f13449e, c3710f.f13450f, c3710f.f13451g, c3710f.f13452h, c3710f.f13453i, c3710f.f13454j, c3710f.f13455k, c3710f.f13456l, c3710f.f13457m, (Integer) c5457x.f22113m, (Integer) c5457x2.f22113m, (Integer) c5457x3.f22113m);
    }

    /* renamed from: N */
    public static final C3172c m6789N(EnumC3170a enumC3170a, Object[] objArr, String str, Throwable th, Map map) {
        AbstractC5444k.m9028h(enumC3170a, "<this>");
        AbstractC5444k.m9028h(objArr, "args");
        AbstractC5444k.m9028h(map, "attributes");
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC5444k.m9028h(copyOf, "args");
        int length = copyOf.length;
        String str2 = enumC3170a.f11446o;
        if (length != 0) {
            Object[] copyOf2 = Arrays.copyOf(copyOf, copyOf.length);
            str2 = String.format(str2, Arrays.copyOf(copyOf2, copyOf2.length));
        }
        if (str == null) {
            str = th != null ? AbstractC6904o.m12208u0(AbstractC6904o.m12198A0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(AbstractC4002a.m7164f(th), new C3173d(3)), new C0340b(22)), 3), " ← ", null, 62) : null;
        }
        C3172c c3172c = new C3172c(enumC3170a, str2, str, th != null ? AbstractC4002a.m7150A(th) : null);
        m6790O(c3172c, th, map);
        return c3172c;
    }

    /* renamed from: O */
    public static final void m6790O(C3172c c3172c, Throwable th, Map map) {
        String str;
        String str2;
        String m7749b;
        AbstractC5444k.m9028h(map, "attributes");
        if (th != null) {
            Iterator it = AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C3173d(1)), 8).iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof CancellationException) {
                    return;
                }
            }
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        EnumC3170a enumC3170a = c3172c.f11449a;
        String str3 = enumC3170a.f11444m.f11481m;
        String m5550a = enumC3170a.m5550a();
        String str4 = c3172c.f11450b;
        C1329g c1329g = new C1329g();
        c1329g.put("code", c3172c.m5552a());
        c1329g.put("domain", c3172c.f11449a.f11444m.f11481m);
        String str5 = c3172c.f11452d;
        if (str5 != null) {
            c1329g.put("platformCode", str5);
        }
        C3060p c3060p = null;
        if (th != null) {
            C5901y c5901y = (C5901y) AbstractC6904o.m12206s0(AbstractC6904o.m12205r0(AbstractC4002a.m7164f(th), C3174e.f11455o));
            if (c5901y == null) {
                Iterator it2 = AbstractC4002a.m7164f(th).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str2 = null;
                        break;
                    }
                    Throwable th2 = (Throwable) it2.next();
                    if (th2 instanceof MediaCodec.CodecException) {
                        m7749b = ((MediaCodec.CodecException) th2).getDiagnosticInfo();
                    } else if (th2 instanceof C11478N) {
                        C11478N c11478n = (C11478N) th2;
                        c11478n.getClass();
                        Object obj = C11478N.f48752n.f35973t.get(Integer.valueOf(c11478n.f48753m));
                        if (obj == null) {
                            obj = "invalid error code";
                        }
                        m7749b = (String) obj;
                    } else {
                        m7749b = th2 instanceof C4672X ? ((C4672X) th2).m7749b() : null;
                    }
                    if (m7749b != null) {
                        str2 = m7749b;
                        break;
                    }
                }
            } else {
                str2 = "HTTP " + c5901y.f23223q;
            }
            if (str2 != null) {
                c1329g.put("platformError", str2);
            }
        }
        String str6 = c3172c.f11451c;
        if (str6 != null) {
            c1329g.put("detail", str6);
        }
        c1329g.putAll(map);
        C1329g m2804c = c1329g.m2804c();
        AbstractC5444k.m9028h(m5550a, "name");
        if (th != null) {
            String name = th.getClass().getName();
            String message = th.getMessage();
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            AbstractC5444k.m9027g(stringWriter2, "toString(...)");
            c3060p = new C3060p(name, message, stringWriter2);
        }
        C3060p c3060p2 = c3060p;
        C3072v c3072v = C3057n0.f11013f;
        if (c3072v != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(m2804c.f4590u));
            Iterator it3 = ((C1330h) m2804c.entrySet()).iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null || (str = value.toString()) == null) {
                    str = "null";
                }
                linkedHashMap.put(key, str);
            }
            c3072v.m5429a(C3057n0.m5408m("ERROR", str3, m5550a, str4, linkedHashMap, c3060p2));
        }
    }

    /* renamed from: P */
    public static /* synthetic */ C3172c m6791P(EnumC3170a enumC3170a, Object[] objArr, String str, Throwable th, Map map, int i8) {
        if ((i8 & 2) != 0) {
            str = null;
        }
        if ((i8 & 4) != 0) {
            th = null;
        }
        if ((i8 & 8) != 0) {
            map = C1119A.f3913m;
        }
        return m6789N(enumC3170a, objArr, str, th, map);
    }

    /* renamed from: Q */
    public static final String m6792Q(C5318Y c5318y) {
        String str = c5318y.f21514d;
        boolean m9023c = AbstractC5444k.m9023c(str, "MangaDex");
        String str2 = c5318y.f21518h;
        if (m9023c) {
            return AbstractC5147m.m8442m(str2, " Times follow your local time zone. A scheduled upload may change or be removed.");
        }
        if (AbstractC5444k.m9023c(str, "MangaUpdates")) {
            return AbstractC5147m.m8442m(str2, " Dates are reported by the community and can differ from official publisher dates.");
        }
        return "Publisher date: " + c5318y.f21515e + " (Pacific Time). " + (c5318y.f21517g ? AbstractC5147m.m8443n("Expected date from a rounded publisher countdown: ", AbstractC7049p.m12336H1(str2, '.', '!'), ". The exact time is not announced.") : "The publisher lists this chapter on this date; the exact time is not provided.") + " Scan-source release dates can differ.";
    }

    /* renamed from: R */
    public static final C3172c m6793R(Throwable th, EnumC3170a enumC3170a, Object[] objArr, Map map) {
        EnumC3170a enumC3170a2;
        EnumC3170a enumC3170a3;
        AbstractC5444k.m9028h(enumC3170a, "fallback");
        C3172c m4112f = AbstractC1965l.m4112f(th);
        if (m4112f != null) {
            return m4112f;
        }
        if (AbstractC4587d.m7623A(th)) {
            enumC3170a3 = EnumC3170a.f11360B;
        } else {
            Iterator it = AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C3173d(2)), 8).iterator();
            do {
                enumC3170a2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Throwable th2 = (Throwable) it.next();
                if (th2 instanceof UnknownHostException) {
                    enumC3170a2 = EnumC3170a.f11428s;
                } else if (th2 instanceof SSLException) {
                    enumC3170a2 = EnumC3170a.f11430t;
                } else if ((th2 instanceof SocketTimeoutException) || (th2 instanceof TimeoutException)) {
                    enumC3170a2 = EnumC3170a.f11426r;
                } else if ((th2 instanceof ConnectException) || (th2 instanceof NoRouteToHostException) || (th2 instanceof PortUnreachableException)) {
                    enumC3170a2 = EnumC3170a.f11424q;
                }
            } while (enumC3170a2 == null);
            enumC3170a3 = enumC3170a2;
        }
        EnumC3170a enumC3170a4 = enumC3170a3 == null ? enumC3170a : enumC3170a3;
        if (enumC3170a4 != enumC3170a) {
            objArr = new Object[0];
        }
        return m6791P(enumC3170a4, Arrays.copyOf(objArr, objArr.length), null, th, map, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0066  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6794a(String str, InterfaceC5040a interfaceC5040a, String str2, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8, int i9) {
        String str3;
        int i10;
        InterfaceC5040a interfaceC5040a3;
        int i11;
        String str4;
        int i12;
        InterfaceC5040a interfaceC5040a4;
        int i13;
        int i14;
        String str5;
        C5112U c5112u;
        InterfaceC5040a interfaceC5040a5;
        InterfaceC5040a interfaceC5040a6;
        Object m8497O;
        int i15;
        C10257p c10257p;
        String str6;
        C7735n c7735n;
        C5112U c5112u2;
        InterfaceC5040a interfaceC5040a7;
        boolean z8;
        String str7;
        String str8;
        InterfaceC5040a interfaceC5040a8;
        C10257p c10257p2;
        Object m8497O2;
        InterfaceC5040a interfaceC5040a9;
        InterfaceC5040a interfaceC5040a10;
        String str9;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(683803600);
        int i16 = i9 & 1;
        if (i16 != 0) {
            i10 = i8 | 6;
            str3 = str;
        } else if ((i8 & 6) == 0) {
            str3 = str;
            i10 = (c5155q2.m8520g(str3) ? 4 : 2) | i8;
        } else {
            str3 = str;
            i10 = i8;
        }
        int i17 = i9 & 2;
        if (i17 != 0) {
            i11 = i10 | 48;
            interfaceC5040a3 = interfaceC5040a;
        } else {
            interfaceC5040a3 = interfaceC5040a;
            i11 = i10 | (c5155q2.m8524i(interfaceC5040a3) ? 32 : 16);
        }
        int i18 = i9 & 4;
        if (i18 != 0) {
            i11 |= 384;
        } else if ((i8 & 384) == 0) {
            str4 = str2;
            i11 |= c5155q2.m8520g(str4) ? 256 : 128;
            i12 = i9 & 8;
            if (i12 == 0) {
                i13 = i11 | 3072;
                interfaceC5040a4 = interfaceC5040a2;
            } else {
                interfaceC5040a4 = interfaceC5040a2;
                i13 = i11 | (c5155q2.m8524i(interfaceC5040a4) ? 2048 : 1024);
            }
            i14 = i13;
            if ((i14 & 1171) == 1170 || !c5155q2.m8487E()) {
                str5 = i16 == 0 ? null : str3;
                c5112u = C5145l.f20694a;
                if (i17 == 0) {
                    c5155q2.m8506Y(1849434622);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8497O3 == c5112u) {
                        m8497O3 = new C2294V9(24);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    interfaceC5040a5 = (InterfaceC5040a) m8497O3;
                } else {
                    interfaceC5040a5 = interfaceC5040a3;
                }
                if (i18 != 0) {
                    str4 = null;
                }
                if (i12 == 0) {
                    c5155q2.m8506Y(1849434622);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8497O4 == c5112u) {
                        m8497O4 = new C2294V9(24);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    interfaceC5040a6 = (InterfaceC5040a) m8497O4;
                } else {
                    interfaceC5040a6 = interfaceC5040a4;
                }
                c5155q2.m8506Y(1849434622);
                m8497O = c5155q2.m8497O();
                if (m8497O == c5112u) {
                    m8497O = AbstractC0203L.m520u(c5155q2);
                }
                C10257p c10257p3 = (C10257p) m8497O;
                c5155q2.m8536q(false);
                C7735n c7735n2 = C7735n.f31624m;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, 28, 0.0f, 0.0f, 13);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(16), C7723b.f31608v, c5155q2, 6);
                i15 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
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
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                c5155q2.m8506Y(-1892557784);
                if (str5 == null) {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    z8 = false;
                    str6 = str4;
                    c7735n = c7735n2;
                    c10257p = c10257p3;
                    c5112u2 = c5112u;
                    InterfaceC5040a interfaceC5040a11 = interfaceC5040a5;
                    AbstractC4362g2.m7466a(interfaceC5040a11, AbstractC3692p.m6856a(AbstractC6093a.m10257b(c7735n2, c10257p3), m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q2, 0, 4), false, null, m6858c.m6860b(AbstractC4233E.m7386a(c5155q2)), null, null, null, AbstractC6929b.m12224b(1154610495, new C3968w0(str5, 7), c5155q2), c5155q2, ((i14 >> 3) & 14) | 805306368, 492);
                    interfaceC5040a7 = interfaceC5040a11;
                    c5155q2 = c5155q2;
                } else {
                    c10257p = c10257p3;
                    str6 = str4;
                    c7735n = c7735n2;
                    c5112u2 = c5112u;
                    interfaceC5040a7 = interfaceC5040a5;
                    z8 = false;
                }
                c5155q2.m8536q(z8);
                c5155q2.m8506Y(-1892543455);
                str7 = str6;
                if (str7 == null) {
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                    C4228D m6860b = m6858c2.m6860b(AbstractC4233E.m7391f(c5155q2));
                    C10257p c10257p4 = c10257p;
                    InterfaceC7738q interfaceC7738q = c7735n;
                    if (str5 == null) {
                        interfaceC7738q = AbstractC6093a.m10257b(interfaceC7738q, c10257p4);
                    }
                    int i19 = ((i14 >> 9) & 14) | 805306368;
                    C5155q c5155q3 = c5155q2;
                    str8 = str7;
                    c10257p2 = c10257p4;
                    interfaceC5040a8 = interfaceC5040a6;
                    AbstractC4362g2.m7469d(interfaceC5040a8, AbstractC3692p.m6856a(interfaceC7738q, m6858c2, AbstractC1523g.m3266b(20), 0.0f, c5155q2, 0, 4), false, null, m6860b, null, null, AbstractC6929b.m12224b(1869161080, new C3968w0(str7, 8), c5155q2), c5155q3, i19, 492);
                    c5155q2 = c5155q3;
                } else {
                    str8 = str7;
                    interfaceC5040a8 = interfaceC5040a6;
                    c10257p2 = c10257p;
                }
                c5155q2.m8536q(z8);
                c5155q2.m8536q(true);
                c5155q2.m8506Y(5004770);
                m8497O2 = c5155q2.m8497O();
                if (m8497O2 == c5112u2) {
                    m8497O2 = new C5798B(c10257p2, null);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(z8);
                AbstractC5157r.m8586h(str5, str8, (InterfaceC5044e) m8497O2, c5155q2);
                interfaceC5040a9 = interfaceC5040a8;
                interfaceC5040a10 = interfaceC5040a7;
                str9 = str8;
                str3 = str5;
            } else {
                c5155q2.m8500S();
                interfaceC5040a10 = interfaceC5040a3;
                str9 = str4;
                interfaceC5040a9 = interfaceC5040a4;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C5842z(str3, interfaceC5040a10, str9, interfaceC5040a9, i8, i9);
                return;
            }
            return;
        }
        str4 = str2;
        i12 = i9 & 8;
        if (i12 == 0) {
        }
        i14 = i13;
        if ((i14 & 1171) == 1170) {
        }
        if (i16 == 0) {
        }
        c5112u = C5145l.f20694a;
        if (i17 == 0) {
        }
        if (i18 != 0) {
        }
        if (i12 == 0) {
        }
        c5155q2.m8506Y(1849434622);
        m8497O = c5155q2.m8497O();
        if (m8497O == c5112u) {
        }
        C10257p c10257p32 = (C10257p) m8497O;
        c5155q2.m8536q(false);
        C7735n c7735n22 = C7735n.f31624m;
        InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n22, 0.0f, 28, 0.0f, 0.0f, 13);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(16), C7723b.f31608v, c5155q2, 6);
        i15 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l2);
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
        AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
        c5155q2.m8506Y(-1892557784);
        if (str5 == null) {
        }
        c5155q2.m8536q(z8);
        c5155q2.m8506Y(-1892543455);
        str7 = str6;
        if (str7 == null) {
        }
        c5155q2.m8536q(z8);
        c5155q2.m8536q(true);
        c5155q2.m8506Y(5004770);
        m8497O2 = c5155q2.m8497O();
        if (m8497O2 == c5112u2) {
        }
        c5155q2.m8536q(z8);
        AbstractC5157r.m8586h(str5, str8, (InterfaceC5044e) m8497O2, c5155q2);
        interfaceC5040a9 = interfaceC5040a8;
        interfaceC5040a10 = interfaceC5040a7;
        str9 = str8;
        str3 = str5;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: b */
    public static final void m6795b(String str, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(46813030);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 10, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16149j, c5155q, (i9 & 14) | 48, 0, 65016);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4201x1(i8, 3, str);
        }
    }

    /* renamed from: c */
    public static final void m6796c(String str, C5155q c5155q, int i8) {
        c5155q.m8509a0(236947503);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4352e2.m7457b(0.0f, 0, 0, 31, 0L, 0L, c5155q, null);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 20, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q, 54, 0, 65532);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 2, str);
        }
    }

    /* renamed from: d */
    public static final void m6797d(String str, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(266524834);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(str, null, 0L, 0L, C4871t.f19476w, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16144e, c5155q, (i9 & 14) | 196608, 0, 64990);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4201x1(i8, 2, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:214:0x0697, code lost:
    
        if (r9.longValue() > (java.lang.System.currentTimeMillis() / 1000)) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x06a8, code lost:
    
        r48 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x06a6, code lost:
    
        if (r3.m8810b().compareTo((p304j$.time.chrono.ChronoLocalDate) r11) >= 0) goto L185;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0945  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0819 A[LOOP:0: B:183:0x0813->B:185:0x0819, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06bd  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6798e(List list, List list2, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        C10207e c10207e;
        LocalDate localDate;
        InterfaceC5122Z interfaceC5122Z;
        C5130d0 c5130d0;
        InterfaceC5122Z interfaceC5122Z2;
        Context context;
        LocalDate localDate2;
        Object c5310v0;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        C5130d0 c5130d02;
        InterfaceC5122Z interfaceC5122Z5;
        C10207e c10207e2;
        C5318Y c5318y;
        C5155q c5155q2;
        ArrayList arrayList;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        Object obj;
        InterfaceC5122Z interfaceC5122Z8;
        LocalDate localDate3;
        boolean z8;
        Long l8;
        Object obj2;
        InterfaceC3532w c3531v;
        InterfaceC3532w c3529t;
        boolean m8520g;
        YearMonth parse;
        boolean m8524i;
        Object m8497O;
        boolean m16445I;
        Object m8497O2;
        boolean m16445I2;
        Object m8497O3;
        Object m507h;
        Object m507h2;
        Object m507h3;
        boolean m8524i2;
        Object m8497O4;
        boolean m8524i3;
        Object m8497O5;
        YearMonth yearMonth;
        Context context2;
        boolean m8524i4;
        Object m8497O6;
        InterfaceC5122Z interfaceC5122Z9;
        InterfaceC5122Z interfaceC5122Z10;
        C5318Y c5318y2;
        C5318Y c5318y3;
        final int i9 = 0;
        final int i10 = 1;
        AbstractC5444k.m9028h(list, "followed");
        AbstractC5444k.m9028h(list2, "knownTitles");
        AbstractC5444k.m9028h(interfaceC5042c, "onOpen");
        c5155q.m8509a0(-1545831810);
        if (((i8 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(list2) ? 32 : 16)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context3 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(context3);
            Object m8497O7 = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8520g2 || m8497O7 == obj3) {
                m8497O7 = context3.getSharedPreferences("frog_manga_schedule_ui", 0);
                c5155q.m8525i0(m8497O7);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) m8497O7;
            c5155q.m8536q(false);
            final LocalDate now = LocalDate.now();
            Object[] objArr = new Object[0];
            c5155q.m8506Y(5004770);
            boolean m8524i5 = c5155q.m8524i(now);
            Object m8497O8 = c5155q.m8497O();
            if (m8524i5 || m8497O8 == obj3) {
                m8497O8 = new InterfaceC5040a() { // from class: W4.L0
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        switch (i9) {
                            case 0:
                                return AbstractC5157r.m8564S(now.toString(), C5112U.f20651r);
                            default:
                                return AbstractC5157r.m8564S(YearMonth.from(now).toString(), C5112U.f20651r);
                        }
                    }
                };
                c5155q.m8525i0(m8497O8);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O8, c5155q, 0, 6);
            Object[] objArr2 = new Object[0];
            c5155q.m8506Y(5004770);
            boolean m8524i6 = c5155q.m8524i(now);
            Object m8497O9 = c5155q.m8497O();
            if (m8524i6 || m8497O9 == obj3) {
                m8497O9 = new InterfaceC5040a() { // from class: W4.L0
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        switch (i10) {
                            case 0:
                                return AbstractC5157r.m8564S(now.toString(), C5112U.f20651r);
                            default:
                                return AbstractC5157r.m8564S(YearMonth.from(now).toString(), C5112U.f20651r);
                        }
                    }
                };
                c5155q.m8525i0(m8497O9);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O9, c5155q, 0, 6);
            c5155q.m8506Y(1849434622);
            Object m8497O10 = c5155q.m8497O();
            if (m8497O10 == obj3) {
                m8497O10 = AbstractC5157r.m8564S(Boolean.valueOf(sharedPreferences.getBoolean("calendar", false)), C5112U.f20651r);
                c5155q.m8525i0(m8497O10);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O10;
            Object m507h4 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h4 == obj3) {
                m507h4 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m507h4);
            }
            C5130d0 c5130d03 = (C5130d0) m507h4;
            Object m507h5 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h5 == obj3) {
                m507h5 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m507h5);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m507h5;
            Object m507h6 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h6 == obj3) {
                m507h6 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m507h6);
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m507h6;
            Object m507h7 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h7 == obj3) {
                m507h7 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m507h7);
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m507h7;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(context3);
            Object m8497O11 = c5155q.m8497O();
            if (m8520g3 || m8497O11 == obj3) {
                C10725c c10725c = C5269H0.f21286a;
                m8497O11 = AbstractC5157r.m8564S(C5269H0.m8786c(context3), C5112U.f20651r);
                c5155q.m8525i0(m8497O11);
            }
            InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m8497O11;
            Object m507h8 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h8 == obj3) {
                m507h8 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m507h8);
            }
            InterfaceC5122Z interfaceC5122Z18 = (InterfaceC5122Z) m507h8;
            Object m507h9 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h9 == obj3) {
                m507h9 = AbstractC5157r.m8564S(Boolean.valueOf(Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context3, "android.permission.POST_NOTIFICATIONS") == 0), C5112U.f20651r);
                c5155q.m8525i0(m507h9);
            }
            InterfaceC5122Z interfaceC5122Z19 = (InterfaceC5122Z) m507h9;
            c5155q.m8536q(false);
            C1670H c1670h = new C1670H(false);
            c5155q.m8506Y(-1633490746);
            Object m8497O12 = c5155q.m8497O();
            if (m8497O12 == obj3) {
                m8497O12 = new C3874d1(interfaceC5122Z19, interfaceC5122Z18, 2);
                c5155q.m8525i0(m8497O12);
            }
            c5155q.m8536q(false);
            C6922j m6382Y = AbstractC3488b.m6382Y(c1670h, (InterfaceC5042c) m8497O12, c5155q, 48);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C5417y.f22037c, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8524i7 = c5155q.m8524i(context3);
            Object m8497O13 = c5155q.m8497O();
            if (m8524i7 || m8497O13 == obj3) {
                m8497O13 = new C5287N0(context3, null);
                c5155q.m8525i0(m8497O13);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O13, c5155q, context3);
            Object m8497O14 = c5155q.m8497O();
            if (m8497O14 == obj3) {
                m8497O14 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e3 = ((C5171y) m8497O14).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O15 = c5155q.m8497O();
            if (m8497O15 == obj3) {
                c10207e = c10207e3;
                m8497O15 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O15);
            } else {
                c10207e = c10207e3;
            }
            InterfaceC5122Z interfaceC5122Z20 = (InterfaceC5122Z) m8497O15;
            c5155q.m8536q(false);
            LocalDate parse2 = LocalDate.parse((String) interfaceC5122Z11.getValue());
            String str = (String) interfaceC5122Z11.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g4 = c5155q.m8520g(str);
            Object m8497O16 = c5155q.m8497O();
            if (m8520g4 || m8497O16 == obj3) {
                C5253C c5253c = C5253C.f21161a;
                AbstractC5444k.m9025e(parse2);
                m8497O16 = AbstractC5157r.m8564S(c5253c.m8744b(context3, parse2), C5112U.f20651r);
                c5155q.m8525i0(m8497O16);
            }
            InterfaceC5122Z interfaceC5122Z21 = (InterfaceC5122Z) m8497O16;
            Object m507h10 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h10 == obj3) {
                m507h10 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m507h10);
            }
            InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m507h10;
            Object m507h11 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h11 == obj3) {
                C5136g0 m8564S = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8564S);
                m507h11 = m8564S;
            }
            InterfaceC5122Z interfaceC5122Z23 = (InterfaceC5122Z) m507h11;
            c5155q.m8536q(false);
            Boolean bool = (Boolean) interfaceC5122Z14.getValue();
            bool.getClass();
            Boolean bool2 = (Boolean) interfaceC5122Z22.getValue();
            bool2.getClass();
            c5155q.m8506Y(-1746271574);
            Object m8497O17 = c5155q.m8497O();
            if (m8497O17 == obj3) {
                localDate = now;
                m8497O17 = new C5298R0(interfaceC5122Z14, interfaceC5122Z22, interfaceC5122Z15, null);
                c5155q.m8525i0(m8497O17);
            } else {
                localDate = now;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(bool, bool2, (InterfaceC5044e) m8497O17, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O18 = c5155q.m8497O();
            if (m8497O18 == obj3) {
                m8497O18 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O18);
            }
            C5130d0 c5130d04 = (C5130d0) m8497O18;
            c5155q.m8536q(false);
            String str2 = (String) interfaceC5122Z11.getValue();
            Integer m7229o = AbstractC4069E1.m7229o(c5130d03, c5155q, -1224400529);
            boolean m8520g5 = c5155q.m8520g(interfaceC5122Z21) | c5155q.m8524i(context3) | c5155q.m8524i(parse2);
            Object m8497O19 = c5155q.m8497O();
            if (m8520g5 || m8497O19 == obj3) {
                interfaceC5122Z = interfaceC5122Z21;
                c5130d0 = c5130d03;
                interfaceC5122Z2 = interfaceC5122Z22;
                m8497O19 = new C5301S0(context3, parse2, c5130d0, c5130d04, interfaceC5122Z2, interfaceC5122Z23, interfaceC5122Z, null);
                context = context3;
                localDate2 = parse2;
                c5155q.m8525i0(m8497O19);
            } else {
                interfaceC5122Z = interfaceC5122Z21;
                c5130d0 = c5130d03;
                interfaceC5122Z2 = interfaceC5122Z22;
                localDate2 = parse2;
                context = context3;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(str2, m7229o, (InterfaceC5044e) m8497O19, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8520g6 = c5155q.m8520g(list);
            Object m8497O20 = c5155q.m8497O();
            if (m8520g6 || m8497O20 == obj3) {
                List list3 = list;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC5275J0.m8807g(((C5379n2) it.next()).f21845b));
                }
                m8497O20 = AbstractC1147p.m2337w1(arrayList2);
                c5155q.m8525i0(m8497O20);
            }
            Set set = (Set) m8497O20;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(c5130d0.m8389f());
            c5155q.m8506Y(-1224400529);
            boolean m8520g7 = c5155q.m8520g(interfaceC5122Z17) | c5155q.m8524i(context) | c5155q.m8524i(list);
            Object m8497O21 = c5155q.m8497O();
            if (m8520g7 || m8497O21 == obj3) {
                interfaceC5122Z3 = interfaceC5122Z14;
                Context context4 = context;
                interfaceC5122Z4 = interfaceC5122Z17;
                c5130d02 = c5130d0;
                interfaceC5122Z5 = interfaceC5122Z16;
                c10207e2 = c10207e;
                c5318y = null;
                C5155q c5155q3 = c5155q;
                c5310v0 = new C5310V0(context4, list, interfaceC5122Z3, interfaceC5122Z5, c5130d02, interfaceC5122Z4, null);
                context = context4;
                c5155q3.m8525i0(c5310v0);
                c5155q2 = c5155q3;
            } else {
                c5310v0 = m8497O21;
                interfaceC5122Z4 = interfaceC5122Z17;
                c5130d02 = c5130d0;
                interfaceC5122Z5 = interfaceC5122Z16;
                c10207e2 = c10207e;
                c5318y = null;
                c5155q2 = c5155q;
                interfaceC5122Z3 = interfaceC5122Z14;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(valueOf, set, (InterfaceC5044e) c5310v0, c5155q2);
            C5319Y0 c5319y0 = (C5319Y0) interfaceC5122Z4.getValue();
            C5376n c5376n = (C5376n) interfaceC5122Z.getValue();
            c5155q2.m8506Y(-1746271574);
            boolean m8520g8 = c5155q2.m8520g(c5319y0) | c5155q2.m8520g(c5376n) | c5155q2.m8520g(list2);
            Object m8497O22 = c5155q2.m8497O();
            if (m8520g8 || m8497O22 == obj3) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C5379n2 c5379n2 = (C5379n2) it2.next();
                    List m2345h0 = AbstractC1148q.m2345h0(c5379n2.f21845b, c5379n2.f21846c);
                    Iterator it3 = it2;
                    ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
                    Iterator it4 = m2345h0.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(new C0911j(AbstractC5275J0.m8807g((String) it4.next()), c5379n2));
                    }
                    AbstractC1154w.m2361v0(arrayList3, arrayList4);
                    it2 = it3;
                }
                Map m2232k0 = AbstractC1125G.m2232k0(arrayList3);
                List list4 = ((C5319Y0) interfaceC5122Z4.getValue()).f21523b;
                C5253C c5253c2 = C5253C.f21161a;
                synchronized (c5253c2) {
                    try {
                        AbstractC5444k.m9028h(context, "context");
                        c5253c2.m8745c(context);
                        Collection values = C5253C.f21164d.values();
                        AbstractC5444k.m9027g(values, "<get-values>(...)");
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it5 = values.iterator();
                        while (it5.hasNext()) {
                            AbstractC1154w.m2361v0(arrayList5, ((C5376n) it5.next()).f21823c);
                        }
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        interfaceC5122Z6 = interfaceC5122Z3;
                        int size = arrayList5.size();
                        interfaceC5122Z7 = interfaceC5122Z5;
                        int i11 = 0;
                        while (i11 < size) {
                            int i12 = size;
                            Object obj4 = arrayList5.get(i11);
                            int i13 = i11 + 1;
                            if (hashSet.add(((C5318Y) obj4).m8811c())) {
                                arrayList.add(obj4);
                            }
                            size = i12;
                            i11 = i13;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ArrayList m2317c1 = AbstractC1147p.m2317c1(list4, arrayList);
                ArrayList arrayList6 = new ArrayList();
                int size2 = m2317c1.size();
                int i14 = 0;
                while (i14 < size2) {
                    Object obj5 = m2317c1.get(i14);
                    i14++;
                    C5318Y c5318y4 = (C5318Y) obj5;
                    C5379n2 c5379n22 = (C5379n2) m2232k0.get(AbstractC5275J0.m8807g(c5318y4.f21511a));
                    if (c5379n22 == null) {
                        c5379n22 = (C5379n2) m2232k0.get(AbstractC5275J0.m8807g(c5318y4.f21520j));
                    }
                    Map map = m2232k0;
                    if (AbstractC5444k.m9023c(c5318y4.f21514d, "MangaUpdates") && c5379n22 == null) {
                        c5318y4 = c5318y;
                    } else if (AbstractC7049p.m12354c1(c5318y4.f21512b) && c5379n22 != null) {
                        String str3 = c5379n22.f21847d;
                        String str4 = c5318y4.f21511a;
                        AbstractC5444k.m9028h(str4, "title");
                        AbstractC5444k.m9028h(str3, "cover");
                        String str5 = c5318y4.f21513c;
                        AbstractC5444k.m9028h(str5, "publisherUrl");
                        String str6 = c5318y4.f21514d;
                        AbstractC5444k.m9028h(str6, "source");
                        String str7 = c5318y4.f21515e;
                        AbstractC5444k.m9028h(str7, "date");
                        String str8 = c5318y4.f21516f;
                        AbstractC5444k.m9028h(str8, "chapter");
                        String str9 = c5318y4.f21518h;
                        AbstractC5444k.m9028h(str9, "note");
                        String str10 = c5318y4.f21520j;
                        AbstractC5444k.m9028h(str10, "lookupTitle");
                        c5318y4 = new C5318Y(str4, str3, str5, str6, str7, str8, c5318y4.f21517g, str9, c5318y4.f21519i, str10);
                    }
                    if (c5318y4 != null) {
                        arrayList6.add(c5318y4);
                    }
                    m2232k0 = map;
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int size3 = arrayList6.size();
                int i15 = 0;
                while (i15 < size3) {
                    Object obj6 = arrayList6.get(i15);
                    i15++;
                    if (hashSet2.add(((C5318Y) obj6).m8811c())) {
                        arrayList7.add(obj6);
                    }
                }
                c5155q2.m8525i0(arrayList7);
                obj = arrayList7;
            } else {
                interfaceC5122Z6 = interfaceC5122Z3;
                interfaceC5122Z7 = interfaceC5122Z5;
                obj = m8497O22;
            }
            List list5 = (List) obj;
            c5155q2.m8536q(false);
            int i16 = ((C5319Y0) interfaceC5122Z4.getValue()).f21525d;
            int i17 = ((C5319Y0) interfaceC5122Z4.getValue()).f21527f;
            c5155q2.m8506Y(-1224400529);
            LocalDate localDate4 = localDate;
            boolean m8516e = c5155q2.m8516e(i16) | c5155q2.m8520g(list5) | c5155q2.m8520g(localDate2) | c5155q2.m8520g(localDate4) | c5155q2.m8516e(i17);
            Object m8497O23 = c5155q2.m8497O();
            if (m8516e || m8497O23 == obj3) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj7 : list5) {
                    if (((C5318Y) obj7).m8810b().equals(localDate2)) {
                        arrayList8.add(obj7);
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList8, new C5340e(3));
                ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                Iterator it6 = m2324j1.iterator();
                while (it6.hasNext()) {
                    C5318Y c5318y5 = (C5318Y) it6.next();
                    AbstractC5444k.m9025e(localDate4);
                    AbstractC5444k.m9028h(c5318y5, "<this>");
                    String m8811c = c5318y5.m8811c();
                    String str11 = c5318y5.f21514d;
                    List m2345h02 = AbstractC1148q.m2345h0("MANGA", str11);
                    Long l9 = c5318y5.f21519i;
                    Iterator it7 = it6;
                    boolean z9 = c5318y5.f21517g;
                    if (z9) {
                        if (l9 != null) {
                            z8 = z9;
                            l8 = l9;
                        } else {
                            z8 = z9;
                            l8 = l9;
                        }
                        String str12 = !z8 ? l8 != null ? "SCHEDULED" : "EXPECTED" : AbstractC5444k.m9023c(str11, "MangaDex") ? "UPLOADED" : "RELEASED";
                        String str13 = !z8 ? "Time TBA" : "Date only";
                        String m6792Q = m6792Q(c5318y5);
                        String str14 = c5318y5.f21514d;
                        String str15 = c5318y5.f21513c;
                        String str16 = c5318y5.f21511a;
                        InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z4;
                        String str17 = c5318y5.f21512b;
                        LocalDate localDate5 = localDate4;
                        String str18 = c5318y5.f21516f;
                        LocalDate localDate6 = localDate2;
                        Long l10 = c5318y5.f21519i;
                        AbstractC5444k.m9028h(m8811c, "key");
                        AbstractC5444k.m9028h(str16, "title");
                        AbstractC5444k.m9028h(str17, "cover");
                        AbstractC5444k.m9028h(str18, "subtitle");
                        AbstractC5444k.m9028h(str14, "sourceLabel");
                        AbstractC5444k.m9028h(str15, "sourceUrl");
                        AbstractC5444k.m9028h(m6792Q, "note");
                        String str19 = m6792Q(c5318y5) + (((C5319Y0) interfaceC5122Z24.getValue()).f21527f + ((C5319Y0) interfaceC5122Z24.getValue()).f21525d <= 0 ? "\n\nCoverage is incomplete. Some publisher pages have not refreshed; saved dates may be older." : "");
                        AbstractC5444k.m9028h(str19, "note");
                        arrayList9.add(new C6871i(m8811c, str16, str17, str18, m2345h02, r48, str12, l10, str13, str14, str15, str19));
                        it6 = it7;
                        interfaceC5122Z4 = interfaceC5122Z24;
                        localDate2 = localDate6;
                        localDate4 = localDate5;
                    } else {
                        z8 = z9;
                        l8 = l9;
                    }
                    boolean z10 = false;
                    String str122 = !z8 ? l8 != null ? "SCHEDULED" : "EXPECTED" : AbstractC5444k.m9023c(str11, "MangaDex") ? "UPLOADED" : "RELEASED";
                    String str132 = !z8 ? "Time TBA" : "Date only";
                    String m6792Q2 = m6792Q(c5318y5);
                    String str142 = c5318y5.f21514d;
                    String str152 = c5318y5.f21513c;
                    String str162 = c5318y5.f21511a;
                    InterfaceC5122Z interfaceC5122Z242 = interfaceC5122Z4;
                    String str172 = c5318y5.f21512b;
                    LocalDate localDate52 = localDate4;
                    String str182 = c5318y5.f21516f;
                    LocalDate localDate62 = localDate2;
                    Long l102 = c5318y5.f21519i;
                    AbstractC5444k.m9028h(m8811c, "key");
                    AbstractC5444k.m9028h(str162, "title");
                    AbstractC5444k.m9028h(str172, "cover");
                    AbstractC5444k.m9028h(str182, "subtitle");
                    AbstractC5444k.m9028h(str142, "sourceLabel");
                    AbstractC5444k.m9028h(str152, "sourceUrl");
                    AbstractC5444k.m9028h(m6792Q2, "note");
                    if (((C5319Y0) interfaceC5122Z242.getValue()).f21527f + ((C5319Y0) interfaceC5122Z242.getValue()).f21525d <= 0) {
                    }
                    String str192 = m6792Q(c5318y5) + (((C5319Y0) interfaceC5122Z242.getValue()).f21527f + ((C5319Y0) interfaceC5122Z242.getValue()).f21525d <= 0 ? "\n\nCoverage is incomplete. Some publisher pages have not refreshed; saved dates may be older." : "");
                    AbstractC5444k.m9028h(str192, "note");
                    arrayList9.add(new C6871i(m8811c, str162, str172, str182, m2345h02, z10, str122, l102, str132, str142, str152, str192));
                    it6 = it7;
                    interfaceC5122Z4 = interfaceC5122Z242;
                    localDate2 = localDate62;
                    localDate4 = localDate52;
                }
                interfaceC5122Z8 = interfaceC5122Z4;
                localDate3 = localDate2;
                c5155q2.m8525i0(arrayList9);
                obj2 = arrayList9;
            } else {
                interfaceC5122Z8 = interfaceC5122Z4;
                localDate3 = localDate2;
                obj2 = m8497O23;
            }
            List list6 = (List) obj2;
            c5155q2.m8536q(false);
            boolean z11 = ((C5319Y0) interfaceC5122Z8.getValue()).f21522a > 0 || ((C5376n) interfaceC5122Z.getValue()).f21822b > 0;
            if (!z11 && (((Boolean) interfaceC5122Z6.getValue()).booleanValue() || ((Boolean) interfaceC5122Z2.getValue()).booleanValue())) {
                c3529t = C3530u.f12819a;
            } else if (z11 || ((C3172c) interfaceC5122Z7.getValue()) == null || ((C3172c) interfaceC5122Z23.getValue()) == null) {
                c3531v = new C3531v(list6);
                c5155q2.m8506Y(5004770);
                m8520g = c5155q2.m8520g(list5);
                Object m8497O24 = c5155q2.m8497O();
                Object obj8 = m8497O24;
                if (!m8520g || m8497O24 == obj3) {
                    Map m6814u = m6814u(new C3055m0(list5, 1));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(m6814u.size()));
                    for (Map.Entry entry : m6814u.entrySet()) {
                        linkedHashMap.put(entry.getKey(), new ScheduleDayCount(((Number) entry.getValue()).intValue(), true));
                    }
                    c5155q2.m8525i0(linkedHashMap);
                    obj8 = linkedHashMap;
                }
                Map map2 = (Map) obj8;
                c5155q2.m8536q(false);
                boolean z12 = !((Boolean) interfaceC5122Z15.getValue()).booleanValue() && (((Boolean) interfaceC5122Z6.getValue()).booleanValue() || ((Boolean) interfaceC5122Z2.getValue()).booleanValue()) && z11;
                boolean booleanValue = ((Boolean) interfaceC5122Z13.getValue()).booleanValue();
                AbstractC5444k.m9025e(localDate3);
                parse = YearMonth.parse((String) interfaceC5122Z12.getValue());
                AbstractC5444k.m9027g(parse, "parse(...)");
                Set set2 = (Set) m8606z.getValue();
                String str20 = (!((Boolean) interfaceC5122Z6.getValue()).booleanValue() || ((Boolean) interfaceC5122Z2.getValue()).booleanValue()) ? "Checking chapter dates…" : "No chapter dates loaded for this day";
                c5155q2.m8506Y(-1633490746);
                m8524i = c5155q2.m8524i(sharedPreferences);
                m8497O = c5155q2.m8497O();
                if (!m8524i || m8497O == obj3) {
                    m8497O = new C0163k(sharedPreferences, 24, interfaceC5122Z13);
                    c5155q2.m8525i0(m8497O);
                }
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O;
                m16445I = AbstractC10303E.m16445I(c5155q2, false, -1633490746, interfaceC5122Z11) | c5155q2.m8520g(interfaceC5122Z12);
                m8497O2 = c5155q2.m8497O();
                if (!m16445I || m8497O2 == obj3) {
                    m8497O2 = new C3874d1(interfaceC5122Z11, interfaceC5122Z12, 3);
                    c5155q2.m8525i0(m8497O2);
                }
                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O2;
                m16445I2 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z12);
                m8497O3 = c5155q2.m8497O();
                if (!m16445I2 || m8497O3 == obj3) {
                    m8497O3 = new C4785j(10, interfaceC5122Z12);
                    c5155q2.m8525i0(m8497O3);
                }
                InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) m8497O3;
                m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
                if (m507h == obj3) {
                    m507h = new C5325a0(14);
                    c5155q2.m8525i0(m507h);
                }
                InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m507h;
                int i18 = 0;
                m507h2 = AbstractC0203L.m507h(-1633490746, c5155q2, false);
                if (m507h2 == obj3) {
                    m507h2 = new C5278K0(interfaceC5122Z15, c5130d02, i18);
                    c5155q2.m8525i0(m507h2);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m507h2;
                m507h3 = AbstractC0203L.m507h(-1633490746, c5155q2, false);
                if (m507h3 == obj3) {
                    m507h3 = new C5278K0(interfaceC5122Z15, c5130d02, 1);
                    c5155q2.m8525i0(m507h3);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m507h3;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(-1224400529);
                C10207e c10207e4 = c10207e2;
                m8524i2 = c5155q2.m8524i(c10207e4) | c5155q2.m8524i(list2) | c5155q2.m8524i(context);
                m8497O4 = c5155q2.m8497O();
                if (!m8524i2 || m8497O4 == obj3) {
                    Context context5 = context;
                    C4986j c4986j = new C4986j(c10207e4, interfaceC5122Z20, list2, interfaceC5042c, context5);
                    context = context5;
                    c5155q2.m8525i0(c4986j);
                    m8497O4 = c4986j;
                }
                InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O4;
                m8524i3 = c5155q2.m8524i(context) | AbstractC10303E.m16445I(c5155q2, false, -1224400529, m8606z) | c5155q2.m8524i(list5) | c5155q2.m8524i(m6382Y);
                m8497O5 = c5155q2.m8497O();
                if (!m8524i3 || m8497O5 == obj3) {
                    yearMonth = parse;
                    C5284M0 c5284m0 = new C5284M0(context, list5, m6382Y, m8606z, interfaceC5122Z18, interfaceC5122Z19, 0);
                    c5155q2.m8525i0(c5284m0);
                    m8497O5 = c5284m0;
                } else {
                    yearMonth = parse;
                }
                c5155q2.m8536q(false);
                context2 = context;
                AbstractC6858D.m12178k(c3531v, z12, booleanValue, localDate3, yearMonth, map2, false, set2, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5042c5, interfaceC5040a, interfaceC5040a2, interfaceC5042c6, (InterfaceC5042c) m8497O5, null, str20, c5155q, 1572864, 3504, 65536);
                C5318Y c5318y6 = (C5318Y) interfaceC5122Z18.getValue();
                Boolean bool3 = (Boolean) interfaceC5122Z19.getValue();
                bool3.getClass();
                c5155q.m8506Y(-1746271574);
                m8524i4 = c5155q.m8524i(context2);
                m8497O6 = c5155q.m8497O();
                if (!m8524i4 || m8497O6 == obj3) {
                    interfaceC5122Z9 = interfaceC5122Z18;
                    interfaceC5122Z10 = interfaceC5122Z19;
                    c5318y2 = null;
                    m8497O6 = new C5293P0(context2, interfaceC5122Z9, interfaceC5122Z10, null);
                    c5155q.m8525i0(m8497O6);
                } else {
                    interfaceC5122Z9 = interfaceC5122Z18;
                    interfaceC5122Z10 = interfaceC5122Z19;
                    c5318y2 = null;
                }
                c5155q.m8536q(false);
                AbstractC5157r.m8586h(c5318y6, bool3, (InterfaceC5044e) m8497O6, c5155q);
                c5318y3 = (C5318Y) interfaceC5122Z9.getValue();
                if (c5318y3 != null || !((Boolean) interfaceC5122Z10.getValue()).booleanValue() || c5318y3.f21519i != null) {
                    c5318y3 = c5318y2;
                }
                if (c5318y3 != null) {
                    c5155q.m8506Y(5004770);
                    Object m8497O25 = c5155q.m8497O();
                    if (m8497O25 == obj3) {
                        m8497O25 = new C4770F(7, interfaceC5122Z9);
                        c5155q.m8525i0(m8497O25);
                    }
                    c5155q.m8536q(false);
                    int i19 = 4;
                    AbstractC4283O0.m7419a((InterfaceC5040a) m8497O25, AbstractC6929b.m12224b(-1495805142, new C3920m2(context2, c5318y3, interfaceC5122Z9, 2), c5155q), null, AbstractC6929b.m12224b(1983114924, new C3021Q(i19, interfaceC5122Z9), c5155q), AbstractC5392r.f21922c, AbstractC6929b.m12224b(759044079, new C3964v1(i19, c5318y3), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772598, 16276);
                }
            } else {
                C3172c c3172c = (C3172c) interfaceC5122Z23.getValue();
                AbstractC5444k.m9025e(c3172c);
                c3529t = new C3529t(c3172c);
            }
            c3531v = c3529t;
            c5155q2.m8506Y(5004770);
            m8520g = c5155q2.m8520g(list5);
            Object m8497O242 = c5155q2.m8497O();
            Object obj82 = m8497O242;
            if (!m8520g) {
            }
            Map m6814u2 = m6814u(new C3055m0(list5, 1));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(m6814u2.size()));
            while (r1.hasNext()) {
            }
            c5155q2.m8525i0(linkedHashMap2);
            obj82 = linkedHashMap2;
            Map map22 = (Map) obj82;
            c5155q2.m8536q(false);
            if (((Boolean) interfaceC5122Z15.getValue()).booleanValue()) {
            }
            boolean booleanValue2 = ((Boolean) interfaceC5122Z13.getValue()).booleanValue();
            AbstractC5444k.m9025e(localDate3);
            parse = YearMonth.parse((String) interfaceC5122Z12.getValue());
            AbstractC5444k.m9027g(parse, "parse(...)");
            Set set22 = (Set) m8606z.getValue();
            String str202 = (!((Boolean) interfaceC5122Z6.getValue()).booleanValue() || ((Boolean) interfaceC5122Z2.getValue()).booleanValue()) ? "Checking chapter dates…" : "No chapter dates loaded for this day";
            c5155q2.m8506Y(-1633490746);
            m8524i = c5155q2.m8524i(sharedPreferences);
            m8497O = c5155q2.m8497O();
            if (!m8524i) {
            }
            m8497O = new C0163k(sharedPreferences, 24, interfaceC5122Z13);
            c5155q2.m8525i0(m8497O);
            InterfaceC5042c interfaceC5042c22 = (InterfaceC5042c) m8497O;
            m16445I = AbstractC10303E.m16445I(c5155q2, false, -1633490746, interfaceC5122Z11) | c5155q2.m8520g(interfaceC5122Z12);
            m8497O2 = c5155q2.m8497O();
            if (!m16445I) {
            }
            m8497O2 = new C3874d1(interfaceC5122Z11, interfaceC5122Z12, 3);
            c5155q2.m8525i0(m8497O2);
            InterfaceC5042c interfaceC5042c32 = (InterfaceC5042c) m8497O2;
            m16445I2 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z12);
            m8497O3 = c5155q2.m8497O();
            if (!m16445I2) {
            }
            m8497O3 = new C4785j(10, interfaceC5122Z12);
            c5155q2.m8525i0(m8497O3);
            InterfaceC5042c interfaceC5042c42 = (InterfaceC5042c) m8497O3;
            m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h == obj3) {
            }
            InterfaceC5042c interfaceC5042c52 = (InterfaceC5042c) m507h;
            int i182 = 0;
            m507h2 = AbstractC0203L.m507h(-1633490746, c5155q2, false);
            if (m507h2 == obj3) {
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m507h2;
            m507h3 = AbstractC0203L.m507h(-1633490746, c5155q2, false);
            if (m507h3 == obj3) {
            }
            InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) m507h3;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1224400529);
            C10207e c10207e42 = c10207e2;
            m8524i2 = c5155q2.m8524i(c10207e42) | c5155q2.m8524i(list2) | c5155q2.m8524i(context);
            m8497O4 = c5155q2.m8497O();
            if (!m8524i2) {
            }
            Context context52 = context;
            C4986j c4986j2 = new C4986j(c10207e42, interfaceC5122Z20, list2, interfaceC5042c, context52);
            context = context52;
            c5155q2.m8525i0(c4986j2);
            m8497O4 = c4986j2;
            InterfaceC5042c interfaceC5042c62 = (InterfaceC5042c) m8497O4;
            m8524i3 = c5155q2.m8524i(context) | AbstractC10303E.m16445I(c5155q2, false, -1224400529, m8606z) | c5155q2.m8524i(list5) | c5155q2.m8524i(m6382Y);
            m8497O5 = c5155q2.m8497O();
            if (m8524i3) {
            }
            yearMonth = parse;
            C5284M0 c5284m02 = new C5284M0(context, list5, m6382Y, m8606z, interfaceC5122Z18, interfaceC5122Z19, 0);
            c5155q2.m8525i0(c5284m02);
            m8497O5 = c5284m02;
            c5155q2.m8536q(false);
            context2 = context;
            AbstractC6858D.m12178k(c3531v, z12, booleanValue2, localDate3, yearMonth, map22, false, set22, interfaceC5042c22, interfaceC5042c32, interfaceC5042c42, interfaceC5042c52, interfaceC5040a3, interfaceC5040a22, interfaceC5042c62, (InterfaceC5042c) m8497O5, null, str202, c5155q, 1572864, 3504, 65536);
            C5318Y c5318y62 = (C5318Y) interfaceC5122Z18.getValue();
            Boolean bool32 = (Boolean) interfaceC5122Z19.getValue();
            bool32.getClass();
            c5155q.m8506Y(-1746271574);
            m8524i4 = c5155q.m8524i(context2);
            m8497O6 = c5155q.m8497O();
            if (m8524i4) {
            }
            interfaceC5122Z9 = interfaceC5122Z18;
            interfaceC5122Z10 = interfaceC5122Z19;
            c5318y2 = null;
            m8497O6 = new C5293P0(context2, interfaceC5122Z9, interfaceC5122Z10, null);
            c5155q.m8525i0(m8497O6);
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(c5318y62, bool32, (InterfaceC5044e) m8497O6, c5155q);
            c5318y3 = (C5318Y) interfaceC5122Z9.getValue();
            if (c5318y3 != null) {
            }
            c5318y3 = c5318y2;
            if (c5318y3 != null) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(list, list2, interfaceC5042c, i8, 8);
        }
    }

    /* renamed from: f */
    public static final void m6799f(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5816U c5816u, C5155q c5155q, int i8) {
        int i9;
        C5816U c5816u2;
        InterfaceC5040a interfaceC5040a3;
        InterfaceC5040a interfaceC5040a4;
        C5816U c5816u3;
        AbstractC5444k.m9028h(interfaceC5040a, "onFinished");
        AbstractC5444k.m9028h(interfaceC5040a2, "onCancel");
        c5155q.m8509a0(-1592622393);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if (((i9 | 128) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5816u3 = c5816u;
            interfaceC5040a3 = interfaceC5040a2;
            interfaceC5040a4 = interfaceC5040a;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                c5155q.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C5816U.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                c5155q.m8536q(false);
                c5816u2 = (C5816U) m7883a0;
            } else {
                c5155q.m8500S();
                c5816u2 = c5816u;
            }
            c5155q.m8537r();
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC5122Z m4118n = AbstractC1965l.m4118n(c5816u2.f22955c, c5155q);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c5816u2) | c5155q.m8524i(context);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8524i || m8497O == obj) {
                m8497O = new C5799C(c5816u2, context, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, c0900b);
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = c5155q.m8524i(c5816u2);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == obj) {
                m8497O2 = new C5797A(c5816u2, interfaceC5040a2, 0);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O2, c5155q, 0, 1);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(-1633490746);
            boolean m8524i3 = c5155q.m8524i(c5816u2);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i3 || m8497O3 == obj) {
                m8497O3 = new C4088L(c5816u2, 1, interfaceC5040a2);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            C5816U c5816u4 = c5816u2;
            interfaceC5040a3 = interfaceC5040a2;
            interfaceC5040a4 = interfaceC5040a;
            AbstractC4358f3.m7462a(AbstractC6097a.m10269b(fillElement, (InterfaceC5042c) m8497O3), null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1844797940, new C5354h1(c5816u4, interfaceC5040a2, interfaceC5040a, context, m4118n, 1), c5155q), c5155q, 12582912, 122);
            c5816u3 = c5816u4;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(interfaceC5040a4, interfaceC5040a3, c5816u3, i8);
        }
    }

    /* renamed from: g */
    public static final Integer m6800g(EnumC2892f2 enumC2892f2, int i8) {
        AbstractC5444k.m9028h(enumC2892f2, "accent");
        int ordinal = enumC2892f2.ordinal();
        if (ordinal == 1 || ordinal == 2) {
            return null;
        }
        if (ordinal == 3) {
            return Integer.valueOf((-16777216) | i8);
        }
        Long l8 = enumC2892f2.f10407o;
        if (l8 != null) {
            return Integer.valueOf((int) l8.longValue());
        }
        return null;
    }

    /* renamed from: h */
    public static final C11849f m6801h(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        if (obj instanceof C11849f) {
            return (C11849f) obj;
        }
        return null;
    }

    /* renamed from: i */
    public static final Double m6802i(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E == null) {
            return null;
        }
        C11557A c11557a = AbstractC11858o.f50173a;
        return AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
    }

    /* renamed from: j */
    public static final Integer m6803j(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19051h(abstractC11841E);
        }
        return null;
    }

    /* renamed from: k */
    public static final Typeface m6804k(C4876y c4876y, Context context) {
        Typeface m15861b = AbstractC9563k.m15861b(context, c4876y.f19482a);
        AbstractC5444k.m9025e(m15861b);
        return m15861b;
    }

    /* renamed from: l */
    public static final long m6805l() {
        return System.currentTimeMillis() / 1000;
    }

    /* renamed from: m */
    public static final C11869z m6806m(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        if (obj instanceof C11869z) {
            return (C11869z) obj;
        }
        return null;
    }

    /* renamed from: n */
    public static final String m6807n(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: o */
    public static final C4974f m6808o(HomeCollections homeCollections) {
        return new C4974f(homeCollections.getSpotlight(), homeCollections.getNewest(), homeCollections.getPopular(), homeCollections.getMovies(), homeCollections.getTopRated(), homeCollections.getUpcoming());
    }

    /* renamed from: p */
    public static final String m6809p(EnumC2893g enumC2893g, String str, String str2) {
        AbstractC5444k.m9028h(enumC2893g, "source");
        int ordinal = enumC2893g.ordinal();
        if (ordinal == 0) {
            return null;
        }
        if (ordinal == 1) {
            return str;
        }
        if (ordinal == 2) {
            return str2;
        }
        throw new C0907f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (java.lang.Integer.parseInt(r3) >= 9) goto L10;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1963j m6810q() {
        String property = System.getProperty("java.specification.version", "unknown");
        try {
            AbstractC5444k.m9027g(property, "jvmVersion");
        } catch (NumberFormatException unused) {
        }
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
            Method method = cls.getMethod("put", SSLSocket.class, cls2);
            Method method2 = cls.getMethod("get", SSLSocket.class);
            Method method3 = cls.getMethod("remove", SSLSocket.class);
            AbstractC5444k.m9027g(method, "putMethod");
            AbstractC5444k.m9027g(method2, "getMethod");
            AbstractC5444k.m9027g(method3, "removeMethod");
            AbstractC5444k.m9027g(cls3, "clientProviderClass");
            AbstractC5444k.m9027g(cls4, "serverProviderClass");
            return new C1963j(method, method2, method3, cls3, cls4);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            return null;
        }
    }

    /* renamed from: r */
    public static final LinkedHashMap m6811r(ArrayList arrayList) {
        String str = C3565A.f12929n;
        C3565A m5111q = C2792A.m5111q("/");
        C0911j[] c0911jArr = {new C0911j(m5111q, new C3710f(m5111q, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(1));
        AbstractC1125G.m2231j0(linkedHashMap, c0911jArr);
        for (C3710f c3710f : AbstractC1147p.m2324j1(arrayList, new C0331a(10))) {
            if (((C3710f) linkedHashMap.put(c3710f.f13445a, c3710f)) == null) {
                while (true) {
                    C3565A c3565a = c3710f.f13445a;
                    C3565A m6550b = c3565a.m6550b();
                    if (m6550b != null) {
                        C3710f c3710f2 = (C3710f) linkedHashMap.get(m6550b);
                        if (c3710f2 != null) {
                            c3710f2.f13461q.add(c3565a);
                            break;
                        }
                        C3710f c3710f3 = new C3710f(m6550b, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                        linkedHashMap.put(m6550b, c3710f3);
                        c3710f3.f13461q.add(c3565a);
                        c3710f = c3710f3;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: s */
    public static final ArrayList m6812s(int i8, int i9, int i10, String str) {
        AbstractC5444k.m9028h(str, "token");
        C6434f c6434f = new C6434f(1, i8, 1);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
        C6433e it = c6434f.iterator();
        while (it.f25940o) {
            int mo2221a = it.mo2221a();
            arrayList.add(new C2096H4(m6813t(i9, str + mo2221a), mo2221a - 1, m6813t(i10, str + mo2221a + "d")));
        }
        return arrayList;
    }

    /* renamed from: t */
    public static final String m6813t(int i8, String str) {
        AbstractC5444k.m9028h(str, "value");
        int length = str.length();
        int i9 = -2128831035;
        for (int i10 = 0; i10 < length; i10++) {
            int charAt = i9 ^ str.charAt(i10);
            i9 = charAt + (charAt << 1) + (charAt << 4) + (charAt << 7) + (charAt << 8) + (charAt << 24);
        }
        StringBuilder sb = new StringBuilder(i8 + 8);
        while (sb.length() < i8) {
            int i11 = (i9 << 13) ^ i9;
            int i12 = i11 ^ (i11 >>> 17);
            i9 = (i12 << 5) ^ i12;
            sb.append(AbstractC7049p.m12361j1(8, AbstractC3487a.m6337i0(i9, 16)));
        }
        String substring = sb.substring(0, i8);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: u */
    public static Map m6814u(InterfaceC1121C interfaceC1121C) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator mo1051f = interfaceC1121C.mo1051f();
        while (mo1051f.hasNext()) {
            Object mo1050b = interfaceC1121C.mo1050b(mo1051f.next());
            Object obj = linkedHashMap.get(mo1050b);
            if (obj == null && !linkedHashMap.containsKey(mo1050b)) {
                obj = new C5455v();
            }
            C5455v c5455v = (C5455v) obj;
            c5455v.f22111m++;
            linkedHashMap.put(mo1050b, c5455v);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            AbstractC5444k.m9026f(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            if ((entry instanceof InterfaceC5668a) && !(entry instanceof InterfaceC5671d)) {
                AbstractC5433A.m9012f(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((C5455v) entry.getValue()).f22111m));
        }
        return AbstractC5433A.m9009c(linkedHashMap);
    }

    /* renamed from: v */
    public static String m6815v(C6140g c6140g) {
        StringBuilder sb = new StringBuilder(c6140g.size());
        for (int i8 = 0; i8 < c6140g.size(); i8++) {
            byte mo10418a = c6140g.mo10418a(i8);
            if (mo10418a == 34) {
                sb.append("\\\"");
            } else if (mo10418a == 39) {
                sb.append("\\'");
            } else if (mo10418a != 92) {
                switch (mo10418a) {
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
                        if (mo10418a < 32 || mo10418a > 126) {
                            sb.append('\\');
                            sb.append((char) (((mo10418a >>> 6) & 3) + 48));
                            sb.append((char) (((mo10418a >>> 3) & 7) + 48));
                            sb.append((char) ((mo10418a & 7) + 48));
                            break;
                        } else {
                            sb.append((char) mo10418a);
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

    /* renamed from: w */
    public static InvocationHandler m6816w() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* renamed from: x */
    public static final C11428g m6817x() {
        C11428g c11428g = f13262c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ChevronLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(15.41f, 7.41f));
        arrayList.add(new C11435n(14.0f, 6.0f));
        arrayList.add(new C11443v(-6.0f, 6.0f));
        arrayList.add(new C11443v(6.0f, 6.0f));
        arrayList.add(new C11443v(1.41f, -1.41f));
        arrayList.add(new C11435n(10.83f, 12.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f13262c = m18651b;
        return m18651b;
    }

    /* renamed from: y */
    public static final C11428g m6818y() {
        C11428g c11428g = f13263d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 17.25f);
        c5144k0.m8420x(21.0f);
        c5144k0.m8410n(3.75f);
        c5144k0.m8411o(17.81f, 9.94f);
        c5144k0.m8412p(-3.75f, -3.75f);
        c5144k0.m8411o(3.0f, 17.25f);
        c5144k0.m8405i();
        c5144k0.m8413q(20.71f, 7.04f);
        c5144k0.m8407k(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        c5144k0.m8412p(-2.34f, -2.34f);
        c5144k0.m8407k(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        c5144k0.m8412p(-1.83f, 1.83f);
        c5144k0.m8412p(3.75f, 3.75f);
        c5144k0.m8412p(1.83f, -1.83f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f13263d = m18651b;
        return m18651b;
    }

    /* renamed from: z */
    public static final String m6819z(int i8) {
        AbstractC3487a.m6356w(16);
        String num = Integer.toString(i8, 16);
        AbstractC5444k.m9027g(num, "toString(...)");
        return "0x".concat(num);
    }
}
