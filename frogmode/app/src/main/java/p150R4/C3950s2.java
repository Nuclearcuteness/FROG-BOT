package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: R4.s2 */
/* loaded from: classes.dex */
public final /* synthetic */ class C3950s2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14492m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f14493n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f14494o;

    public /* synthetic */ C3950s2(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f14492m = i8;
        this.f14493n = interfaceC5122Z;
        this.f14494o = interfaceC5122Z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (((java.lang.Boolean) r2.f14494o.getValue()).booleanValue() == false) goto L14;
     */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        boolean z8;
        switch (this.f14492m) {
            case 0:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f14493n.getValue();
                if (interfaceC5040a != null) {
                    z8 = true;
                    if (((Boolean) interfaceC5040a.mo15a()).booleanValue()) {
                        break;
                    }
                }
                z8 = false;
                return Boolean.valueOf(z8);
            default:
                this.f14494o.setValue(Boolean.TRUE);
                ((InterfaceC5040a) this.f14493n.getValue()).mo15a();
                return C0900B.f3255a;
        }
    }
}
