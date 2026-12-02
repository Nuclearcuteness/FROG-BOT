package p044F0;

import java.util.ArrayList;
import java.util.List;
import p008B.C0242m;
import p050F6.C1119A;
import p062H0.AbstractC1349E;
import p129P.AbstractC3489c;
import p244c1.C6446a;

/* renamed from: F0.a0 */
/* loaded from: classes.dex */
public final class C1014a0 extends AbstractC1349E {

    /* renamed from: b */
    public static final C1014a0 f3650b = new C1014a0("Undefined intrinsics block and it is required");

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        boolean isEmpty = list.isEmpty();
        C1119A c1119a = C1119A.f3913m;
        if (isEmpty) {
            return interfaceC0999L.mo1534l0(C6446a.m11063j(j8), C6446a.m11062i(j8), c1119a, C1011Y.f3646n);
        }
        if (list.size() == 1) {
            AbstractC1007U mo2100d = ((InterfaceC0996I) list.get(0)).mo2100d(j8);
            return interfaceC0999L.mo1534l0(AbstractC3489c.m6433M(mo2100d.f3638m, j8), AbstractC3489c.m6432L(mo2100d.f3639n, j8), c1119a, new C0242m(mo2100d, 4));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(((InterfaceC0996I) list.get(i8)).mo2100d(j8));
        }
        int size2 = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size2; i11++) {
            AbstractC1007U abstractC1007U = (AbstractC1007U) arrayList.get(i11);
            i9 = Math.max(abstractC1007U.f3638m, i9);
            i10 = Math.max(abstractC1007U.f3639n, i10);
        }
        return interfaceC0999L.mo1534l0(AbstractC3489c.m6433M(i9, j8), AbstractC3489c.m6432L(i10, j8), c1119a, new C1012Z(0, arrayList, false));
    }
}
