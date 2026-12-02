package p047F3;

import java.util.Collection;
import java.util.Set;
import p041E6.C0900B;
import p050F6.C1120B;
import p059G6.C1332j;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p313j7.C8947e;
import p442z0.AbstractC12295c;

/* renamed from: F3.k */
/* loaded from: classes.dex */
public final class C1072k {

    /* renamed from: a */
    public final C6494c f3782a;

    /* renamed from: b */
    public final int[] f3783b;

    /* renamed from: c */
    public final String[] f3784c;

    /* renamed from: d */
    public final Set f3785d;

    public C1072k(C6494c c6494c, int[] iArr, String[] strArr) {
        this.f3782a = c6494c;
        this.f3783b = iArr;
        this.f3784c = strArr;
        this.f3785d = strArr.length == 0 ? C1120B.f3914m : AbstractC12295c.m19518M(strArr[0]);
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* renamed from: a */
    public final void m2149a(Set set) {
        AbstractC5444k.m9028h(set, "invalidatedTablesIds");
        int[] iArr = this.f3783b;
        int length = iArr.length;
        Collection collection = C1120B.f3914m;
        if (length != 0) {
            int i8 = 0;
            if (length != 1) {
                C1332j c1332j = new C1332j();
                int length2 = iArr.length;
                int i9 = 0;
                while (i8 < length2) {
                    int i10 = i9 + 1;
                    if (set.contains(Integer.valueOf(iArr[i8]))) {
                        c1332j.add(this.f3784c[i9]);
                    }
                    i8++;
                    i9 = i10;
                }
                collection = AbstractC12295c.m19531h(c1332j);
            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                collection = this.f3785d;
            }
        }
        if (collection.isEmpty()) {
            return;
        }
        C6494c c6494c = this.f3782a;
        ((C8947e) c6494c.f26221n).mo14943s(C0900B.f3255a);
    }
}
