package p282g5;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.concurrent.CancellationException;
import p041E6.C0907f;
import p100L4.C2880c2;
import p100L4.EnumC2869a;
import p100L4.EnumC2893g;
import p102L6.EnumC2975a;
import p109M4.C3016L;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p129P.AbstractC3489c;
import p141Q4.C3695s;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p239b5.C6365P;
import p244c1.AbstractC6453h;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p295i0.AbstractC7739r;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p357o7.C10363e;
import p359p0.C10532h;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.C10789p;
import p380r4.EnumC10774a;
import p389s4.EnumC10882d;
import p389s4.EnumC10885g;

/* renamed from: g5.g */
/* loaded from: classes3.dex */
public abstract class AbstractC7501g {

    /* renamed from: a */
    public static final C5115V0 f30946a = new C5115V0(new C6365P(5));

    /* renamed from: a */
    public static final void m13012a(C6928a c6928a, C5155q c5155q, int i8) {
        String str;
        InterfaceC5122Z interfaceC5122Z;
        c5155q.m8509a0(-826540352);
        int i9 = (c5155q.m8524i(c6928a) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10301p1, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10311r1, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C2880c2.f10331v1, c5155q);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10341x1, c5155q);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C2880c2.f10351z1, c5155q);
            int ordinal = ((EnumC2893g) m8606z.getValue()).ordinal();
            if (ordinal == 0) {
                str = null;
            } else if (ordinal == 1) {
                str = (String) m8606z2.getValue();
            } else {
                if (ordinal != 2) {
                    throw new C0907f();
                }
                str = (String) m8606z3.getValue();
            }
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
            Configuration configuration = (Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            EnumC2869a enumC2869a = (EnumC2869a) m8606z4.getValue();
            Boolean bool = (Boolean) m8606z5.getValue();
            bool.booleanValue();
            Object[] objArr = {str, enumC2869a, bool, Integer.valueOf(configuration.screenWidthDp), Integer.valueOf(configuration.screenHeightDp)};
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(str) | c5155q.m8524i(view) | c5155q.m8524i(context) | c5155q.m8520g(m8606z4) | c5155q.m8520g(m8606z5);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                interfaceC5122Z = interfaceC5122Z2;
                Object c7496b = new C7496b(str, view, context, interfaceC5122Z, m8606z4, m8606z5, null);
                c5155q.m8525i0(c7496b);
                m8497O2 = c7496b;
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O2, c5155q);
            AbstractC5157r.m8572a(f30946a.mo8381a((C7495a) interfaceC5122Z.getValue()), c6928a, c5155q, ((i9 << 3) & 112) | 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 7);
        }
    }

    /* renamed from: b */
    public static final InterfaceC7738q m13013b(InterfaceC7738q interfaceC7738q) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        return AbstractC7739r.m13358a(interfaceC7738q, C7498d.f30931m);
    }

    /* renamed from: c */
    public static final InterfaceC7738q m13014c(InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        AbstractC5444k.m9028h(interfaceC5040a, "alpha");
        AbstractC5444k.m9028h(interfaceC5042c, "brush");
        return AbstractC7739r.m13358a(interfaceC7738q, new C3016L(interfaceC5040a, 15, interfaceC5042c));
    }

    /* renamed from: e */
    public static final long m13016e(C5155q c5155q) {
        return c5155q.m8530l(f30946a) != null ? C10548x.f44720h : ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
    }

    /* renamed from: f */
    public static final void m13017f(InterfaceC10742d interfaceC10742d, C7495a c7495a, long j8, long j9) {
        if (((int) (j9 >> 32)) <= 0 || ((int) (j9 & 4294967295L)) <= 0) {
            return;
        }
        AbstractC10303E.m16452f(interfaceC10742d, c7495a.f30917a, 0L, AbstractC3489c.m6465j(-AbstractC5779a.m9570M(C10333c.m16533f(j8)), -AbstractC5779a.m9570M(C10333c.m16534g(j8))), j9, 0.0f, null, 1, 486);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0126, code lost:
    
        if (r3 != r6) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fd A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:11:0x0032, B:12:0x0129, B:18:0x004e, B:20:0x00f8, B:22:0x00fd, B:24:0x0103, B:26:0x0107, B:29:0x010e, B:32:0x0119, B:36:0x012c, B:56:0x00b5), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13018g(Context context, String str, long j8, float f8, boolean z8, AbstractC3097c abstractC3097c) {
        C7499e c7499e;
        Object obj;
        int i8;
        float min;
        String str2;
        boolean z9;
        int i9;
        int i10;
        int i11;
        float f9;
        C10789p c10789p;
        Drawable drawable;
        Bitmap m11079H;
        try {
            if (abstractC3097c instanceof C7499e) {
                c7499e = (C7499e) abstractC3097c;
                int i12 = c7499e.f30939w;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    c7499e.f30939w = i12 - Integer.MIN_VALUE;
                    obj = c7499e.f30938v;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c7499e.f30939w;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        Object systemService = context.getSystemService("activity");
                        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                        int i13 = (activityManager == null || !activityManager.isLowRamDevice()) ? 0 : 1;
                        int i14 = (int) (j8 >> 32);
                        int i15 = (int) (j8 & 4294967295L);
                        float max = Math.max(i14, i15);
                        if (z8) {
                            min = i13 != 0 ? 0.33333334f : 0.5f;
                        } else {
                            min = Math.min(1.0f, (i13 != 0 ? 960.0f : 1600.0f) / max);
                        }
                        int m9570M = AbstractC5779a.m9570M(i14 * min);
                        if (m9570M < 1) {
                            m9570M = 1;
                        }
                        int m9570M2 = AbstractC5779a.m9570M(i15 * min);
                        if (m9570M2 < 1) {
                            m9570M2 = 1;
                        }
                        C10780g c10780g = new C10780g(context);
                        c10780g.f45883c = str;
                        c10780g.m17338b(m9570M, m9570M2);
                        c10780g.f45899s = EnumC10885g.f46289m;
                        c10780g.f45887g = EnumC10882d.f46285n;
                        c10780g.f45893m = Boolean.FALSE;
                        c10780g.f45895o = EnumC10774a.f45850q;
                        C10781h m17337a = c10780g.m17337a();
                        C7494k m13007a = C7484a.m13007a(context);
                        c7499e.f30932p = str;
                        c7499e.f30933q = f8;
                        c7499e.f30934r = z8;
                        c7499e.f30935s = i13;
                        c7499e.f30936t = m9570M;
                        c7499e.f30937u = m9570M2;
                        c7499e.f30939w = 1;
                        Object m13011c = m13007a.m13011c(m17337a, c7499e);
                        if (m13011c == enumC2975a) {
                            return enumC2975a;
                        }
                        str2 = str;
                        z9 = z8;
                        i9 = i13;
                        i10 = m9570M;
                        i11 = m9570M2;
                        f9 = f8;
                        obj = m13011c;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return (C10532h) obj;
                        }
                        int i16 = c7499e.f30937u;
                        int i17 = c7499e.f30936t;
                        i9 = c7499e.f30935s;
                        boolean z10 = c7499e.f30934r;
                        float f10 = c7499e.f30933q;
                        str2 = c7499e.f30932p;
                        AbstractC4759u.m7881Y(obj);
                        i11 = i16;
                        i10 = i17;
                        z9 = z10;
                        f9 = f10;
                    }
                    c10789p = !(obj instanceof C10789p) ? (C10789p) obj : null;
                    if (c10789p != null && (drawable = c10789p.f45951a) != null && (m11079H = AbstractC6453h.m11079H(drawable)) != null) {
                        C10363e c10363e = AbstractC7655P.f31475a;
                        C7500f c7500f = new C7500f(i10, i11, m11079H, z9, f9, i9 == 0, null);
                        c7499e.f30932p = null;
                        c7499e.f30939w = 2;
                        obj = AbstractC7635F.m13216H(c10363e, c7500f, c7499e);
                    }
                    C3057n0.f11008a.m5415e("App background could not be loaded: ".concat(AbstractC7049p.m12332D1(120, str2)));
                    return null;
                }
            }
            if (i8 != 0) {
            }
            if (!(obj instanceof C10789p)) {
            }
            if (c10789p != null) {
                C10363e c10363e2 = AbstractC7655P.f31475a;
                C7500f c7500f2 = new C7500f(i10, i11, m11079H, z9, f9, i9 == 0, null);
                c7499e.f30932p = null;
                c7499e.f30939w = 2;
                obj = AbstractC7635F.m13216H(c10363e2, c7500f2, c7499e);
            }
            C3057n0.f11008a.m5415e("App background could not be loaded: ".concat(AbstractC7049p.m12332D1(120, str2)));
            return null;
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            C3057n0.f11008a.m5419t("App background failed", e3);
            return null;
        }
        c7499e = new C7499e(abstractC3097c);
        obj = c7499e.f30938v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7499e.f30939w;
    }
}
