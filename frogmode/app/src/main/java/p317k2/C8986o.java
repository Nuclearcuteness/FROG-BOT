package p317k2;

import java.util.List;

/* renamed from: k2.o */
/* loaded from: classes3.dex */
public final class C8986o extends AbstractC8985n {

    /* renamed from: j */
    public final List f37626j;

    public C8986o(C8981j c8981j, long j8, long j9, long j10, long j11, List list, long j12, List list2, long j13, long j14) {
        super(c8981j, j8, j9, j10, j11, list, j12, j13, j14);
        this.f37626j = list2;
    }

    @Override // p317k2.AbstractC8985n
    /* renamed from: d */
    public final long mo15079d(long j8) {
        return this.f37626j.size();
    }

    @Override // p317k2.AbstractC8985n
    /* renamed from: h */
    public final C8981j mo15083h(C8982k c8982k, long j8) {
        return (C8981j) this.f37626j.get((int) (j8 - this.f37620d));
    }

    @Override // p317k2.AbstractC8985n
    /* renamed from: i */
    public final boolean mo15084i() {
        return true;
    }
}
