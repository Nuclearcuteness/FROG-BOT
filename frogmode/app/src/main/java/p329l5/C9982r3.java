package p329l5;

import p009B0.C0275F;
import p041E6.C0900B;
import p184V4.C4903B0;
import p186V6.InterfaceC5040a;
import p320k5.C9137P7;
import p320k5.C9203X2;
import p320k5.C9261d3;

/* renamed from: l5.r3 */
/* loaded from: classes3.dex */
public final class C9982r3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42697m;

    /* renamed from: n */
    public final /* synthetic */ C9261d3 f42698n;

    /* renamed from: o */
    public final /* synthetic */ C9203X2 f42699o;

    /* renamed from: p */
    public final /* synthetic */ C9137P7 f42700p;

    public /* synthetic */ C9982r3(C9261d3 c9261d3, C9203X2 c9203x2, C9137P7 c9137p7, int i8) {
        this.f42697m = i8;
        this.f42698n = c9261d3;
        this.f42699o = c9203x2;
        this.f42700p = c9137p7;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f42697m) {
            case 0:
                C9261d3 c9261d3 = this.f42698n;
                C9137P7 c9137p7 = this.f42700p;
                c9261d3.m15407d(new C4903B0(c9137p7, -1, 3), this.f42699o.f38788a);
                break;
            case 1:
                C9261d3 c9261d32 = this.f42698n;
                C9137P7 c9137p72 = this.f42700p;
                c9261d32.m15407d(new C4903B0(c9137p72, 1, 3), this.f42699o.f38788a);
                break;
            default:
                String str = this.f42699o.f38788a;
                this.f42698n.m15407d(new C0275F(4, this.f42700p), str);
                break;
        }
        return C0900B.f3255a;
    }
}
