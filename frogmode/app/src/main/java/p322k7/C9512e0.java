package p322k7;

import p210Y3.C5755l;
import p331l7.C10067F;

/* renamed from: k7.e0 */
/* loaded from: classes.dex */
public final class C9512e0 implements InterfaceC9510d0 {

    /* renamed from: a */
    public final /* synthetic */ int f40108a;

    @Override // p322k7.InterfaceC9510d0
    /* renamed from: a */
    public final InterfaceC9517h mo15770a(C10067F c10067f) {
        switch (this.f40108a) {
            case 0:
                EnumC9506b0 enumC9506b0 = EnumC9506b0.f40097m;
                return new C9521j();
            default:
                return new C5755l(new C9516g0(c10067f, null));
        }
    }

    public final String toString() {
        switch (this.f40108a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
