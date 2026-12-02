package p415w;

import p035E.C0667Y;
import p043F.C0972k;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1394m;
import p195W6.C5457x;
import p295i0.AbstractC7737p;

/* renamed from: w.P */
/* loaded from: classes.dex */
public final class C11646P extends AbstractC7737p implements InterfaceC1394m, InterfaceC1387i0 {

    /* renamed from: A */
    public boolean f49349A;

    /* renamed from: z */
    public C0667Y f49350z;

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        C5457x c5457x = new C5457x();
        AbstractC1382g.m3013n(this, new C0972k(c5457x, 9, this));
        C0667Y c0667y = (C0667Y) c5457x.f22113m;
        if (this.f49349A) {
            C0667Y c0667y2 = this.f49350z;
            if (c0667y2 != null) {
                c0667y2.m1538b();
            }
            if (c0667y != null) {
                c0667y.m1537a();
            } else {
                c0667y = null;
            }
            this.f49350z = c0667y;
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: s0 */
    public final void mo891s0() {
        C0667Y c0667y = this.f49350z;
        if (c0667y != null) {
            c0667y.m1538b();
        }
        this.f49350z = null;
    }
}
