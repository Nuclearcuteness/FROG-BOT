package p162T;

import p000A.C0000a;
import p000A.C0001b;
import p000A.C0002c;
import p000A.C0005f;
import p000A.C0006g;
import p000A.C0009j;
import p000A.C0010k;
import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p277g0.C7365r;
import p322k7.InterfaceC9519i;

/* renamed from: T.S */
/* loaded from: classes3.dex */
public final class C4297S implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f16284m;

    /* renamed from: n */
    public final /* synthetic */ C7365r f16285n;

    public /* synthetic */ C4297S(C7365r c7365r, int i8) {
        this.f16284m = i8;
        this.f16285n = c7365r;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        switch (this.f16284m) {
            case 0:
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) obj;
                boolean z8 = interfaceC0011l instanceof C0009j;
                C7365r c7365r = this.f16285n;
                if (z8) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0010k) {
                    c7365r.remove(((C0010k) interfaceC0011l).f15a);
                } else if (interfaceC0011l instanceof C0005f) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0006g) {
                    c7365r.remove(((C0006g) interfaceC0011l).f8a);
                } else if (interfaceC0011l instanceof C0015p) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0016q) {
                    c7365r.remove(((C0016q) interfaceC0011l).f19a);
                } else if (interfaceC0011l instanceof C0014o) {
                    c7365r.remove(((C0014o) interfaceC0011l).f17a);
                } else if (interfaceC0011l instanceof C0001b) {
                    c7365r.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0002c) {
                    c7365r.remove(((C0002c) interfaceC0011l).f1a);
                } else if (interfaceC0011l instanceof C0000a) {
                    c7365r.remove(((C0000a) interfaceC0011l).f0a);
                }
                break;
            case 1:
                InterfaceC0011l interfaceC0011l2 = (InterfaceC0011l) obj;
                boolean z9 = interfaceC0011l2 instanceof C0009j;
                C7365r c7365r2 = this.f16285n;
                if (z9) {
                    c7365r2.add(interfaceC0011l2);
                } else if (interfaceC0011l2 instanceof C0010k) {
                    c7365r2.remove(((C0010k) interfaceC0011l2).f15a);
                } else if (interfaceC0011l2 instanceof C0005f) {
                    c7365r2.add(interfaceC0011l2);
                } else if (interfaceC0011l2 instanceof C0006g) {
                    c7365r2.remove(((C0006g) interfaceC0011l2).f8a);
                } else if (interfaceC0011l2 instanceof C0015p) {
                    c7365r2.add(interfaceC0011l2);
                } else if (interfaceC0011l2 instanceof C0016q) {
                    c7365r2.remove(((C0016q) interfaceC0011l2).f19a);
                } else if (interfaceC0011l2 instanceof C0014o) {
                    c7365r2.remove(((C0014o) interfaceC0011l2).f17a);
                } else if (interfaceC0011l2 instanceof C0001b) {
                    c7365r2.add(interfaceC0011l2);
                } else if (interfaceC0011l2 instanceof C0002c) {
                    c7365r2.remove(((C0002c) interfaceC0011l2).f1a);
                } else if (interfaceC0011l2 instanceof C0000a) {
                    c7365r2.remove(((C0000a) interfaceC0011l2).f0a);
                }
                break;
            default:
                InterfaceC0011l interfaceC0011l3 = (InterfaceC0011l) obj;
                boolean z10 = interfaceC0011l3 instanceof C0015p;
                C7365r c7365r3 = this.f16285n;
                if (z10) {
                    c7365r3.add(interfaceC0011l3);
                } else if (interfaceC0011l3 instanceof C0016q) {
                    c7365r3.remove(((C0016q) interfaceC0011l3).f19a);
                } else if (interfaceC0011l3 instanceof C0014o) {
                    c7365r3.remove(((C0014o) interfaceC0011l3).f17a);
                } else if (interfaceC0011l3 instanceof C0001b) {
                    c7365r3.add(interfaceC0011l3);
                } else if (interfaceC0011l3 instanceof C0002c) {
                    c7365r3.remove(((C0002c) interfaceC0011l3).f1a);
                } else if (interfaceC0011l3 instanceof C0000a) {
                    c7365r3.remove(((C0000a) interfaceC0011l3).f0a);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
