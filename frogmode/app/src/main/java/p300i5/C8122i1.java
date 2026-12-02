package p300i5;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;

/* renamed from: i5.i1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8122i1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34517m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5044e f34518n;

    /* renamed from: o */
    public final /* synthetic */ C8060c f34519o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34520p;

    public /* synthetic */ C8122i1(InterfaceC5044e interfaceC5044e, C8060c c8060c, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f34517m = i8;
        this.f34518n = interfaceC5044e;
        this.f34519o = c8060c;
        this.f34520p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5044e interfaceC5044e = this.f34518n;
        C8060c c8060c = this.f34519o;
        InterfaceC5122Z interfaceC5122Z = this.f34520p;
        switch (this.f34517m) {
            case 0:
                Set set = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(null);
                Long valueOf = Long.valueOf(c8060c.f33961c);
                String lowerCase = c8060c.f33959a.toLowerCase(Locale.ROOT);
                interfaceC5044e.mo3i(valueOf, AbstractC0165m.m378A(lowerCase, "toLowerCase(...)", "auto-", lowerCase, "-now"));
                break;
            default:
                List list = AbstractC8276x5.f35673a;
                interfaceC5122Z.setValue(null);
                Long valueOf2 = Long.valueOf(c8060c.f33961c);
                String lowerCase2 = c8060c.f33959a.toLowerCase(Locale.ROOT);
                interfaceC5044e.mo3i(valueOf2, AbstractC0165m.m378A(lowerCase2, "toLowerCase(...)", "auto-", lowerCase2, "-now"));
                break;
        }
        return c0900b;
    }
}
