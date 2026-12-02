package p300i5;

import java.util.List;
import p041E6.C0900B;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p396t3.C11122w;

/* renamed from: i5.h0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8111h0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f34373m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f34374n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f34375o;

    public /* synthetic */ C8111h0(C5130d0 c5130d0, C5136g0 c5136g0, int i8) {
        this.f34373m = i8;
        this.f34375o = c5130d0;
        this.f34374n = c5136g0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f34375o;
        C5136g0 c5136g0 = this.f34374n;
        switch (this.f34373m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Video player");
                AbstractC3234v.m5634e(c3223k, "Show player controls", new C8101g0(c5130d0, c5136g0, 0));
                break;
            case 1:
                c5136g0.setValue(Boolean.valueOf(!AbstractC7979T1.m13625e(c5136g0)));
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 2:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Video player");
                AbstractC3234v.m5634e(c3223k2, "Show player controls", new C8101g0(c5130d0, c5136g0, 4));
                break;
            case 3:
                long longValue = ((Long) obj).longValue();
                C3057n0.f11008a.m5415e("PlayerSurface TV scrub seek targetMs=" + longValue);
                List list = AbstractC8276x5.f35673a;
                C11122w c11122w = (C11122w) c5136g0.getValue();
                if (c11122w != null) {
                    c11122w.mo5720l(longValue);
                }
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 4:
                long longValue2 = ((Long) obj).longValue();
                List list2 = AbstractC8276x5.f35673a;
                C11122w c11122w2 = (C11122w) c5136g0.getValue();
                if (c11122w2 != null) {
                    c11122w2.mo5720l(longValue2);
                }
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            default:
                long longValue3 = ((Long) obj).longValue();
                List list3 = AbstractC8276x5.f35673a;
                C11122w c11122w3 = (C11122w) c5136g0.getValue();
                if (c11122w3 != null) {
                    c11122w3.mo5720l(longValue3);
                }
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C8111h0(C5136g0 c5136g0, C5130d0 c5130d0, int i8) {
        this.f34373m = i8;
        this.f34374n = c5136g0;
        this.f34375o = c5130d0;
    }
}
