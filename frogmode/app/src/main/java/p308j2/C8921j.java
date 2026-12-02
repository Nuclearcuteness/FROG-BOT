package p308j2;

import p011B2.AbstractC0318b;
import p435y2.C12060b;

/* renamed from: j2.j */
/* loaded from: classes3.dex */
public final class C8921j extends AbstractC0318b {

    /* renamed from: p */
    public final /* synthetic */ int f37351p = 0;

    /* renamed from: q */
    public final Object f37352q;

    public C8921j(C12060b c12060b, int i8) {
        super(i8, c12060b.f50866k - 1);
        this.f37352q = c12060b;
    }

    @Override // p011B2.InterfaceC0329m
    /* renamed from: a */
    public final long mo839a() {
        switch (this.f37351p) {
            case 0:
                m806b();
                return ((C8920i) this.f37352q).m14877e(this.f1014o);
            default:
                return ((C12060b) this.f37352q).m19222c((int) this.f1014o) + mo840h();
        }
    }

    @Override // p011B2.InterfaceC0329m
    /* renamed from: h */
    public final long mo840h() {
        switch (this.f37351p) {
            case 0:
                m806b();
                return ((C8920i) this.f37352q).m14878f(this.f1014o);
            default:
                m806b();
                return ((C12060b) this.f37352q).f50870o[(int) this.f1014o];
        }
    }

    public C8921j(C8920i c8920i, long j8, long j9) {
        super(j8, j9);
        this.f37352q = c8920i;
    }
}
