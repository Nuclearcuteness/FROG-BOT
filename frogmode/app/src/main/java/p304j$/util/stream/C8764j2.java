package p304j$.util.stream;

import java.util.function.IntFunction;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.j2 */
/* loaded from: classes2.dex */
public final class C8764j2 extends AbstractC8707Y1 {

    /* renamed from: m */
    public final /* synthetic */ long f36863m;

    /* renamed from: n */
    public final /* synthetic */ long f36864n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8764j2(AbstractC8712Z1 abstractC8712Z1, int i8, long j8, long j9) {
        super(abstractC8712Z1, i8, 0);
        this.f36863m = j8;
        this.f36864n = j9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public final Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        long m14567F = abstractC8715a.m14567F(spliterator);
        long j8 = this.f36864n;
        if (m14567F > 0 && spliterator.hasCharacteristics(16384)) {
            Spliterator m14572S = abstractC8715a.m14572S(spliterator);
            long j9 = this.f36863m;
            return new C8795p3(m14572S, j9, AbstractC8808s1.m14619A(j9, j8));
        }
        if (EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f)) {
            return ((InterfaceC8602D0) new C8804r2(this, abstractC8715a, spliterator, new C8675S(13), this.f36863m, this.f36864n).invoke()).spliterator();
        }
        Spliterator m14572S2 = abstractC8715a.m14572S(spliterator);
        long j10 = this.f36863m;
        if (j10 <= m14567F) {
            long j11 = m14567F - j10;
            if (j8 >= 0) {
                j11 = Math.min(j8, j11);
            }
            j8 = j11;
            j10 = 0;
        }
        return new C8825v3(m14572S2, j10, j8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        long j8;
        long j9;
        long m14567F = abstractC8715a.m14567F(spliterator);
        if (m14567F <= 0 || !spliterator.hasCharacteristics(16384)) {
            if (!EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f)) {
                Spliterator m14572S = abstractC8715a.m14572S(spliterator);
                long j10 = this.f36863m;
                long j11 = this.f36864n;
                if (j10 <= m14567F) {
                    long j12 = m14567F - j10;
                    j8 = j11 >= 0 ? Math.min(j11, j12) : j12;
                    j9 = 0;
                } else {
                    j8 = j11;
                    j9 = j10;
                }
                return AbstractC8808s1.m14620B(this, new C8825v3(m14572S, j9, j8), true, intFunction);
            }
            return (InterfaceC8602D0) new C8804r2(this, abstractC8715a, spliterator, intFunction, this.f36863m, this.f36864n).invoke();
        }
        AbstractC8715a abstractC8715a2 = abstractC8715a;
        while (abstractC8715a2.f36796e > 0) {
            abstractC8715a2 = abstractC8715a2.f36793b;
        }
        return AbstractC8808s1.m14620B(abstractC8715a, AbstractC8808s1.m14664y(abstractC8715a2.mo14559H(), spliterator, this.f36863m, this.f36864n), true, intFunction);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        return new C8759i2(this, interfaceC8754h2);
    }
}
