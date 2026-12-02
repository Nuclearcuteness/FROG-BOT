package p008B;

import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p244c1.C6446a;

/* renamed from: B.r */
/* loaded from: classes.dex */
public final class C0252r implements InterfaceC0997J {

    /* renamed from: b */
    public static final C0252r f841b = new C0252r(0);

    /* renamed from: c */
    public static final C0252r f842c = new C0252r(1);

    /* renamed from: a */
    public final /* synthetic */ int f843a;

    public /* synthetic */ C0252r(int i8) {
        this.f843a = i8;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f843a;
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f843a;
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f843a;
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f843a;
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        switch (this.f843a) {
            case 0:
                return interfaceC0999L.mo1534l0(C6446a.m11063j(j8), C6446a.m11062i(j8), C1119A.f3913m, C0250q.f837o);
            default:
                return interfaceC0999L.mo1534l0(C6446a.m11059f(j8) ? C6446a.m11061h(j8) : 0, C6446a.m11058e(j8) ? C6446a.m11060g(j8) : 0, C1119A.f3913m, C0250q.f839q);
        }
    }
}
