package p304j$.util.stream;

import java.util.function.IntFunction;
import p304j$.util.InterfaceC8512G;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.l2 */
/* loaded from: classes2.dex */
public final class C8774l2 extends AbstractC8705Y {

    /* renamed from: m */
    public final /* synthetic */ long f36881m;

    /* renamed from: n */
    public final /* synthetic */ long f36882n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8774l2(AbstractC8710Z abstractC8710Z, int i8, long j8, long j9) {
        super(abstractC8710Z, i8, 0);
        this.f36881m = j8;
        this.f36882n = j9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public final Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        long m14567F = abstractC8715a.m14567F(spliterator);
        long j8 = this.f36882n;
        if (m14567F > 0 && spliterator.hasCharacteristics(16384)) {
            InterfaceC8512G interfaceC8512G = (InterfaceC8512G) abstractC8715a.m14572S(spliterator);
            long j9 = this.f36881m;
            return new C8780m3(interfaceC8512G, j9, AbstractC8808s1.m14619A(j9, j8));
        }
        if (EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f)) {
            return ((InterfaceC8602D0) new C8804r2(this, abstractC8715a, spliterator, new C8675S(22), this.f36881m, this.f36882n).invoke()).spliterator();
        }
        InterfaceC8512G interfaceC8512G2 = (InterfaceC8512G) abstractC8715a.m14572S(spliterator);
        long j10 = this.f36881m;
        if (j10 <= m14567F) {
            long j11 = m14567F - j10;
            if (j8 >= 0) {
                j11 = Math.min(j8, j11);
            }
            j8 = j11;
            j10 = 0;
        }
        return new C8810s3(interfaceC8512G2, j10, j8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        long j8;
        long j9;
        long m14567F = abstractC8715a.m14567F(spliterator);
        if (m14567F <= 0 || !spliterator.hasCharacteristics(16384)) {
            if (!EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f)) {
                InterfaceC8512G interfaceC8512G = (InterfaceC8512G) abstractC8715a.m14572S(spliterator);
                long j10 = this.f36881m;
                long j11 = this.f36882n;
                if (j10 <= m14567F) {
                    long j12 = m14567F - j10;
                    j8 = j11 >= 0 ? Math.min(j11, j12) : j12;
                    j9 = 0;
                } else {
                    j8 = j11;
                    j9 = j10;
                }
                return AbstractC8808s1.m14622D(this, new C8810s3(interfaceC8512G, j9, j8), true);
            }
            return (InterfaceC8602D0) new C8804r2(this, abstractC8715a, spliterator, intFunction, this.f36881m, this.f36882n).invoke();
        }
        AbstractC8715a abstractC8715a2 = abstractC8715a;
        while (abstractC8715a2.f36796e > 0) {
            abstractC8715a2 = abstractC8715a2.f36793b;
        }
        return AbstractC8808s1.m14622D(abstractC8715a, AbstractC8808s1.m14664y(abstractC8715a2.mo14559H(), spliterator, this.f36881m, this.f36882n), true);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        return new C8769k2(this, interfaceC8754h2);
    }
}
