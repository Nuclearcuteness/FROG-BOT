package p280g3;

import p271f3.C7165i;

/* renamed from: g3.g */
/* loaded from: classes3.dex */
public final class C7482g extends C7165i implements Comparable {

    /* renamed from: w */
    public long f30869w;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C7482g c7482g = (C7482g) obj;
        if (m9532d(4) != c7482g.m9532d(4)) {
            return m9532d(4) ? 1 : -1;
        }
        long j8 = this.f27788s - c7482g.f27788s;
        if (j8 == 0) {
            j8 = this.f30869w - c7482g.f30869w;
            if (j8 == 0) {
                return 0;
            }
        }
        return j8 > 0 ? 1 : -1;
    }
}
