package p300i5;

import java.util.List;
import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p396t3.C11122w;

/* renamed from: i5.w4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8265w4 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f35586m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f35587n;

    public /* synthetic */ C8265w4(C5136g0 c5136g0, int i8) {
        this.f35586m = i8;
        this.f35587n = c5136g0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f35587n;
        switch (this.f35586m) {
            case 0:
                List list = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 1:
                List list2 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 2:
                C3057n0.f11008a.m5415e("PlayerSurface TV control episodes");
                List list3 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 3:
                C3057n0.f11008a.m5415e("PlayerSurface TV control playPause");
                List list4 = AbstractC8276x5.f35673a;
                C11122w c11122w = (C11122w) c5136g0.getValue();
                if (c11122w != null) {
                    AbstractC8276x5.m13808P(c11122w);
                    break;
                }
                break;
            case 4:
                C3057n0.f11008a.m5415e("PlayerSurface TV control captions");
                List list5 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 5:
                C3057n0.f11008a.m5415e("PlayerSurface TV control settings");
                List list6 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                break;
            default:
                List list7 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.TRUE);
                break;
        }
        return c0900b;
    }
}
