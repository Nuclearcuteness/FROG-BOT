package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.T3 */
/* loaded from: classes2.dex */
public final class C8684T3 extends AbstractC8731d {

    /* renamed from: h */
    public final AbstractC8715a f36717h;

    /* renamed from: i */
    public final IntFunction f36718i;

    /* renamed from: j */
    public final boolean f36719j;

    /* renamed from: k */
    public long f36720k;

    /* renamed from: l */
    public long f36721l;

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC8731d abstractC8731d = this.f36826d;
        if (abstractC8731d != null) {
            if (this.f36719j) {
                C8684T3 c8684t3 = (C8684T3) abstractC8731d;
                long j8 = c8684t3.f36721l;
                this.f36721l = j8;
                if (j8 == c8684t3.f36720k) {
                    this.f36721l = j8 + ((C8684T3) this.f36827e).f36721l;
                }
            }
            C8684T3 c8684t32 = (C8684T3) abstractC8731d;
            long j9 = c8684t32.f36720k;
            C8684T3 c8684t33 = (C8684T3) this.f36827e;
            this.f36720k = j9 + c8684t33.f36720k;
            InterfaceC8602D0 m14624F = c8684t32.f36720k == 0 ? (InterfaceC8602D0) c8684t33.f36828f : c8684t33.f36720k == 0 ? (InterfaceC8602D0) c8684t32.f36828f : AbstractC8808s1.m14624F(this.f36717h.mo14559H(), (InterfaceC8602D0) ((C8684T3) this.f36826d).f36828f, (InterfaceC8602D0) ((C8684T3) this.f36827e).f36828f);
            if (m14578b() && this.f36719j) {
                m14624F = m14624F.mo14490i(this.f36721l, m14624F.count(), this.f36718i);
            }
            this.f36828f = m14624F;
        }
        super.onCompletion(countedCompleter);
    }

    public C8684T3(AbstractC8715a abstractC8715a, AbstractC8715a abstractC8715a2, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC8715a2, spliterator);
        this.f36717h = abstractC8715a;
        this.f36718i = intFunction;
        this.f36719j = EnumC8693V2.ORDERED.m14545t(abstractC8715a2.f36797f);
    }

    public C8684T3(C8684T3 c8684t3, Spliterator spliterator) {
        super(c8684t3, spliterator);
        this.f36717h = c8684t3.f36717h;
        this.f36718i = c8684t3.f36718i;
        this.f36719j = c8684t3.f36719j;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public final AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8684T3(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: a */
    public final Object mo14501a() {
        long j8;
        boolean m14578b = m14578b();
        if (!m14578b && this.f36719j) {
            EnumC8693V2 enumC8693V2 = EnumC8693V2.SIZED;
            AbstractC8715a abstractC8715a = this.f36717h;
            int i8 = abstractC8715a.f36794c;
            int i9 = enumC8693V2.f36759e;
            if ((i8 & i9) == i9) {
                j8 = abstractC8715a.m14567F(this.f36824b);
                InterfaceC8822v0 mo14560I = this.f36823a.mo14560I(j8, this.f36718i);
                InterfaceC8679S3 mo14496j = ((InterfaceC8674R3) this.f36717h).mo14496j(mo14560I, (this.f36719j || m14578b) ? false : true);
                this.f36823a.m14570Q(this.f36824b, mo14496j);
                InterfaceC8602D0 mo14527a = mo14560I.mo14527a();
                this.f36720k = mo14527a.count();
                this.f36721l = mo14496j.mo14495g();
                return mo14527a;
            }
        }
        j8 = -1;
        InterfaceC8822v0 mo14560I2 = this.f36823a.mo14560I(j8, this.f36718i);
        InterfaceC8679S3 mo14496j2 = ((InterfaceC8674R3) this.f36717h).mo14496j(mo14560I2, (this.f36719j || m14578b) ? false : true);
        this.f36823a.m14570Q(this.f36824b, mo14496j2);
        InterfaceC8602D0 mo14527a2 = mo14560I2.mo14527a();
        this.f36720k = mo14527a2.count();
        this.f36721l = mo14496j2.mo14495g();
        return mo14527a2;
    }
}
