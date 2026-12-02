package p112N;

import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.C1012Z;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;

/* renamed from: N.I */
/* loaded from: classes3.dex */
public final class C3112I implements InterfaceC0997J {

    /* renamed from: a */
    public static final C3112I f11142a = new C3112I();

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer num = 0;
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(((InterfaceC0996I) list.get(i8)).mo2100d(j8));
        }
        int size2 = arrayList.size();
        Integer num2 = num;
        for (int i9 = 0; i9 < size2; i9++) {
            num2 = Integer.valueOf(Math.max(num2.intValue(), ((AbstractC1007U) arrayList.get(i9)).f3638m));
        }
        int intValue = num2.intValue();
        int size3 = arrayList.size();
        for (int i10 = 0; i10 < size3; i10++) {
            num = Integer.valueOf(Math.max(num.intValue(), ((AbstractC1007U) arrayList.get(i10)).f3639n));
        }
        return interfaceC0999L.mo1534l0(intValue, num.intValue(), C1119A.f3913m, new C1012Z(2, arrayList, false));
    }
}
