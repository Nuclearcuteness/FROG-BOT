package p125O4;

import java.util.TreeSet;
import p093K6.C2715b;
import p195W6.AbstractC5444k;
import p236b2.AbstractC6325k;
import p236b2.C6336v;
import p236b2.C6337w;
import p236b2.InterfaceC6316b;
import p236b2.InterfaceC6321g;

/* renamed from: O4.G2 */
/* loaded from: classes3.dex */
public final class C3277G2 implements InterfaceC6321g {

    /* renamed from: a */
    public long f11814a = 268435456;

    /* renamed from: b */
    public final TreeSet f11815b = new TreeSet(new C3273F2(0, new C2715b(2)));

    /* renamed from: c */
    public long f11816c;

    @Override // p236b2.InterfaceC6321g
    /* renamed from: a */
    public final void mo5844a(C6336v c6336v, C6337w c6337w) {
        this.f11815b.add(c6337w);
        this.f11816c += c6337w.f25548o;
        m5849f(c6336v, 0L);
    }

    @Override // p236b2.InterfaceC6321g
    /* renamed from: b */
    public final boolean mo5845b() {
        return true;
    }

    @Override // p236b2.InterfaceC6321g
    /* renamed from: c */
    public final void mo5846c(C6336v c6336v, C6337w c6337w, C6337w c6337w2) {
        mo5848e(c6336v, c6337w);
        mo5844a(c6336v, c6337w2);
    }

    @Override // p236b2.InterfaceC6321g
    /* renamed from: d */
    public final void mo5847d(C6336v c6336v, String str, long j8) {
        AbstractC5444k.m9028h(str, "key");
        if (j8 != -1) {
            m5849f(c6336v, j8);
        }
    }

    @Override // p236b2.InterfaceC6321g
    /* renamed from: e */
    public final void mo5848e(C6336v c6336v, AbstractC6325k abstractC6325k) {
        AbstractC5444k.m9028h(abstractC6325k, "span");
        this.f11815b.remove(abstractC6325k);
        this.f11816c -= abstractC6325k.f25548o;
    }

    /* renamed from: f */
    public final void m5849f(InterfaceC6316b interfaceC6316b, long j8) {
        while (this.f11816c + j8 > this.f11814a && !this.f11815b.isEmpty()) {
            AbstractC6325k abstractC6325k = (AbstractC6325k) this.f11815b.first();
            C6336v c6336v = (C6336v) interfaceC6316b;
            synchronized (c6336v) {
                c6336v.m10928o(abstractC6325k);
            }
        }
    }
}
