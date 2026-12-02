package p239b5;

import java.util.List;
import p041E6.C0900B;
import p100L4.C2880c2;
import p109M4.C3057n0;
import p125O4.C3332U2;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p300i5.AbstractC8276x5;
import p300i5.C7992U5;
import p300i5.C8001V5;
import p322k7.C9528m0;

/* renamed from: b5.T */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6368T implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f25733m;

    /* renamed from: n */
    public final /* synthetic */ int f25734n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f25735o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f25736p;

    public /* synthetic */ C6368T(int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i9) {
        this.f25733m = i9;
        this.f25734n = i8;
        this.f25735o = interfaceC5122Z;
        this.f25736p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f25736p;
        int i8 = this.f25734n;
        InterfaceC5122Z interfaceC5122Z2 = this.f25735o;
        switch (this.f25733m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "pin");
                AbstractC6426z0.m10996v(i8, interfaceC5122Z2, interfaceC5122Z, str);
                break;
            default:
                C7992U5 c7992u5 = (C7992U5) obj;
                AbstractC5444k.m9028h(c7992u5, "choice");
                C9528m0 c9528m0 = C3332U2.f11977a;
                long j8 = c7992u5.f33516c;
                C3332U2.m5900b(j8, false);
                List list = AbstractC8276x5.f35673a;
                if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C2880c2.m5186r0(i8, (Long) ((C9528m0) C3332U2.f11978b.f40064m).getValue());
                }
                interfaceC5122Z.setValue(new C8001V5(null, null, null, 30));
                C3057n0.f11008a.m5415e("PlayerSurface subtitle synced delayMs=" + j8);
                break;
        }
        return c0900b;
    }
}
