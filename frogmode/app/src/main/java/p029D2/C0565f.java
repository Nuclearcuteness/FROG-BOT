package p029D2;

import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.Arrays;
import p172U1.C4708q0;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p270f2.RunnableC7125f0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p339m6.C10162B;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p396t3.C11028L0;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.InterfaceC11026K0;

/* renamed from: D2.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0565f implements InterfaceC0577r, InterfaceC11026K0 {

    /* renamed from: m */
    public final /* synthetic */ Object f1975m;

    /* renamed from: n */
    public final /* synthetic */ Object f1976n;

    /* renamed from: o */
    public final /* synthetic */ Cloneable f1977o;

    /* renamed from: p */
    public final /* synthetic */ Parcelable f1978p;

    public /* synthetic */ C0565f(Object obj, Object obj2, Cloneable cloneable, Parcelable parcelable) {
        this.f1975m = obj;
        this.f1976n = obj2;
        this.f1977o = cloneable;
        this.f1978p = parcelable;
    }

    @Override // p396t3.InterfaceC11026K0
    /* renamed from: a */
    public void mo88a(C11114t0 c11114t0) {
        C11028L0 c11028l0 = (C11028L0) this.f1975m;
        Bundle bundle = (Bundle) this.f1977o;
        if (bundle == null) {
            c11028l0.getClass();
            bundle = Bundle.EMPTY;
        }
        InterfaceFutureC10167G m18006o = c11028l0.f46873h.m18006o(c11114t0, (C11112s1) this.f1976n, bundle);
        ResultReceiver resultReceiver = (ResultReceiver) this.f1978p;
        if (resultReceiver != null) {
            ((C10162B) m18006o).mo11832c(new RunnableC7125f0(m18006o, 27, resultReceiver), EnumC10198w.f43564m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    @Override // p029D2.InterfaceC0577r
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8354n0 mo90d(int i8, C4708q0 c4708q0, int[] iArr) {
        int i9;
        int i10;
        int i11;
        int i12;
        Point point;
        int i13;
        int i14;
        C4708q0 c4708q02 = c4708q0;
        int i15 = ((int[]) this.f1977o)[i8];
        C0572m c0572m = (C0572m) this.f1975m;
        Point point2 = (Point) this.f1978p;
        int i16 = point2 != null ? point2.x : c0572m.f18670i;
        int i17 = point2 != null ? point2.y : c0572m.f18671j;
        boolean z8 = c0572m.f18673l;
        if (i16 == Integer.MAX_VALUE || i17 == Integer.MAX_VALUE) {
            i9 = Integer.MAX_VALUE;
        } else {
            int i18 = Integer.MAX_VALUE;
            for (int i19 = 0; i19 < c4708q02.f18449a; i19++) {
                C4711s c4711s = c4708q02.f18452d[i19];
                int i20 = c4711s.f18571u;
                if (i20 > 0 && (i10 = c4711s.f18572v) > 0) {
                    if (z8) {
                        if ((i20 > i10) != (i16 > i17)) {
                            i12 = i17;
                            i11 = i16;
                            int i21 = i20 * i11;
                            int i22 = i10 * i12;
                            point = i21 < i22 ? new Point(i12, AbstractC5617G.m9292f(i22, i20)) : new Point(AbstractC5617G.m9292f(i21, i10), i11);
                            i13 = c4711s.f18571u;
                            i14 = i13 * i10;
                            if (i13 >= ((int) (point.x * 0.98f)) && i10 >= ((int) (point.y * 0.98f)) && i14 < i18) {
                                i18 = i14;
                            }
                        }
                    }
                    i11 = i17;
                    i12 = i16;
                    int i212 = i20 * i11;
                    int i222 = i10 * i12;
                    if (i212 < i222) {
                    }
                    i13 = c4711s.f18571u;
                    i14 = i13 * i10;
                    if (i13 >= ((int) (point.x * 0.98f))) {
                        i18 = i14;
                    }
                }
            }
            i9 = i18;
        }
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i23 = 0;
        int i24 = 0;
        while (i23 < c4708q02.f18449a) {
            int m7811b = c4708q02.f18452d[i23].m7811b();
            C0579t c0579t = new C0579t(i8, c4708q02, i23, c0572m, iArr[i23], (String) this.f1976n, i15, i9 == Integer.MAX_VALUE || (m7811b != -1 && m7811b <= i9));
            int i25 = i24 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i25);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i24] = c0579t;
            i23++;
            i24 = i25;
            c4708q02 = c4708q0;
        }
        return AbstractC8318Q.m13920n(i24, objArr);
    }
}
