package p193W4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p026D.AbstractC0491N;
import p026D.C0488K;
import p026D.C0495c;
import p026D.C0507o;
import p041E6.C0900B;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: W4.P */
/* loaded from: classes3.dex */
public final class C5292P implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f21419m;

    /* renamed from: n */
    public final /* synthetic */ int f21420n;

    /* renamed from: o */
    public final /* synthetic */ long f21421o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f21422p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f21423q;

    public C5292P(int i8, int i9, long j8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f21419m = i8;
        this.f21420n = i9;
        this.f21421o = j8;
        this.f21422p = interfaceC5042c;
        this.f21423q = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C0495c c0495c = new C0495c(5);
            int i8 = this.f21419m;
            C0488K m1263a = AbstractC0491N.m1263a(((i8 < 0 ? 0 : i8) / 5) * 5, 2, c5155q);
            InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 360, 1);
            float f8 = 8;
            C0230g m577h = AbstractC0240l.m577h(f8);
            C0230g m577h2 = AbstractC0240l.m577h(f8);
            c5155q.m8506Y(-1224400529);
            boolean m8516e = c5155q.m8516e(i8) | c5155q.m8516e(this.f21420n) | c5155q.m8518f(this.f21421o) | c5155q.m8520g(this.f21422p) | c5155q.m8520g(this.f21423q);
            Object m8497O = c5155q.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                final int i9 = this.f21419m;
                final long j8 = this.f21421o;
                final int i10 = this.f21420n;
                final InterfaceC5042c interfaceC5042c = this.f21422p;
                final InterfaceC5040a interfaceC5040a = this.f21423q;
                InterfaceC5042c interfaceC5042c2 = new InterfaceC5042c() { // from class: W4.N
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        C0507o c0507o = (C0507o) obj3;
                        AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                        AbstractC0165m.m410v(c0507o, i10, null, new C6928a(new C5289O(i9, j8, interfaceC5042c, interfaceC5040a), true, -948785640), 14);
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c2);
                m8497O = interfaceC5042c2;
            }
            c5155q.m8536q(false);
            AbstractC4881d.m8095b(c0495c, m10218i, m1263a, null, m577h2, m577h, null, false, (InterfaceC5042c) m8497O, c5155q, 1769520, 408);
        }
        return C0900B.f3255a;
    }
}
