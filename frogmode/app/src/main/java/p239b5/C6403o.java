package p239b5;

import p041E6.C0900B;
import p066H4.C1447I;
import p066H4.C1453f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: b5.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6403o implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f25851m;

    /* renamed from: n */
    public final /* synthetic */ C1453f f25852n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f25853o;

    public /* synthetic */ C6403o(C1453f c1453f, InterfaceC5040a interfaceC5040a, int i8) {
        this.f25851m = i8;
        this.f25852n = c1453f;
        this.f25853o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5040a interfaceC5040a = this.f25853o;
        C1453f c1453f = this.f25852n;
        String str = (String) obj;
        switch (this.f25851m) {
            case 0:
                AbstractC5444k.m9028h(str, "pin");
                C1447I c1447i = C1447I.f5064a;
                C1447I.m3148j(c1453f.f5078a, str);
                interfaceC5040a.mo15a();
                break;
            default:
                AbstractC5444k.m9028h(str, "pin");
                C1447I c1447i2 = C1447I.f5064a;
                C1447I.m3148j(c1453f.f5078a, str);
                interfaceC5040a.mo15a();
                break;
        }
        return c0900b;
    }
}
