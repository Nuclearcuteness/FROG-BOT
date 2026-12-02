package p000A;

import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p188W.InterfaceC5122Z;
import p322k7.InterfaceC9519i;

/* renamed from: A.h */
/* loaded from: classes3.dex */
public final class C0007h implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f9m;

    /* renamed from: n */
    public final /* synthetic */ ArrayList f10n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f11o;

    public /* synthetic */ C0007h(ArrayList arrayList, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f9m = i8;
        this.f10n = arrayList;
        this.f11o = interfaceC5122Z;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        switch (this.f9m) {
            case 0:
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) obj;
                boolean z8 = interfaceC0011l instanceof C0005f;
                ArrayList arrayList = this.f10n;
                if (z8) {
                    arrayList.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0006g) {
                    arrayList.remove(((C0006g) interfaceC0011l).f8a);
                }
                this.f11o.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                InterfaceC0011l interfaceC0011l2 = (InterfaceC0011l) obj;
                boolean z9 = interfaceC0011l2 instanceof C0015p;
                ArrayList arrayList2 = this.f10n;
                if (z9) {
                    arrayList2.add(interfaceC0011l2);
                } else if (interfaceC0011l2 instanceof C0016q) {
                    arrayList2.remove(((C0016q) interfaceC0011l2).f19a);
                } else if (interfaceC0011l2 instanceof C0014o) {
                    arrayList2.remove(((C0014o) interfaceC0011l2).f17a);
                }
                this.f11o.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                break;
        }
        return C0900B.f3255a;
    }
}
