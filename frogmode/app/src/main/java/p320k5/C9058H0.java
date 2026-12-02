package p320k5;

import android.content.Context;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p273f5.C7200F0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p340m7.C10207e;

/* renamed from: k5.H0 */
/* loaded from: classes3.dex */
public final class C9058H0 {

    /* renamed from: a */
    public static final C9058H0 f37912a = new C9058H0();

    /* renamed from: b */
    public static final C10207e f37913b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: c */
    public static final C9438w0 f37914c = new C9438w0(new C7200F0(1, C9117N5.f38291a, C9117N5.class, "setHostedAvailable", "setHostedAvailable(Z)V", 0, 16));

    /* renamed from: d */
    public static final C9013C0 f37915d;

    /* renamed from: e */
    public static final C9528m0 f37916e;

    /* renamed from: f */
    public static final C9497U f37917f;

    static {
        C10207e m13221b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));
        C9013C0 c9013c0 = new C9013C0();
        c9013c0.f37734n = m13221b;
        C9528m0 m15748b = AbstractC9502Z.m15748b(new C9456y0(null, null, 0L, null, null, 31));
        c9013c0.f37735o = m15748b;
        c9013c0.f37736p = new C9497U(m15748b);
        f37915d = c9013c0;
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(null);
        f37916e = m15748b2;
        f37917f = new C9497U(m15748b2);
    }

    /* renamed from: a */
    public static void m15196a(Context context, C9384q0 c9384q0) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c9384q0, "release");
        C9013C0 c9013c0 = f37915d;
        c9013c0.getClass();
        Context applicationContext = context.getApplicationContext();
        C7636F0 c7636f0 = (C7636F0) c9013c0.f37737q;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            C9456y0 c9456y0 = (C9456y0) ((C9528m0) c9013c0.f37735o).getValue();
            boolean m9023c = AbstractC5444k.m9023c(c9456y0.f39929b, c9384q0);
            EnumC9447x0 enumC9447x0 = c9456y0.f39928a;
            if (m9023c && enumC9447x0 == EnumC9447x0.f39901o) {
                AbstractC5444k.m9025e(applicationContext);
                if (C9013C0.m15103k(applicationContext)) {
                    c9013c0.m15116l(applicationContext, c9384q0, C9013C0.m15104z(applicationContext, c9384q0));
                    return;
                } else {
                    c9013c0.m15127x(applicationContext, c9384q0);
                    return;
                }
            }
            if (AbstractC5444k.m9023c(c9456y0.f39929b, c9384q0) && enumC9447x0 == EnumC9447x0.f39902p) {
                AbstractC5444k.m9025e(applicationContext);
                c9013c0.m15116l(applicationContext, c9384q0, C9013C0.m15104z(applicationContext, c9384q0));
            } else {
                c9013c0.f37737q = AbstractC7635F.m13243x((InterfaceC7631D) c9013c0.f37734n, null, null, new C9004B0(c9013c0, applicationContext, c9384q0, null), 3);
            }
        }
    }

    /* renamed from: b */
    public static void m15197b(Context context) {
        C9013C0 c9013c0 = f37915d;
        c9013c0.getClass();
        C9528m0 c9528m0 = (C9528m0) c9013c0.f37735o;
        C9456y0 c9456y0 = (C9456y0) c9528m0.getValue();
        C9384q0 c9384q0 = c9456y0.f39929b;
        if (c9384q0 != null) {
            int ordinal = c9456y0.f39928a.ordinal();
            if (ordinal != 2) {
                if (ordinal == 4 && System.currentTimeMillis() - c9013c0.f37733m > 1500) {
                    c9528m0.m15773k(null, new C9456y0(EnumC9447x0.f39902p, c9456y0.f39929b, c9456y0.f39930c, c9456y0.f39931d, "Install was not completed. Tap to open Android's installer again."));
                }
            } else if (C9013C0.m15103k(context)) {
                Context applicationContext = context.getApplicationContext();
                AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                c9013c0.m15116l(applicationContext, c9384q0, C9013C0.m15104z(context, c9384q0));
            }
        }
        AbstractC7635F.m13243x(f37913b, null, null, new C9049G0(2, null), 3);
    }
}
