package p329l5;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p100L4.C2880c2;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p320k5.C9181U7;

/* renamed from: l5.N0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9706N0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41006m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f41007n;

    /* renamed from: o */
    public final /* synthetic */ String f41008o;

    /* renamed from: p */
    public final /* synthetic */ Object f41009p;

    public /* synthetic */ C9706N0(boolean z8, String str, InterfaceC5122Z interfaceC5122Z) {
        this.f41007n = z8;
        this.f41008o = str;
        this.f41009p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        LinkedHashSet m2240S;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f41009p;
        String str = this.f41008o;
        boolean z8 = this.f41007n;
        switch (this.f41006m) {
            case 0:
                if (!z8) {
                    ((C9181U7) obj).f38641c.m15203b(str, null);
                    break;
                }
                break;
            default:
                C2880c2 c2880c2 = C2880c2.f10210a;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj;
                if (z8) {
                    List list = AbstractC9761T2.f41287a;
                    m2240S = AbstractC1130L.m2243V((Set) interfaceC5122Z.getValue(), str);
                } else {
                    List list2 = AbstractC9761T2.f41287a;
                    m2240S = AbstractC1130L.m2240S((Set) interfaceC5122Z.getValue(), str);
                }
                C2880c2.m5174l0(m2240S);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C9706N0(boolean z8, C9181U7 c9181u7, String str) {
        this.f41007n = z8;
        this.f41009p = c9181u7;
        this.f41008o = str;
    }
}
