package p300i5;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5130d0;

/* renamed from: i5.f1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8092f1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34215m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f34216n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f34217o;

    public /* synthetic */ C8092f1(InterfaceC5040a interfaceC5040a, C5130d0 c5130d0, int i8) {
        this.f34215m = i8;
        this.f34216n = interfaceC5040a;
        this.f34217o = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f34217o;
        InterfaceC5040a interfaceC5040a = this.f34216n;
        switch (this.f34215m) {
            case 0:
                interfaceC5040a.mo15a();
                Set set = AbstractC7979T1.f33363a;
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 1:
                interfaceC5040a.mo15a();
                Set set2 = AbstractC7979T1.f33363a;
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 2:
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                List list = AbstractC8276x5.f35673a;
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            default:
                interfaceC5040a.mo15a();
                List list2 = AbstractC8276x5.f35673a;
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
        }
        return c0900b;
    }
}
