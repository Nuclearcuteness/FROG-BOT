package p219Z4;

import android.content.Context;
import android.net.nsd.NsdManager;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import java.security.SecureRandom;
import p050F6.AbstractC1145n;
import p057G4.C1266Y;
import p057G4.C1297z;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p193W4.C5325a0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7703r;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: Z4.U */
/* loaded from: classes3.dex */
public final class C5816U extends AbstractC6201Y {

    /* renamed from: b */
    public final C9528m0 f22954b;

    /* renamed from: c */
    public final C9497U f22955c;

    /* renamed from: d */
    public C7636F0 f22956d;

    /* renamed from: e */
    public C1266Y f22957e;

    /* renamed from: f */
    public C2770w f22958f;

    /* renamed from: g */
    public C7703r f22959g;

    public C5816U() {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C5804H.f22929a);
        this.f22954b = m15748b;
        this.f22955c = new C9497U(m15748b);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9615e(C5816U c5816u, InterfaceC2717d interfaceC2717d) {
        C5807K c5807k;
        int i8;
        boolean booleanValue;
        c5816u.getClass();
        if (interfaceC2717d instanceof C5807K) {
            c5807k = (C5807K) interfaceC2717d;
            int i9 = c5807k.f22934r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c5807k.f22934r = i9 - Integer.MIN_VALUE;
                Object obj = c5807k.f22932p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c5807k.f22934r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C7703r m13220a = AbstractC7635F.m13220a();
                    c5816u.f22959g = m13220a;
                    C5808L c5808l = new C5808L(m13220a, null);
                    c5807k.f22934r = 1;
                    obj = AbstractC7635F.m13218J(120000L, c5808l, c5807k);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Boolean bool = (Boolean) obj;
                booleanValue = bool == null ? bool.booleanValue() : false;
                c5816u.f22959g = null;
                if (booleanValue) {
                    C5803G c5803g = C5803G.f22928a;
                    C9528m0 c9528m0 = c5816u.f22954b;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c5803g);
                }
                return Boolean.valueOf(booleanValue);
            }
        }
        c5807k = new C5807K(c5816u, interfaceC2717d);
        Object obj2 = c5807k.f22932p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5807k.f22934r;
        if (i8 != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        if (bool2 == null) {
        }
        c5816u.f22959g = null;
        if (booleanValue) {
        }
        return Boolean.valueOf(booleanValue);
    }

    /* renamed from: f */
    public static final String m9616f(C5816U c5816u) {
        c5816u.getClass();
        byte[] bArr = new byte[4];
        new SecureRandom().nextBytes(bArr);
        return AbstractC1145n.m2280n0(bArr, "", new C5325a0(28), 30);
    }

    /* renamed from: g */
    public static final void m9617g(C5816U c5816u) {
        C1297z c1297z;
        C2770w c2770w = c5816u.f22958f;
        if (c2770w != null && (c1297z = (C1297z) c2770w.f9799o) != null) {
            c2770w.f9799o = null;
            try {
                ((NsdManager) c2770w.f9798n).unregisterService(c1297z);
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        c5816u.f22958f = null;
        C1266Y c1266y = c5816u.f22957e;
        if (c1266y != null) {
            c1266y.close();
        }
        c5816u.f22957e = null;
        C7703r c7703r = c5816u.f22959g;
        if (c7703r != null) {
            c7703r.m13344c0(Boolean.FALSE);
        }
        c5816u.f22959g = null;
    }

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        m9618h();
    }

    /* renamed from: h */
    public final void m9618h() {
        C7636F0 c7636f0 = this.f22956d;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f22956d = null;
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5810N(this, null), 3);
    }

    /* renamed from: i */
    public final void m9619i(Context context) {
        AbstractC5444k.m9028h(context, "context");
        C7636F0 c7636f0 = this.f22956d;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            Context applicationContext = context.getApplicationContext();
            C5804H c5804h = C5804H.f22929a;
            C9528m0 c9528m0 = this.f22954b;
            c9528m0.getClass();
            c9528m0.m15773k(null, c5804h);
            this.f22956d = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5815T(this, applicationContext, null), 3);
        }
    }
}
