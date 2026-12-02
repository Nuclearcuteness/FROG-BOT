package p009B0;

import p062H0.EnumC1413v0;
import p186V6.InterfaceC5042c;
import p189W0.C5179E;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p324l0.C9552c;

/* renamed from: B0.n */
/* loaded from: classes3.dex */
public final class C0297n extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f963n = 1;

    /* renamed from: o */
    public final /* synthetic */ C5453t f964o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0297n(C5179E c5179e, C9552c c9552c, C5453t c5453t) {
        super(1);
        this.f964o = c5453t;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f963n) {
            case 0:
                if (!((C0299p) obj).f966A) {
                    break;
                } else {
                    this.f964o.f22109m = false;
                    break;
                }
            default:
                if (!((C9552c) obj).f31637y) {
                    break;
                } else {
                    C5453t c5453t = this.f964o;
                    c5453t.f22109m = c5453t.f22109m;
                    break;
                }
        }
        return EnumC1413v0.f4926m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0297n(C5453t c5453t) {
        super(1);
        this.f964o = c5453t;
    }
}
