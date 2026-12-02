package p091K4;

import p005A4.AbstractC0165m;
import p026D.C0507o;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p150R4.C3906j3;
import p175U4.C4795t;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p293h7.InterfaceC7631D;

/* renamed from: K4.H3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2095H3 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f7600m = 2;

    /* renamed from: n */
    public final /* synthetic */ int f7601n;

    /* renamed from: o */
    public final /* synthetic */ int f7602o;

    /* renamed from: p */
    public final /* synthetic */ Object f7603p;

    /* renamed from: q */
    public final /* synthetic */ Object f7604q;

    public /* synthetic */ C2095H3(int i8, int i9, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        this.f7601n = i8;
        this.f7602o = i9;
        this.f7603p = interfaceC5042c;
        this.f7604q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f7600m) {
            case 0:
                break;
            case 1:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                AbstractC1007U abstractC1007U = (AbstractC1007U) this.f7603p;
                int i8 = abstractC1007U.f3638m;
                int i9 = this.f7601n;
                int i10 = abstractC1007U.f3639n;
                int i11 = this.f7602o;
                AbstractC1006T.m2108d((i9 - i8) / 2, (i11 - i10) / 2, abstractC1006T, abstractC1007U);
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) this.f7604q;
                AbstractC1006T.m2108d((i9 - abstractC1007U2.f3638m) / 2, (i11 - abstractC1007U2.f3639n) / 2, abstractC1006T, abstractC1007U2);
                break;
            default:
                C0507o c0507o = (C0507o) obj;
                AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                C3906j3 c3906j3 = new C3906j3(12);
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f7604q;
                AbstractC0165m.m410v(c0507o, this.f7601n, c3906j3, new C6928a(new C4795t((InterfaceC5042c) this.f7603p, this.f7602o, interfaceC5122Z, 2), true, 585084000), 12);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C2095H3(AbstractC1007U abstractC1007U, int i8, int i9, AbstractC1007U abstractC1007U2) {
        this.f7603p = abstractC1007U;
        this.f7601n = i8;
        this.f7602o = i9;
        this.f7604q = abstractC1007U2;
    }

    public /* synthetic */ C2095H3(InterfaceC7631D interfaceC7631D, C2382c4 c2382c4, int i8, int i9) {
        this.f7603p = interfaceC7631D;
        this.f7604q = c2382c4;
        this.f7601n = i8;
        this.f7602o = i9;
    }
}
