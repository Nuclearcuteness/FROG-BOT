package p228a5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7504j;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p408v0.C11428g;

/* renamed from: a5.f */
/* loaded from: classes3.dex */
public final class C5982f implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ C3693q f23739m;

    /* renamed from: n */
    public final /* synthetic */ long f23740n;

    /* renamed from: o */
    public final /* synthetic */ C11428g f23741o;

    /* renamed from: p */
    public final /* synthetic */ String f23742p;

    /* renamed from: q */
    public final /* synthetic */ String f23743q;

    public C5982f(C3693q c3693q, long j8, C11428g c11428g, String str, String str2) {
        this.f23739m = c3693q;
        this.f23740n = j8;
        this.f23741o = c11428g;
        this.f23742p = str;
        this.f23743q = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f8 = 14;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(c7735n, f8, 12);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C3693q c3693q = this.f23739m;
            long j8 = this.f23740n;
            AbstractC4239F0.m7398b(this.f23741o, null, AbstractC6079e.m10221l(c7735n, 22), c3693q.m6864f(j8), c5155q, 432, 0);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f8, 0.0f, 0.0f, 0.0f, 14);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(this.f23742p, null, c3693q.m6864f(j8), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16148i, c5155q, 196608, 0, 65498);
            AbstractC4237E3.m7395b(this.f23743q, null, c3693q.m6864f(AbstractC7504j.m13029g(c5155q)), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 0, 0, 65530);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
