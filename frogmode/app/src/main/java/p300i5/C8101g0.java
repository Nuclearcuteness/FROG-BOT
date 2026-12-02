package p300i5;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;
import p396t3.C11122w;

/* renamed from: i5.g0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8101g0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34295m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f34296n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f34297o;

    public /* synthetic */ C8101g0(C5130d0 c5130d0, C5136g0 c5136g0, int i8) {
        this.f34295m = i8;
        this.f34297o = c5130d0;
        this.f34296n = c5136g0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f34297o;
        C5136g0 c5136g0 = this.f34296n;
        switch (this.f34295m) {
            case 0:
                AbstractC5147m.m8423B(c5130d0, 1);
                Boolean bool = Boolean.TRUE;
                c5136g0.setValue(bool);
                break;
            case 1:
                c5136g0.setValue(Boolean.valueOf(!AbstractC7979T1.m13624d(c5136g0)));
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 2:
                Set set = AbstractC7979T1.f33363a;
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 3:
                Set set2 = AbstractC7979T1.f33363a;
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 4:
                AbstractC5147m.m8423B(c5130d0, 1);
                Boolean bool2 = Boolean.TRUE;
                c5136g0.setValue(bool2);
                break;
            case 5:
                c5136g0.setValue(Boolean.valueOf(!AbstractC8276x5.m13848t(c5136g0)));
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 6:
                List list = AbstractC8276x5.f35673a;
                C11122w c11122w = (C11122w) c5136g0.getValue();
                if (c11122w != null) {
                    c11122w.mo5660G0();
                }
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 7:
                List list2 = AbstractC8276x5.f35673a;
                C11122w c11122w2 = (C11122w) c5136g0.getValue();
                if (c11122w2 != null) {
                    AbstractC8276x5.m13808P(c11122w2);
                }
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 8:
                List list3 = AbstractC8276x5.f35673a;
                C11122w c11122w3 = (C11122w) c5136g0.getValue();
                if (c11122w3 != null) {
                    c11122w3.mo5654D0();
                }
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 9:
                List list4 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 10:
                List list5 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            default:
                List list6 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C8101g0(C5136g0 c5136g0, C5130d0 c5130d0, int i8) {
        this.f34295m = i8;
        this.f34296n = c5136g0;
        this.f34297o = c5130d0;
    }
}
