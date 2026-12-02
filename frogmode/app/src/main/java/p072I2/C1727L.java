package p072I2;

import android.os.Parcel;
import com.google.android.gms.internal.cast.AbstractC6753u;
import p083J5.BinderC1944p;
import p083J5.C1937i;
import p083J5.C1945q;
import p083J5.C1946r;
import p118N5.InterfaceC3191k;
import p283g6.C7516d;

/* renamed from: I2.L */
/* loaded from: classes3.dex */
public final class C1727L implements InterfaceC3191k {

    /* renamed from: m */
    public final /* synthetic */ int f6140m;

    /* renamed from: n */
    public final String[] f6141n;

    public /* synthetic */ C1727L(C1945q c1945q, String[] strArr, int i8) {
        this.f6140m = i8;
        this.f6141n = strArr;
    }

    @Override // p118N5.InterfaceC3191k
    public void accept(Object obj, Object obj2) {
        C1946r c1946r = (C1946r) obj;
        C7516d c7516d = (C7516d) obj2;
        switch (this.f6140m) {
            case 1:
                BinderC1944p binderC1944p = new BinderC1944p(1, c7516d);
                C1937i c1937i = (C1937i) c1946r.m11621e();
                Parcel m9630k0 = c1937i.m9630k0();
                AbstractC6753u.m12047d(m9630k0, binderC1944p);
                m9630k0.writeStringArray(this.f6141n);
                c1937i.m9628Q1(m9630k0, 6);
                break;
            case 2:
                BinderC1944p binderC1944p2 = new BinderC1944p(0, c7516d);
                C1937i c1937i2 = (C1937i) c1946r.m11621e();
                Parcel m9630k02 = c1937i2.m9630k0();
                AbstractC6753u.m12047d(m9630k02, binderC1944p2);
                m9630k02.writeStringArray(this.f6141n);
                c1937i2.m9628Q1(m9630k02, 5);
                break;
            default:
                BinderC1944p binderC1944p3 = new BinderC1944p(2, c7516d);
                C1937i c1937i3 = (C1937i) c1946r.m11621e();
                Parcel m9630k03 = c1937i3.m9630k0();
                AbstractC6753u.m12047d(m9630k03, binderC1944p3);
                m9630k03.writeStringArray(this.f6141n);
                c1937i3.m9628Q1(m9630k03, 7);
                break;
        }
    }

    public C1727L(String[] strArr) {
        this.f6140m = 0;
        this.f6141n = strArr;
    }
}
