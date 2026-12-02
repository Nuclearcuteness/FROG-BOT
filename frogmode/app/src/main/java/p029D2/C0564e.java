package p029D2;

import android.content.Context;
import java.util.Arrays;
import p172U1.C4708q0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: D2.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0564e implements InterfaceC0577r, InterfaceC0556B {

    /* renamed from: m */
    public final /* synthetic */ C0572m f1974m;

    public /* synthetic */ C0564e(C0572m c0572m) {
        this.f1974m = c0572m;
    }

    @Override // p029D2.InterfaceC0556B
    /* renamed from: b */
    public C0580u mo1372b(Context context) {
        C0580u c0580u = new C0580u(context);
        c0580u.mo1380i(this.f1974m);
        return c0580u;
    }

    @Override // p029D2.InterfaceC0577r
    /* renamed from: d */
    public C8354n0 mo90d(int i8, C4708q0 c4708q0, int[] iArr) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i9 = 0;
        int i10 = 0;
        while (i9 < c4708q0.f18449a) {
            int i11 = i8;
            C4708q0 c4708q02 = c4708q0;
            C0569j c0569j = new C0569j(i11, c4708q02, i9, this.f1974m, iArr[i9]);
            int i12 = i10 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i10] = c0569j;
            i9++;
            i10 = i12;
            i8 = i11;
            c4708q0 = c4708q02;
        }
        return AbstractC8318Q.m13920n(i10, objArr);
    }
}
