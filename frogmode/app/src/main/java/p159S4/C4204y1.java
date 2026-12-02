package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p342n0.EnumC10262u;

/* renamed from: S4.y1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4204y1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15764m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f15765n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f15766o;

    public /* synthetic */ C4204y1(InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f15764m = i8;
        this.f15765n = interfaceC5040a;
        this.f15766o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        EnumC10262u enumC10262u = (EnumC10262u) obj;
        switch (this.f15764m) {
            case 0:
                AbstractC5444k.m9028h(enumC10262u, "it");
                this.f15766o.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                if (enumC10262u.m16368b()) {
                    this.f15765n.mo15a();
                }
                break;
            default:
                AbstractC5444k.m9028h(enumC10262u, "it");
                this.f15766o.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                if (enumC10262u.m16368b()) {
                    this.f15765n.mo15a();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
