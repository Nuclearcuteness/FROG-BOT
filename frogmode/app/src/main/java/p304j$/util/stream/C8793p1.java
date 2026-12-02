package p304j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.p1 */
/* loaded from: classes2.dex */
public final class C8793p1 extends C8673R2 implements InterfaceC8602D0, InterfaceC8822v0 {
    @Override // p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8602D0 mo14527a() {
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14662w(this, j8, j9, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final /* synthetic */ int mo14493r() {
        return 0;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8602D0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final void mo14491j(Object[] objArr, int i8) {
        long j8 = i8;
        long count = count() + j8;
        if (count > objArr.length || count < j8) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f36815c == 0) {
            System.arraycopy(this.f36709e, 0, objArr, i8, this.f36814b);
            return;
        }
        for (int i9 = 0; i9 < this.f36815c; i9++) {
            Object[] objArr2 = this.f36710f[i9];
            System.arraycopy(objArr2, 0, objArr, i8, objArr2.length);
            i8 += this.f36710f[i9].length;
        }
        int i10 = this.f36814b;
        if (i10 > 0) {
            System.arraycopy(this.f36709e, 0, objArr, i8, i10);
        }
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final Object[] mo14492p(IntFunction intFunction) {
        long count = count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        mo14491j(objArr, 0);
        return objArr;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        clear();
        m14531s(j8);
    }
}
