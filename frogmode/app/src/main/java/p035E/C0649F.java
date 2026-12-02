package p035E;

import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.ArrayList;
import p009B0.C0307x;
import p062H0.C1353I;
import p062H0.InterfaceC1400p;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10108l;
import p377r0.C10740b;
import p385s0.C10849c;

/* renamed from: E.F */
/* loaded from: classes.dex */
public final class C0649F extends AbstractC7737p implements InterfaceC1400p {

    /* renamed from: z */
    public C6080a f2309z;

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        ArrayList arrayList = this.f2309z.f24431i;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0647D c0647d = (C0647D) arrayList.get(i8);
            C10849c c10849c = c0647d.f2303l;
            if (c10849c != null) {
                long j8 = c0647d.f2302k;
                long j9 = c10849c.f46147s;
                float f8 = ((int) (j8 >> 32)) - ((int) (j9 >> 32));
                float f9 = ((int) (j8 & 4294967295L)) - ((int) (4294967295L & j9));
                C10740b c10740b = c1353i.f4678m;
                ((C0307x) c10740b.f45701n.f26214n).m724P(f8, f9);
                try {
                    AbstractC10108l.m16121X(c1353i, c10849c);
                } finally {
                    ((C0307x) c10740b.f45701n.f26214n).m724P(-f8, -f9);
                }
            }
        }
        c1353i.m2900a();
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0649F) && AbstractC5444k.m9023c(this.f2309z, ((C0649F) obj).f2309z);
    }

    public final int hashCode() {
        return this.f2309z.hashCode();
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        this.f2309z.f24432j = this;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        this.f2309z.m10237f();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f2309z + ')';
    }
}
