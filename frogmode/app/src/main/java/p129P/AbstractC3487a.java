package p129P;

import android.app.Activity;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import androidx.lifecycle.InterfaceC6230w;
import java.io.Reader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p008B.C0247o0;
import p013B4.C0339a;
import p028D1.C0543o;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0814Q;
import p039E4.C0844k0;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0921t;
import p041E6.C0923v;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p055G2.AbstractC1226k;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.AbstractC2209P5;
import p091K4.C2461i;
import p091K4.C2503l;
import p091K4.C2679x7;
import p093K6.C2720g;
import p100L4.C2792A;
import p100L4.C2880c2;
import p109M4.C3036d;
import p117N4.C3173d;
import p129P.AbstractC3487a;
import p133P4.C3510a;
import p133P4.C3511b;
import p133P4.C3514e;
import p137Q0.AbstractC3610F;
import p137Q0.AbstractC3641v;
import p137Q0.C3608D;
import p137Q0.C3609E;
import p137Q0.C3617M;
import p137Q0.C3640u;
import p141Q4.AbstractC3676Q;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3868c0;
import p150R4.C3873d0;
import p150R4.C3883f0;
import p150R4.C3941q3;
import p150R4.C3945r2;
import p150R4.C3946r3;
import p150R4.C3951s3;
import p150R4.C3956t3;
import p150R4.C3966v3;
import p150R4.C3971w3;
import p150R4.C3981y3;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p162T.AbstractC4239F0;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4425t0;
import p162T.C4224C0;
import p162T.C4370i0;
import p166T3.ThreadFactoryC4501b;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4860i;
import p180V0.C4852a;
import p180V0.C4861j;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.C4872u;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p197X.C5580E;
import p198X0.AbstractC5610d;
import p198X0.C5608b;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p235b1.C6299a;
import p235b1.C6303e;
import p235b1.C6308j;
import p235b1.C6312n;
import p235b1.C6313o;
import p235b1.C6314p;
import p235b1.InterfaceC6311m;
import p241b7.C6429a;
import p241b7.C6432d;
import p241b7.C6434f;
import p241b7.InterfaceC6430b;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6463r;
import p244c1.C6448c;
import p244c1.C6450e;
import p244c1.EnumC6458m;
import p247c4.C6503l;
import p247c4.C6510s;
import p251d.InterfaceC6788L;
import p259d7.C6903n;
import p260e.AbstractC6921i;
import p260e.C6925m;
import p260e.C6926n;
import p260e.C6927o;
import p261e0.AbstractC6929b;
import p268f0.AbstractC7071m;
import p268f0.C7066h;
import p268f0.C7067i;
import p268f0.InterfaceC7069k;
import p278g1.C7388o;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10525d0;
import p359p0.C10548x;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p407v.AbstractC11365d;
import p407v.C11363c;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11436o;
import p408v0.C11443v;
import p442z0.AbstractC12295c;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: P.a */
/* loaded from: classes.dex */
public abstract class AbstractC3487a {

    /* renamed from: a */
    public static C11428g f12660a;

    /* renamed from: b */
    public static C11428g f12661b;

    /* renamed from: c */
    public static C11428g f12662c;

    /* renamed from: d */
    public static C11428g f12663d;

    /* renamed from: A */
    public static int m6297A(int i8, int i9) {
        return i8 < i9 ? i9 : i8;
    }

    /* renamed from: B */
    public static Comparable m6298B(C6450e c6450e, Comparable comparable) {
        AbstractC5444k.m9028h(comparable, "minimumValue");
        return c6450e.compareTo(comparable) < 0 ? comparable : c6450e;
    }

    /* renamed from: C */
    public static double m6299C(double d8, double d9, double d10) {
        if (d9 <= d10) {
            return d8 < d9 ? d9 : d8 > d10 ? d10 : d8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d10 + " is less than minimum " + d9 + '.');
    }

    /* renamed from: D */
    public static float m6300D(float f8, float f9, float f10) {
        if (f9 <= f10) {
            return f8 < f9 ? f9 : f8 > f10 ? f10 : f8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f10 + " is less than minimum " + f9 + '.');
    }

    /* renamed from: E */
    public static int m6301E(int i8, int i9, int i10) {
        if (i9 <= i10) {
            return i8 < i9 ? i9 : i8 > i10 ? i10 : i8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i10 + " is less than minimum " + i9 + '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public static int m6302F(int i8, C6434f c6434f) {
        if (c6434f instanceof InterfaceC6430b) {
            return ((Number) m6304H(Integer.valueOf(i8), (InterfaceC6430b) c6434f)).intValue();
        }
        if (c6434f.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + c6434f + '.');
        }
        int i9 = c6434f.f25935m;
        if (i8 < Integer.valueOf(i9).intValue()) {
            return Integer.valueOf(i9).intValue();
        }
        int i10 = c6434f.f25936n;
        return i8 > Integer.valueOf(i10).intValue() ? Integer.valueOf(i10).intValue() : i8;
    }

    /* renamed from: G */
    public static long m6303G(long j8, long j9, long j10) {
        if (j9 <= j10) {
            return j8 < j9 ? j9 : j8 > j10 ? j10 : j8;
        }
        StringBuilder m8449t = AbstractC5147m.m8449t(j10, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        m8449t.append(j9);
        m8449t.append('.');
        throw new IllegalArgumentException(m8449t.toString());
    }

    /* renamed from: H */
    public static Comparable m6304H(Comparable comparable, InterfaceC6430b interfaceC6430b) {
        C6429a c6429a = (C6429a) interfaceC6430b;
        if (!c6429a.m11003c()) {
            return (!c6429a.m11004d(comparable, c6429a.m11002b()) || c6429a.m11004d(c6429a.m11002b(), comparable)) ? (!c6429a.m11004d(c6429a.m11001a(), comparable) || c6429a.m11004d(comparable, c6429a.m11001a())) ? comparable : c6429a.m11001a() : c6429a.m11002b();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC6430b + '.');
    }

    /* renamed from: I */
    public static Comparable m6305I(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        if (comparable2 == null || comparable3 == null) {
            if (comparable2 != null && comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable3 != null && comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        } else {
            if (comparable2.compareTo(comparable3) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + comparable3 + " is less than minimum " + comparable2 + '.');
            }
            if (comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        }
        return comparable;
    }

    /* renamed from: J */
    public static final C4861j m6306J(Context context) {
        return new C4861j(new C0543o(context, 1), new C4852a(Build.VERSION.SDK_INT >= 31 ? C4872u.f19478a.m8033a(context) : 0));
    }

    /* renamed from: L */
    public static final boolean m6307L(char c6, char c8, boolean z8) {
        if (c6 == c8) {
            return true;
        }
        if (!z8) {
            return false;
        }
        char upperCase = Character.toUpperCase(c6);
        char upperCase2 = Character.toUpperCase(c8);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* renamed from: M */
    public static final Activity m6308M(Context context) {
        AbstractC5444k.m9028h(context, "<this>");
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
            AbstractC5444k.m9027g(context, "getBaseContext(...)");
        }
        return (Activity) context;
    }

    /* renamed from: N */
    public static final C6503l m6309N(C6510s c6510s) {
        AbstractC5444k.m9028h(c6510s, "<this>");
        return new C6503l(c6510s.f26274a, c6510s.f26293t);
    }

    /* renamed from: O */
    public static final C11428g m6310O() {
        C11428g c11428g = f12660a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(5.0f, 20.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8420x(20.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 9.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8420x(3.0f);
        c5144k0.m8409m(9.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8412p(7.0f, 7.0f);
        c5144k0.m8411o(19.0f, 9.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12660a = m18651b;
        return m18651b;
    }

    /* renamed from: P */
    public static final C11428g m6311P() {
        C11428g c11428g = f12661b;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.GridView", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 3.0f);
        c5144k0.m8421y(8.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8411o(11.0f, 3.0f);
        c5144k0.m8411o(3.0f, 3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(9.0f, 9.0f);
        c5144k0.m8411o(5.0f, 9.0f);
        c5144k0.m8411o(5.0f, 5.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 13.0f);
        c5144k0.m8421y(8.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8421y(-8.0f);
        c5144k0.m8411o(3.0f, 13.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(9.0f, 19.0f);
        c5144k0.m8411o(5.0f, 19.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 3.0f);
        c5144k0.m8421y(8.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8411o(21.0f, 3.0f);
        c5144k0.m8410n(-8.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 9.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8411o(15.0f, 5.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 13.0f);
        c5144k0.m8421y(8.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8421y(-8.0f);
        c5144k0.m8410n(-8.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 19.0f, 19.0f, -4.0f, -4.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 1, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12661b = m18651b;
        return m18651b;
    }

    /* renamed from: Q */
    public static final C11428g m6312Q() {
        C11428g c11428g = f12662c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(8.0f, 5.0f));
        arrayList.add(new C11411A(14.0f));
        arrayList.add(new C11443v(11.0f, -7.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12662c = m18651b;
        return m18651b;
    }

    /* renamed from: R */
    public static final C11428g m6313R() {
        C11428g c11428g = f12663d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(19.14f, 12.94f);
        m504e.m8407k(0.04f, -0.3f, 0.06f, -0.61f, 0.06f, -0.94f);
        m504e.m8407k(0.0f, -0.32f, -0.02f, -0.64f, -0.07f, -0.94f);
        m504e.m8412p(2.03f, -1.58f);
        m504e.m8407k(0.18f, -0.14f, 0.23f, -0.41f, 0.12f, -0.61f);
        m504e.m8412p(-1.92f, -3.32f);
        m504e.m8407k(-0.12f, -0.22f, -0.37f, -0.29f, -0.59f, -0.22f);
        m504e.m8412p(-2.39f, 0.96f);
        m504e.m8407k(-0.5f, -0.38f, -1.03f, -0.7f, -1.62f, -0.94f);
        m504e.m8411o(14.4f, 2.81f);
        m504e.m8407k(-0.04f, -0.24f, -0.24f, -0.41f, -0.48f, -0.41f);
        m504e.m8410n(-3.84f);
        m504e.m8407k(-0.24f, 0.0f, -0.43f, 0.17f, -0.47f, 0.41f);
        m504e.m8411o(9.25f, 5.35f);
        m504e.m8406j(8.66f, 5.59f, 8.12f, 5.92f, 7.63f, 6.29f);
        m504e.m8411o(5.24f, 5.33f);
        m504e.m8407k(-0.22f, -0.08f, -0.47f, 0.0f, -0.59f, 0.22f);
        m504e.m8411o(2.74f, 8.87f);
        m504e.m8406j(2.62f, 9.08f, 2.66f, 9.34f, 2.86f, 9.48f);
        m504e.m8412p(2.03f, 1.58f);
        m504e.m8406j(4.84f, 11.36f, 4.8f, 11.69f, 4.8f, 12.0f);
        m504e.m8415s(0.02f, 0.64f, 0.07f, 0.94f);
        m504e.m8412p(-2.03f, 1.58f);
        m504e.m8407k(-0.18f, 0.14f, -0.23f, 0.41f, -0.12f, 0.61f);
        m504e.m8412p(1.92f, 3.32f);
        m504e.m8407k(0.12f, 0.22f, 0.37f, 0.29f, 0.59f, 0.22f);
        m504e.m8412p(2.39f, -0.96f);
        m504e.m8407k(0.5f, 0.38f, 1.03f, 0.7f, 1.62f, 0.94f);
        m504e.m8412p(0.36f, 2.54f);
        m504e.m8407k(0.05f, 0.24f, 0.24f, 0.41f, 0.48f, 0.41f);
        m504e.m8410n(3.84f);
        m504e.m8407k(0.24f, 0.0f, 0.44f, -0.17f, 0.47f, -0.41f);
        m504e.m8412p(0.36f, -2.54f);
        m504e.m8407k(0.59f, -0.24f, 1.13f, -0.56f, 1.62f, -0.94f);
        m504e.m8412p(2.39f, 0.96f);
        m504e.m8407k(0.22f, 0.08f, 0.47f, 0.0f, 0.59f, -0.22f);
        m504e.m8412p(1.92f, -3.32f);
        m504e.m8407k(0.12f, -0.22f, 0.07f, -0.47f, -0.12f, -0.61f);
        m504e.m8411o(19.14f, 12.94f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 15.6f);
        m504e.m8407k(-1.98f, 0.0f, -3.6f, -1.62f, -3.6f, -3.6f);
        m504e.m8415s(1.62f, -3.6f, 3.6f, -3.6f);
        m504e.m8415s(3.6f, 1.62f, 3.6f, 3.6f);
        m504e.m8414r(13.98f, 15.6f, 12.0f, 15.6f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12663d = m18651b;
        return m18651b;
    }

    /* renamed from: T */
    public static boolean m6314T(byte b8) {
        return b8 > -65;
    }

    /* renamed from: U */
    public static boolean m6315U(char c6) {
        return Character.isWhitespace(c6) || Character.isSpaceChar(c6);
    }

    /* renamed from: V */
    public static C6903n m6316V(InterfaceC5044e interfaceC5044e) {
        C6903n c6903n = new C6903n();
        c6903n.m12196c(AbstractC4759u.m7902y(c6903n, c6903n, interfaceC5044e));
        return c6903n;
    }

    /* renamed from: X */
    public static int m6317X(C6434f c6434f) {
        C5850c c5850c = AbstractC5851d.f23061m;
        AbstractC5444k.m9028h(c6434f, "<this>");
        try {
            return AbstractC4002a.m7182x(c6434f);
        } catch (IllegalArgumentException e3) {
            throw new NoSuchElementException(e3.getMessage());
        }
    }

    /* renamed from: Y */
    public static final String m6318Y(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        AbstractC5444k.m9027g(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    /* renamed from: Z */
    public static final Set m6319Z(C5155q c5155q) {
        c5155q.m8506Y(1671481717);
        InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10261i2, c5155q);
        Set set = (Set) m8606z.getValue();
        c5155q.m8506Y(5004770);
        boolean m8520g = c5155q.m8520g(set);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            Set set2 = (Set) m8606z.getValue();
            AbstractC5444k.m9028h(set2, "hidden");
            m8497O = new C3945r2(set2);
            c5155q.m8525i0(m8497O);
        }
        Set set3 = ((C3945r2) m8497O).f14456a;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return set3;
    }

    /* renamed from: a */
    public static final void m6320a(C2461i c2461i, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        c5155q.m8509a0(2121868251);
        int i9 = (c5155q.m8520g(c2461i) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(3), AbstractC6929b.m12224b(1535297650, new C3514e(interfaceC5040a, c2461i, interfaceC5042c, 1), c5155q), c5155q, ((i9 >> 6) & 14) | 432, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d((Object) c2461i, interfaceC5042c, interfaceC5040a, i8, 1);
        }
    }

    /* renamed from: a0 */
    public static final C7066h m6321a0(C5155q c5155q) {
        c5155q.m8506Y(-796080049);
        C7066h c7066h = (C7066h) AbstractC3489c.m6472m0(new Object[0], C7066h.f28423d, C7067i.f28427o, c5155q, 3072, 4);
        c7066h.f28426c = (InterfaceC7069k) c5155q.m8530l(AbstractC7071m.f28433a);
        c5155q.m8536q(false);
        return c7066h;
    }

    /* renamed from: b */
    public static final void m6322b(int i8, C5155q c5155q) {
        c5155q.m8509a0(809537933);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C2461i c2461i = (C2461i) AbstractC5157r.m8606z(C2503l.f9046e, c5155q).getValue();
            if (c2461i != null) {
                c5155q.m8506Y(5004770);
                boolean m8520g = c5155q.m8520g(c2461i);
                Object m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (m8520g || m8497O == obj) {
                    m8497O = new C2679x7(3, c2461i);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                boolean m8520g2 = c5155q.m8520g(c2461i);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj) {
                    m8497O2 = new C0339a(2, c2461i);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                m6320a(c2461i, interfaceC5042c, (InterfaceC5040a) m8497O2, c5155q, 0);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2720g(i8, 1);
        }
    }

    /* renamed from: b0 */
    public static final C3617M m6323b0(C3617M c3617m, EnumC6458m enumC6458m) {
        C3608D c3608d = c3617m.f13123a;
        InterfaceC6311m interfaceC6311m = AbstractC3610F.f13092d;
        InterfaceC6311m mo10874d = c3608d.f13072a.mo10874d(C3609E.f13088n);
        long j8 = c3608d.f13073b;
        if (AbstractC3488b.m6375P(j8)) {
            j8 = AbstractC3610F.f13089a;
        }
        long j9 = j8;
        C4871t c4871t = c3608d.f13074c;
        if (c4871t == null) {
            c4871t = C4871t.f19472s;
        }
        C4871t c4871t2 = c4871t;
        C4867p c4867p = c3608d.f13075d;
        C4867p c4867p2 = new C4867p(c4867p != null ? c4867p.f19464a : 0);
        C4868q c4868q = c3608d.f13076e;
        C4868q c4868q2 = new C4868q(c4868q != null ? c4868q.f19465a : 1);
        AbstractC4860i abstractC4860i = c3608d.f13077f;
        if (abstractC4860i == null) {
            abstractC4860i = AbstractC4860i.f19447m;
        }
        AbstractC4860i abstractC4860i2 = abstractC4860i;
        String str = c3608d.f13078g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j10 = c3608d.f13079h;
        if (AbstractC3488b.m6375P(j10)) {
            j10 = AbstractC3610F.f13090b;
        }
        long j11 = j10;
        C6299a c6299a = c3608d.f13080i;
        C6299a c6299a2 = new C6299a(c6299a != null ? c6299a.f25474a : 0.0f);
        C6312n c6312n = c3608d.f13081j;
        if (c6312n == null) {
            c6312n = C6312n.f25497c;
        }
        C6312n c6312n2 = c6312n;
        C5608b c5608b = c3608d.f13082k;
        if (c5608b == null) {
            C5608b c5608b2 = C5608b.f22428o;
            c5608b = AbstractC5610d.f22431a.mo9000z();
        }
        C5608b c5608b3 = c5608b;
        long j12 = c3608d.f13083l;
        if (j12 == 16) {
            j12 = AbstractC3610F.f13091c;
        }
        long j13 = j12;
        C6308j c6308j = c3608d.f13084m;
        if (c6308j == null) {
            c6308j = C6308j.f25491b;
        }
        C6308j c6308j2 = c6308j;
        C10519a0 c10519a0 = c3608d.f13085n;
        if (c10519a0 == null) {
            c10519a0 = C10519a0.f44660d;
        }
        C10519a0 c10519a02 = c10519a0;
        AbstractC10743e abstractC10743e = c3608d.f13087p;
        if (abstractC10743e == null) {
            abstractC10743e = C10745g.f45705a;
        }
        C3608D c3608d2 = new C3608D(mo10874d, j9, c4871t2, c4867p2, c4868q2, abstractC4860i2, str2, j11, c6299a2, c6312n2, c5608b3, j13, c6308j2, c10519a02, c3608d.f13086o, abstractC10743e);
        int i8 = AbstractC3641v.f13205b;
        C3640u c3640u = c3617m.f13124b;
        int i9 = c3640u.f13195a;
        int i10 = 5;
        if (i9 == Integer.MIN_VALUE) {
            i9 = 5;
        }
        int i11 = c3640u.f13196b;
        if (i11 == 3) {
            int ordinal = enumC6458m.ordinal();
            if (ordinal == 0) {
                i10 = 4;
            } else if (ordinal != 1) {
                throw new C0907f();
            }
        } else if (i11 == Integer.MIN_VALUE) {
            int ordinal2 = enumC6458m.ordinal();
            if (ordinal2 == 0) {
                i10 = 1;
            } else {
                if (ordinal2 != 1) {
                    throw new C0907f();
                }
                i10 = 2;
            }
        } else {
            i10 = i11;
        }
        long j14 = c3640u.f13197c;
        if (AbstractC3488b.m6375P(j14)) {
            j14 = AbstractC3641v.f13204a;
        }
        C6313o c6313o = c3640u.f13198d;
        if (c6313o == null) {
            c6313o = C6313o.f25500c;
        }
        int i12 = c3640u.f13201g;
        if (i12 == 0) {
            i12 = C6303e.f25479b;
        }
        int i13 = i12;
        int i14 = c3640u.f13202h;
        int i15 = i14 == Integer.MIN_VALUE ? 1 : i14;
        C6314p c6314p = c3640u.f13203i;
        if (c6314p == null) {
            c6314p = C6314p.f25503c;
        }
        return new C3617M(c3608d2, new C3640u(i9, i10, j14, c6313o, c3640u.f13199e, c3640u.f13200f, i13, i15, c6314p), c3617m.f13125c);
    }

    /* renamed from: c */
    public static final void m6324c(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        InterfaceC7738q interfaceC7738q2;
        Object c3873d0;
        boolean z9;
        C11363c c11363c;
        int i9 = 0;
        AbstractC5444k.m9028h(interfaceC5040a, "onFinished");
        c5155q.m8509a0(304529636);
        int i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8 | 48 | (c5155q.m8522h(z8) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = C7735n.f31624m;
            boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC11365d.m18570a(0.0f);
                c5155q.m8525i0(m8497O);
            }
            C11363c c11363c2 = (C11363c) m8497O;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(m6847i);
            Boolean valueOf2 = Boolean.valueOf(z8);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = ((i10 & 896) == 256) | c5155q.m8524i(c11363c2) | c5155q.m8522h(m6847i) | c5155q.m8520g(m8571Z);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                z9 = m6847i;
                c11363c = c11363c2;
                c3873d0 = new C3873d0(c11363c, z8, z9, m8571Z, null);
                c5155q.m8525i0(c3873d0);
            } else {
                c3873d0 = m8497O2;
                z9 = m6847i;
                c11363c = c11363c2;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, valueOf2, (InterfaceC5044e) c3873d0, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(AbstractC10513V.m16895e(4279384869L)), new C10548x(AbstractC10513V.m16895e(4278655761L)), new C10548x(AbstractC10513V.m16895e(4278588172L))), 0L, 0.0f, 14);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10175a = AbstractC6065a.m10175a(AbstractC6079e.f24408c, (AbstractC10543s) m8497O3);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10175a);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a2);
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
            AbstractC3676Q.m6838b(AbstractC6929b.m12224b(-819708770, new C3883f0(z9, c11363c, i9), c5155q), c5155q, 6);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3868c0(interfaceC5040a, interfaceC7738q2, z8, i8);
        }
    }

    /* renamed from: c0 */
    public static C6432d m6325c0(C6434f c6434f) {
        AbstractC5444k.m9028h(c6434f, "<this>");
        return new C6432d(c6434f.f25936n, c6434f.f25935m, -c6434f.f25937o);
    }

    /* renamed from: d */
    public static final void m6326d(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str) {
        c5155q.m8509a0(966842731);
        int i9 = (c5155q.m8520g(str) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C3173d(26);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10256a = AbstractC6093a.m10256a(fillElement, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = ((i9 & 112) == 32) | c5155q.m8520g(m8571Z) | ((i9 & 14) == 4);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                m8497O2 = new C3510a(str, m8571Z, interfaceC5042c, 0);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C3173d(27);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            AbstractC6102a.m10280a(interfaceC5042c2, m10256a, (InterfaceC5042c) m507h, null, c5155q, 3072, 20);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3511b(str, interfaceC5042c, interfaceC5040a, i8);
        }
    }

    /* renamed from: d0 */
    public static final void m6327d0(C5580E c5580e, int i8, int i9) {
        int i10 = 1 << i8;
        int i11 = c5580e.f22383k;
        if ((i11 & i10) == 0) {
            c5580e.f22383k = i10 | i11;
            c5580e.f22379g[(c5580e.f22380h - c5580e.m9228o0().f22371a) + i8] = i9;
        } else {
            AbstractC5157r.m8585g0("Already pushed argument " + c5580e.m9228o0().mo9193b(i8));
            throw null;
        }
    }

    /* renamed from: e */
    public static C6448c m6328e() {
        return new C6448c(1.0f, 1.0f);
    }

    /* renamed from: e0 */
    public static final void m6329e0(C5580E c5580e, int i8, Object obj) {
        int i9 = 1 << i8;
        int i10 = c5580e.f22384l;
        if ((i10 & i9) == 0) {
            c5580e.f22384l = i9 | i10;
            c5580e.f22381i[(c5580e.f22382j - c5580e.m9228o0().f22372b) + i8] = obj;
        } else {
            AbstractC5157r.m8585g0("Already pushed argument " + c5580e.m9228o0().mo9194c(i8));
            throw null;
        }
    }

    /* renamed from: f */
    public static final void m6330f(boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, float f8, C5155q c5155q, int i8) {
        int i9;
        float f9;
        c5155q.m8509a0(-1486048905);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i10 = i9 | 3072;
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            f9 = f8;
        } else {
            float f10 = 18;
            c5155q.m8506Y(2131117011);
            if (interfaceC5040a == null) {
                m6338j(z8, f10, interfaceC7738q, 0L, c5155q, (i10 & 14) | ((i10 >> 6) & 112) | (i10 & 896), 8);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3951s3(z8, interfaceC5040a, interfaceC7738q, f10, i8, 0);
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(interfaceC7738q, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, (i10 >> 6) & 14, 4), false, m6858c.m6867i(c5155q), AbstractC6929b.m12224b(1718680916, new C3966v3(z8, f10, m6858c), c5155q), c5155q, ((i10 >> 3) & 14) | 196608, 20);
            f9 = f10;
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C3951s3(z8, interfaceC5040a, interfaceC7738q, f9, i8, 1);
        }
    }

    /* renamed from: f0 */
    public static C6432d m6331f0(int i8, C6434f c6434f) {
        AbstractC5444k.m9028h(c6434f, "<this>");
        boolean z8 = i8 > 0;
        Integer valueOf = Integer.valueOf(i8);
        if (z8) {
            if (c6434f.f25937o <= 0) {
                i8 = -i8;
            }
            return new C6432d(c6434f.f25935m, c6434f.f25936n, i8);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    /* renamed from: g */
    public static final long m6332g(int i8, int i9) {
        return (i9 & 4294967295L) | (i8 << 32);
    }

    /* renamed from: g0 */
    public static String m6333g0(char c6, Locale locale) {
        String valueOf = String.valueOf(c6);
        AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            String valueOf2 = String.valueOf(c6);
            AbstractC5444k.m9026f(valueOf2, "null cannot be cast to non-null type java.lang.String");
            String upperCase2 = valueOf2.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
            if (upperCase.equals(upperCase2)) {
                return String.valueOf(Character.toTitleCase(c6));
            }
        } else if (c6 != 329) {
            char charAt = upperCase.charAt(0);
            String substring = upperCase.substring(1);
            AbstractC5444k.m9027g(substring, "substring(...)");
            String lowerCase = substring.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            return charAt + lowerCase;
        }
        return upperCase;
    }

    /* renamed from: h */
    public static final void m6334h(float f8, int i8, int i9, long j8, C0854p0 c0854p0, C5155q c5155q, InterfaceC7738q interfaceC7738q, Integer num) {
        int i10;
        float f9;
        boolean z8;
        c5155q.m8509a0(1383922490);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8520g(num) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8520g(c0854p0) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            f9 = f8;
            i10 |= c5155q.m8514d(f9) ? 16384 : 8192;
        } else {
            f9 = f8;
        }
        if ((196608 & i9) == 0) {
            i10 |= c5155q.m8518f(j8) ? 131072 : 65536;
        }
        if ((74899 & i10) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0814Q c0814q = C0814Q.f2940a;
            List list = (List) AbstractC5157r.m8606z(C0814Q.m1869c(), c5155q).getValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C0844k0) it.next()).m1900a() == i8) {
                        z8 = true;
                        break;
                    }
                }
            }
            z8 = false;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6867i = m6858c.m6867i(c5155q);
            boolean z9 = z8;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(interfaceC7738q, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, (i10 >> 9) & 14, 4);
            c5155q.m8506Y(-1224400529);
            boolean m8522h = ((i10 & 896) == 256) | ((i10 & 14) == 4) | ((i10 & 112) == 32) | c5155q.m8522h(z9);
            Object m8497O = c5155q.m8497O();
            if (m8522h || m8497O == C5145l.f20694a) {
                m8497O = new C3956t3(i8, c0854p0, num, z9);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6867i, AbstractC6929b.m12224b(-593613481, new C3971w3(z9, m6858c, j8, f9), c5155q), c5155q, 196608, 20);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3941q3(i8, num, c0854p0, interfaceC7738q, f8, j8, i9);
        }
    }

    /* renamed from: h0 */
    public static final long m6335h0(long j8) {
        return AbstractC10102f.m16043J((int) (j8 >> 32), (int) (j8 & 4294967295L));
    }

    /* renamed from: i */
    public static final void m6336i(boolean z8, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        c5155q.m8509a0(-642000585);
        if ((((c5155q.m8522h(z8) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC5044e) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5044e, c5155q);
            c5155q.m8507Z(-723524056);
            c5155q.m8507Z(-3687241);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            c5155q.m8536q(false);
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q.m8536q(false);
            c5155q.m8507Z(-1071578902);
            Object m8497O2 = c5155q.m8497O();
            Object obj2 = m8497O2;
            if (m8497O2 == obj) {
                InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) m8571Z.getValue();
                C6925m c6925m = new C6925m(z8);
                c6925m.f27754d = c10207e;
                c6925m.f27755e = interfaceC5044e2;
                c5155q.m8525i0(c6925m);
                obj2 = c6925m;
            }
            C6925m c6925m2 = (C6925m) obj2;
            c5155q.m8536q(false);
            Object obj3 = (InterfaceC5044e) m8571Z.getValue();
            c5155q.m8507Z(-1071578713);
            boolean m8520g = c5155q.m8520g(obj3) | c5155q.m8520g(c10207e);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj) {
                c6925m2.f27755e = (InterfaceC5044e) m8571Z.getValue();
                c6925m2.f27754d = c10207e;
                c5155q.m8525i0(C0900B.f3255a);
            }
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8507Z(-1071578541);
            boolean m8520g2 = c5155q.m8520g(c6925m2) | c5155q.m8522h(z8);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g2 || m8497O4 == obj) {
                m8497O4 = new C6926n(c6925m2, z8, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, valueOf);
            InterfaceC6788L m12216a = AbstractC6921i.m12216a(c5155q);
            if (m12216a == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            Object mo3759a = m12216a.mo3759a();
            Object obj4 = (InterfaceC6230w) c5155q.m8530l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c5155q.m8507Z(-1071578150);
            boolean m8520g3 = c5155q.m8520g(mo3759a) | c5155q.m8520g(obj4) | c5155q.m8520g(c6925m2);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g3 || m8497O5 == obj) {
                m8497O5 = new C0247o0(mo3759a, obj4, c6925m2, 3);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8578d(obj4, mo3759a, (InterfaceC5042c) m8497O5, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6927o(i8, interfaceC5044e, z8);
        }
    }

    /* renamed from: i0 */
    public static final String m6337i0(int i8, int i9) {
        m6356w(i9);
        return AbstractC12295c.m19521P(i9, i8 & 4294967295L);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6338j(final boolean z8, final float f8, InterfaceC7738q interfaceC7738q, long j8, C5155q c5155q, final int i8, final int i9) {
        int i10;
        long m6347n0;
        final long j9;
        c5155q.m8509a0(-1660303526);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8514d(f8) ? 32 : 16;
        }
        int i11 = i9 & 4;
        if (i11 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= ((i9 & 8) == 0 && c5155q.m8518f(j8)) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            j9 = j8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                if (i11 != 0) {
                    interfaceC7738q = C7735n.f31624m;
                }
                if ((i9 & 8) != 0) {
                    i10 &= -7169;
                    m6347n0 = m6347n0(z8, c5155q);
                    c5155q.m8537r();
                    AbstractC4239F0.m7398b(!z8 ? AbstractC4587d.m7659u() : AbstractC4002a.m7179u(), !z8 ? "Mark episode not watched" : "Mark episode watched", AbstractC6079e.m10221l(interfaceC7738q, f8), m6347n0, c5155q, i10 & 7168, 0);
                    j9 = m6347n0;
                }
            } else {
                c5155q.m8500S();
                if ((i9 & 8) != 0) {
                    i10 &= -7169;
                }
            }
            m6347n0 = j8;
            c5155q.m8537r();
            if (!z8) {
            }
            AbstractC4239F0.m7398b(!z8 ? AbstractC4587d.m7659u() : AbstractC4002a.m7179u(), !z8 ? "Mark episode not watched" : "Mark episode watched", AbstractC6079e.m10221l(interfaceC7738q, f8), m6347n0, c5155q, i10 & 7168, 0);
            j9 = m6347n0;
        }
        final InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.u3
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    long j10 = j9;
                    AbstractC3487a.m6338j(z8, f8, interfaceC7738q2, j10, (C5155q) obj, m8587h0, i9);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: j0 */
    public static final C0921t m6339j0(String str) {
        int i8;
        m6356w(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char charAt = str.charAt(0);
        if (AbstractC5444k.m9029i(charAt, 48) < 0) {
            i8 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i8 = 0;
        }
        int i10 = 119304647;
        while (i8 < length) {
            int digit = Character.digit((int) str.charAt(i8), 10);
            if (digit < 0) {
                return null;
            }
            if (AbstractC4069E1.m7227m(i9, i10) > 0) {
                if (i10 != 119304647) {
                    return null;
                }
                i10 = AbstractC4069E1.m7226l();
                if (AbstractC4069E1.m7227m(i9, i10) > 0) {
                    return null;
                }
            }
            int i11 = i9 * 10;
            int i12 = digit + i11;
            if (AbstractC4069E1.m7227m(i12, i11) < 0) {
                return null;
            }
            i8++;
            i9 = i12;
        }
        return new C0921t(i9);
    }

    /* renamed from: k */
    public static final void m6340k(float f8, int i8, int i9, long j8, C0854p0 c0854p0, C5155q c5155q, InterfaceC7738q interfaceC7738q, Integer num) {
        int i10;
        Integer num2;
        float f9;
        long j9;
        int i11;
        Object c3946r3;
        boolean z8;
        float f10;
        long j10;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-2129437480);
        if ((i9 & 6) == 0) {
            i10 = (c5155q2.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            num2 = num;
            i10 |= c5155q2.m8520g(num2) ? 32 : 16;
        } else {
            num2 = num;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i12 = i10 | 3072;
        if ((i9 & 24576) == 0) {
            i12 = i10 | 11264;
        }
        if ((196608 & i9) == 0) {
            i12 |= c5155q2.m8520g(c0854p0) ? 131072 : 65536;
        }
        if ((74899 & i12) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            f10 = f8;
            j10 = j8;
        } else {
            c5155q2.m8502U();
            if ((i9 & 1) == 0 || c5155q2.m8485C()) {
                f9 = 20;
                j9 = ((C10548x) c5155q2.m8530l(AbstractC4425t0.f17068a)).f44723a;
                i11 = i12 & (-57345);
            } else {
                c5155q2.m8500S();
                f9 = f8;
                j9 = j8;
                i11 = i12 & (-57345);
            }
            c5155q2.m8537r();
            EnumC12436d.f52427n.getClass();
            if (C12387i.m19628b() != null && AbstractC2209P5.m4365g(i8)) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3941q3(i8, num2, interfaceC7738q, f9, j9, c0854p0, i9, 0);
                    return;
                }
                return;
            }
            EnumC12436d m19628b = C12387i.m19628b();
            c5155q2.m8506Y(-1984969999);
            if (m19628b == null) {
                if (c0854p0 != null) {
                    int i13 = i11 << 3;
                    long j11 = j9;
                    m6334h(f9, i8, (i11 & 126) | ((i11 >> 9) & 896) | (i13 & 7168) | (i13 & 57344), j11, c0854p0, c5155q2, interfaceC7738q, num);
                    c5155q2 = c5155q2;
                    j9 = j11;
                }
                c5155q2.m8536q(false);
                C5154p0 m8541v2 = c5155q2.m8541v();
                if (m8541v2 != null) {
                    m8541v2.f20721d = new C3941q3(i8, num, interfaceC7738q, f9, j9, c0854p0, i9, 1);
                    return;
                }
                return;
            }
            long j12 = j9;
            c5155q2.m8536q(false);
            boolean m9023c = AbstractC5444k.m9023c(((Map) AbstractC5157r.m8606z(C0812O.f2926n, c5155q2).getValue()).get(Integer.valueOf(i8)), "COMPLETED");
            Object m8497O = c5155q2.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q2.m8506Y(5004770);
            int i14 = i11 & 14;
            boolean z9 = i14 == 4;
            Object m8497O2 = c5155q2.m8497O();
            if (z9 || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            C4224C0 m6867i = m6858c.m6867i(c5155q2);
            boolean z10 = !((Boolean) interfaceC5122Z.getValue()).booleanValue();
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(interfaceC7738q, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q2, (i11 >> 6) & 14, 4);
            c5155q2.m8506Y(-1224400529);
            boolean m8520g = c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8522h(m9023c) | c5155q2.m8516e(m19628b.ordinal()) | (i14 == 4) | c5155q2.m8524i(c10207e) | ((i11 & 112) == 32) | c5155q2.m8524i(context);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g || m8497O3 == obj) {
                z8 = m9023c;
                c3946r3 = new C3946r3(z8, m19628b, i8, c10207e, interfaceC5122Z, num, context);
                c5155q2.m8525i0(c3946r3);
            } else {
                c3946r3 = m8497O3;
                z8 = m9023c;
            }
            c5155q2.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) c3946r3, m6856a, z10, m6867i, AbstractC6929b.m12224b(-723240843, new C3981y3(f9, m6858c, j12, z8, interfaceC5122Z), c5155q2), c5155q2, 196608, 16);
            f10 = f9;
            j10 = j12;
        }
        C5154p0 m8541v3 = c5155q.m8541v();
        if (m8541v3 != null) {
            m8541v3.f20721d = new C3941q3(i8, num, interfaceC7738q, f10, j10, c0854p0, i9, 2);
        }
    }

    /* renamed from: k0 */
    public static final C0923v m6341k0(String str) {
        int i8;
        long j8;
        AbstractC5444k.m9028h(str, "<this>");
        int i9 = 10;
        m6356w(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        char charAt = str.charAt(0);
        char c6 = 1;
        if (AbstractC5444k.m9029i(charAt, 48) >= 0) {
            i8 = 0;
        } else {
            if (length == 1 || charAt != '+') {
                return null;
            }
            i8 = 1;
        }
        long j9 = 10;
        long j10 = 0;
        long j11 = 512409557603043100L;
        while (i8 < length) {
            int digit = Character.digit((int) str.charAt(i8), i9);
            if (digit < 0) {
                return null;
            }
            int i10 = length;
            long j12 = j10 ^ Long.MIN_VALUE;
            int i11 = i8;
            if (Long.compare(j12, j11 ^ Long.MIN_VALUE) <= 0) {
                j8 = j9;
            } else {
                if (j11 != 512409557603043100L) {
                    return null;
                }
                if (j9 >= 0) {
                    long j13 = (Long.MAX_VALUE / j9) << c6;
                    j8 = j9;
                    j11 = j13 + ((((-1) - (j13 * j9)) ^ Long.MIN_VALUE) >= (j9 ^ Long.MIN_VALUE) ? 1 : 0);
                } else if (Long.MAX_VALUE < (j9 ^ Long.MIN_VALUE)) {
                    j8 = j9;
                    j11 = 0;
                } else {
                    j11 = 1;
                    j8 = j9;
                }
                if (Long.compare(j12, j11 ^ Long.MIN_VALUE) > 0) {
                    return null;
                }
            }
            long j14 = j10 * j8;
            long j15 = (digit & 4294967295L) + j14;
            if (Long.compare(j15 ^ Long.MIN_VALUE, j14 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i8 = i11 + 1;
            j10 = j15;
            length = i10;
            j9 = j8;
            i9 = 10;
            c6 = 1;
        }
        return new C0923v(j10);
    }

    /* renamed from: l */
    public static final void m6342l(int i8, List list) {
        int size = list.size();
        if (i8 < 0 || i8 >= size) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m510k(i8, size, "Index ", " is out of bounds. The list has ", " elements."));
        }
    }

    /* renamed from: l0 */
    public static final void m6343l0(int i8, double d8, boolean z8, String str, String str2, Integer num, ArrayList arrayList) {
        Set set;
        Set set2;
        Double m2310V0;
        AbstractC5444k.m9028h(str, "title");
        C0812O c0812o = C0812O.f2913a;
        C0812O.m1862s(i8, d8, !z8, str, str2, arrayList);
        if (!z8) {
            C0799B m1853i = C0812O.m1853i(i8);
            if (AbstractC4881d.m8114t((int) Math.max((m1853i == null || (set2 = m1853i.f2871k) == null || (m2310V0 = AbstractC1147p.m2310V0(set2)) == null) ? d8 : m2310V0.doubleValue(), d8), num)) {
                C0814Q.f2940a.m1877h(i8, str, str2, num);
            }
        }
        if (z8 || !C0812O.m1847c(i8)) {
            return;
        }
        C0799B m1853i2 = C0812O.m1853i(i8);
        Double m2310V02 = (m1853i2 == null || (set = m1853i2.f2871k) == null) ? null : AbstractC1147p.m2310V0(set);
        C0812O.m1851g(i8, (int) Math.max(m2310V02 != null ? m2310V02.doubleValue() : d8, d8), num);
    }

    /* renamed from: m */
    public static final void m6344m(int i8, int i9, List list) {
        int size = list.size();
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m510k(i8, i9, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i8 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m513n("fromIndex (", i8, ") is less than 0."));
        }
        if (i9 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i9 + ") is more than than the list size (" + size + ')');
    }

    /* renamed from: m0 */
    public static C6434f m6345m0(int i8, int i9) {
        if (i9 > Integer.MIN_VALUE) {
            return new C6434f(i8, i9 - 1, 1);
        }
        C6434f c6434f = C6434f.f25942p;
        return C6434f.f25942p;
    }

    /* renamed from: n */
    public static final ExecutorService m6346n(boolean z8) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC4501b(z8));
        AbstractC5444k.m9027g(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    /* renamed from: n0 */
    public static final long m6347n0(boolean z8, C5155q c5155q) {
        long m17061c;
        c5155q.m8506Y(467018764);
        if (z8) {
            c5155q.m8506Y(1557007213);
            m17061c = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(1557054705);
            m17061c = C10548x.m17061c(0.7f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s);
            c5155q.m8536q(false);
        }
        c5155q.m8536q(false);
        return m17061c;
    }

    /* renamed from: o */
    public static String m6348o(int i8, int i9, String str) {
        if (i8 < 0) {
            return AbstractC6453h.m11105y("%s (%s) must not be negative", str, Integer.valueOf(i8));
        }
        if (i9 >= 0) {
            return AbstractC6453h.m11105y("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i8), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "negative size: "));
    }

    /* renamed from: p */
    public static void m6349p(long j8, String str, boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC6453h.m11105y(str, Long.valueOf(j8)));
        }
    }

    /* renamed from: q */
    public static void m6350q(int i8, int i9) {
        String m11105y;
        if (i8 < 0 || i8 >= i9) {
            if (i8 < 0) {
                m11105y = AbstractC6453h.m11105y("%s (%s) must not be negative", "index", Integer.valueOf(i8));
            } else {
                if (i9 < 0) {
                    throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "negative size: "));
                }
                m11105y = AbstractC6453h.m11105y("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i8), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(m11105y);
        }
    }

    /* renamed from: r */
    public static final void m6351r(int i8, int i9) {
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
    }

    /* renamed from: s */
    public static void m6352s(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: t */
    public static void m6353t(int i8, int i9) {
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(m6348o(i8, i9, "index"));
        }
    }

    /* renamed from: u */
    public static final void m6354u(int i8, int i9) {
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
    }

    /* renamed from: v */
    public static void m6355v(int i8, int i9, int i10) {
        if (i8 < 0 || i9 < i8 || i9 > i10) {
            throw new IndexOutOfBoundsException((i8 < 0 || i8 > i10) ? m6348o(i8, i10, "start index") : (i9 < 0 || i9 > i10) ? m6348o(i9, i10, "end index") : AbstractC6453h.m11105y("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i8)));
        }
    }

    /* renamed from: w */
    public static void m6356w(int i8) {
        if (2 > i8 || i8 >= 37) {
            StringBuilder m16470x = AbstractC10303E.m16470x("radix ", i8, " was not in valid range ");
            m16470x.append(new C6434f(2, 36, 1));
            throw new IllegalArgumentException(m16470x.toString());
        }
    }

    /* renamed from: x */
    public static final void m6357x(int i8, int i9, int i10) {
        if (i8 < 0 || i9 > i10) {
            StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "fromIndex: ", ", toIndex: ", ", size: ");
            m517r.append(i10);
            throw new IndexOutOfBoundsException(m517r.toString());
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "fromIndex: ", " > toIndex: "));
        }
    }

    /* renamed from: y */
    public static void m6358y(String str, boolean z8) {
        if (!z8) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: z */
    public static final void m6359z(AutoCloseable autoCloseable, Throwable th) {
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    AbstractC0203L.m523x(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    AbstractC7972S3.m13597l(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (autoCloseable instanceof ExecutorService) {
                AbstractC1226k.m2567l((ExecutorService) autoCloseable);
                return;
            }
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            }
            if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
            } else if (autoCloseable instanceof DrmManagerClient) {
                ((DrmManagerClient) autoCloseable).release();
            } else {
                if (!(autoCloseable instanceof ContentProviderClient)) {
                    throw new IllegalArgumentException();
                }
                ((ContentProviderClient) autoCloseable).release();
            }
        }
    }

    /* renamed from: K */
    public abstract Intent mo3605K(Context context, Object obj);

    /* renamed from: S */
    public C5179E mo3606S(Context context, Object obj) {
        return null;
    }

    /* renamed from: W */
    public abstract Object mo3607W(Intent intent, int i8);
}
