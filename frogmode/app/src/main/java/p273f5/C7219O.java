package p273f5;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5354h1;
import p266e7.AbstractC7049p;
import p320k5.C9181U7;
import p320k5.C9357n0;

/* renamed from: f5.O */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7219O implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f29327m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f29328n;

    /* renamed from: o */
    public final /* synthetic */ boolean f29329o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f29330p;

    /* renamed from: q */
    public final /* synthetic */ Object f29331q;

    /* renamed from: r */
    public final /* synthetic */ Object f29332r;

    public /* synthetic */ C7219O(InterfaceC5044e interfaceC5044e, boolean z8, InterfaceC5122Z interfaceC5122Z, boolean z9, InterfaceC5122Z interfaceC5122Z2) {
        this.f29331q = interfaceC5044e;
        this.f29328n = z8;
        this.f29330p = interfaceC5122Z;
        this.f29329o = z9;
        this.f29332r = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = this.f29329o;
        InterfaceC5122Z interfaceC5122Z = this.f29330p;
        Object obj = this.f29332r;
        Object obj2 = this.f29331q;
        boolean z9 = this.f29328n;
        switch (this.f29327m) {
            case 0:
                List list = AbstractC7277l1.f29576a;
                String obj3 = AbstractC7049p.m12333E1((String) interfaceC5122Z.getValue()).toString();
                if (!z8) {
                    obj3 = null;
                }
                ((InterfaceC5044e) obj2).mo3i(obj3, Boolean.valueOf(AbstractC7277l1.m12570d((InterfaceC5122Z) obj) && z9));
                break;
            default:
                C5354h1.m8840g(interfaceC5122Z, (C9357n0) obj2, (C9181U7) obj, z8, !z9);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C7219O(InterfaceC5122Z interfaceC5122Z, C9357n0 c9357n0, C9181U7 c9181u7, boolean z8, boolean z9) {
        this.f29328n = z8;
        this.f29331q = c9357n0;
        this.f29329o = z9;
        this.f29332r = c9181u7;
        this.f29330p = interfaceC5122Z;
    }
}
