package p175U4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;

/* renamed from: U4.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4793r implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19006m;

    /* renamed from: n */
    public final /* synthetic */ int f19007n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f19008o;

    public /* synthetic */ C4793r(int i8, C5130d0 c5130d0, int i9) {
        this.f19006m = i9;
        this.f19007n = i8;
        this.f19008o = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        int i8 = this.f19007n;
        C5130d0 c5130d0 = this.f19008o;
        switch (this.f19006m) {
            case 0:
                float f8 = AbstractC4775K.f18913a;
                c5130d0.m8390g(i8);
                break;
            case 1:
                int i9 = i8 - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                c5130d0.m8390g(i9);
                break;
            case 2:
                c5130d0.m8390g(i8);
                break;
            case 3:
                c5130d0.m8390g(i8);
                break;
            default:
                c5130d0.m8390g(i8);
                break;
        }
        return c0900b;
    }
}
