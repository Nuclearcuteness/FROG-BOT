package p026D;

import java.util.ArrayList;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p264e5.AbstractC7027x0;

/* renamed from: D.d */
/* loaded from: classes3.dex */
public final class C0496d implements InterfaceC0497e {
    @Override // p026D.InterfaceC0497e
    /* renamed from: a */
    public final ArrayList mo1267a(InterfaceC6447b interfaceC6447b, int i8, int i9) {
        int mo611N = interfaceC6447b.mo611N(AbstractC7027x0.f28338b);
        int i10 = mo611N + i9;
        int i11 = i9 + i8;
        if (i10 >= i11) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(Integer.valueOf(i8));
            return arrayList;
        }
        int i12 = i11 / i10;
        ArrayList arrayList2 = new ArrayList(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList2.add(Integer.valueOf(mo611N));
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0496d)) {
            return false;
        }
        ((C0496d) obj).getClass();
        float f8 = AbstractC7027x0.f28338b;
        return C6450e.m11067b(f8, f8);
    }

    public final int hashCode() {
        return Float.floatToIntBits(AbstractC7027x0.f28338b);
    }
}
