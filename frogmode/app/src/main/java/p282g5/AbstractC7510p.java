package p282g5;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p100L4.EnumC2896g2;
import p100L4.EnumC2900h2;
import p100L4.EnumC2908j2;
import p141Q4.AbstractC3682f;
import p167T4.C4543S;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p359p0.C10548x;

/* renamed from: g5.p */
/* loaded from: classes.dex */
public abstract class AbstractC7510p {

    /* renamed from: a */
    public static final C5115V0 f30974a = new C5115V0(new C6365P(7));

    /* renamed from: a */
    public static final void m13033a(boolean z8, boolean z9, C6928a c6928a, C5155q c5155q, int i8) {
        boolean z10;
        int i9;
        int color;
        c5155q.m8509a0(-1944212223);
        if ((((c5155q.m8522h(z9) ? 32 : 16) | i8) & 145) == 144 && c5155q.m8487E()) {
            c5155q.m8500S();
            z10 = z8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                z10 = (((Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a)).uiMode & 48) == 32;
            } else {
                c5155q.m8500S();
                z10 = z8;
            }
            c5155q.m8537r();
            boolean m6853f = AbstractC3682f.m6853f(c5155q);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10218b1, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10230d1, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C2880c2.f10242f1, c5155q);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10254h1, c5155q);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C2880c2.f10278l1, c5155q);
            InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(C2880c2.f10266j1, c5155q);
            C7511q c7511q = z9 ? new C7511q(EnumC2896g2.f10422q, EnumC2892f2.f10399u, EnumC2908j2.f10477q, (EnumC2900h2) m8606z4.getValue(), ((Boolean) m8606z5.getValue()).booleanValue(), ((Number) m8606z6.getValue()).intValue()) : new C7511q((EnumC2896g2) m8606z.getValue(), (EnumC2892f2) m8606z2.getValue(), (EnumC2908j2) m8606z3.getValue(), (EnumC2900h2) m8606z4.getValue(), ((Boolean) m8606z5.getValue()).booleanValue(), ((Number) m8606z6.getValue()).intValue());
            c5155q.m8506Y(5004770);
            boolean m8522h = c5155q.m8522h(m6853f);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8522h || m8497O == obj) {
                C5115V0 c5115v0 = AbstractC7502h.f30947a;
                Object obj2 = null;
                if (!m6853f && (i9 = Build.VERSION.SDK_INT) >= 31) {
                    AbstractC5444k.m9028h(context, "context");
                    if (i9 >= 31) {
                        color = context.getColor(R.color.system_accent1_500);
                        obj2 = Integer.valueOf(color);
                    }
                }
                m8497O = obj2;
                c5155q.m8525i0(m8497O);
            }
            Integer num = (Integer) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(c7511q) | c5155q.m8520g(num);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = AbstractC7502h.m13019a(c7511q, num);
                c5155q.m8525i0(m8497O2);
            }
            C7503i c7503i = (C7503i) m8497O2;
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC7502h.f30947a.mo8381a(c7503i), AbstractC7508n.m13031b().mo8381a(c7511q), AbstractC7506l.f30966a.mo8381a(new C10548x(c7503i.f30948a.f16768a)), f30974a.mo8381a(Boolean.valueOf(z9))}, AbstractC6929b.m12224b(523702721, new C7509o(c7503i, m6853f, c6928a), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4543S(z10, z9, c6928a, i8);
        }
    }
}
