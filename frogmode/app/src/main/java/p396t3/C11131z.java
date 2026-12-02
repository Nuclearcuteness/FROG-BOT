package p396t3;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import p172U1.BinderC4685f;
import p172U1.C4662M;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;

/* renamed from: t3.z */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11131z implements InterfaceC11037Q {

    /* renamed from: m */
    public final /* synthetic */ int f47384m;

    /* renamed from: n */
    public final /* synthetic */ C11046V f47385n;

    /* renamed from: o */
    public final /* synthetic */ List f47386o;

    public /* synthetic */ C11131z(C11046V c11046v, List list, int i8) {
        this.f47384m = i8;
        this.f47385n = c11046v;
        this.f47386o = list;
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public final void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        List list = this.f47386o;
        int i9 = 0;
        C11046V c11046v = this.f47385n;
        int i10 = this.f47384m;
        c11046v.getClass();
        switch (i10) {
            case 0:
                C8316O c8316o = AbstractC8318Q.f35904n;
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i11 = 0;
                while (i9 < list.size()) {
                    Bundle m7715c = ((C4662M) list.get(i9)).m7715c(true);
                    int i12 = i11 + 1;
                    int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                    if (m13903g > objArr.length) {
                        objArr = Arrays.copyOf(objArr, m13903g);
                    }
                    objArr[i11] = m7715c;
                    i9++;
                    i11 = i12;
                }
                interfaceC11095n.mo18282z(c11046v.f46947c, i8, new BinderC4685f(AbstractC8318Q.m13920n(i11, objArr)));
                break;
            default:
                C8316O c8316o2 = AbstractC8318Q.f35904n;
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr2 = new Object[4];
                int i13 = 0;
                while (i9 < list.size()) {
                    Bundle m7715c2 = ((C4662M) list.get(i9)).m7715c(true);
                    int i14 = i13 + 1;
                    int m13903g2 = AbstractC8312K.m13903g(objArr2.length, i14);
                    if (m13903g2 > objArr2.length) {
                        objArr2 = Arrays.copyOf(objArr2, m13903g2);
                    }
                    objArr2[i13] = m7715c2;
                    i9++;
                    i13 = i14;
                }
                interfaceC11095n.mo18241Q(c11046v.f46947c, i8, new BinderC4685f(AbstractC8318Q.m13920n(i13, objArr2)), true);
                break;
        }
    }
}
