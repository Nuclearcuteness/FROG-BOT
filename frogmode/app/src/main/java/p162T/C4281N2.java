package p162T;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p195W6.AbstractC5445l;
import p241b7.C6429a;
import p244c1.C6457l;
import p350o0.C10333c;

/* renamed from: T.N2 */
/* loaded from: classes3.dex */
public final class C4281N2 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16225n;

    /* renamed from: o */
    public final /* synthetic */ C4312V2 f16226o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4281N2(C4312V2 c4312v2, int i8) {
        super(1);
        this.f16225n = i8;
        this.f16226o = c4312v2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        switch (this.f16225n) {
            case 0:
                this.f16226o.f16360v.m8387g((int) (((C6457l) obj).f25998a >> 32));
                return C0900B.f3255a;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                C4312V2 c4312v2 = this.f16226o;
                C6429a c6429a = c4312v2.f16353o;
                float m6300D = AbstractC3487a.m6300D(floatValue, c6429a.f25931a, c6429a.f25932b);
                boolean z8 = true;
                int i9 = c4312v2.f16351m;
                if (i9 > 0 && (i8 = i9 + 1) >= 0) {
                    float f8 = m6300D;
                    float f9 = f8;
                    int i10 = 0;
                    while (true) {
                        float m6458f0 = AbstractC3489c.m6458f0(c6429a.f25931a, c6429a.f25932b, i10 / i8);
                        float f10 = m6458f0 - m6300D;
                        if (Math.abs(f10) <= f8) {
                            f8 = Math.abs(f10);
                            f9 = m6458f0;
                        }
                        if (i10 != i8) {
                            i10++;
                        } else {
                            m6300D = f9;
                        }
                    }
                }
                C5128c0 c5128c0 = c4312v2.f16354p;
                if (m6300D == c5128c0.m8386f()) {
                    z8 = false;
                } else {
                    if (m6300D != c5128c0.m8386f()) {
                        InterfaceC5042c interfaceC5042c = c4312v2.f16355q;
                        if (interfaceC5042c != null) {
                            interfaceC5042c.mo350c(Float.valueOf(m6300D));
                        } else {
                            c4312v2.m7450c(m6300D);
                        }
                    }
                    InterfaceC5040a interfaceC5040a = c4312v2.f16352n;
                    if (interfaceC5040a != null) {
                        interfaceC5040a.mo15a();
                    }
                }
                return Boolean.valueOf(z8);
            default:
                long j8 = ((C10333c) obj).f44133a;
                C4312V2 c4312v22 = this.f16226o;
                c4312v22.m7448a(0.0f);
                c4312v22.f16362x.mo15a();
                return C0900B.f3255a;
        }
    }
}
