package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.U3 */
/* loaded from: classes2.dex */
public final class C8689U3 extends AbstractC8721b {

    /* renamed from: j */
    public final AbstractC8715a f36727j;

    /* renamed from: k */
    public final IntFunction f36728k;

    /* renamed from: l */
    public final boolean f36729l;

    /* renamed from: m */
    public long f36730m;

    /* renamed from: n */
    public boolean f36731n;

    /* renamed from: o */
    public volatile boolean f36732o;

    @Override // p304j$.util.stream.AbstractC8721b
    /* renamed from: f */
    public final void mo14540f() {
        this.f36810i = true;
        if (this.f36729l && this.f36732o) {
            mo14574d(AbstractC8808s1.m14626H(this.f36727j.mo14559H()));
        }
    }

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object m14624F;
        AbstractC8731d abstractC8731d = this.f36826d;
        if (abstractC8731d != null) {
            this.f36731n = ((C8689U3) abstractC8731d).f36731n | ((C8689U3) this.f36827e).f36731n;
            if (this.f36729l && this.f36810i) {
                this.f36730m = 0L;
                m14624F = AbstractC8808s1.m14626H(this.f36727j.mo14559H());
            } else {
                if (this.f36729l) {
                    C8689U3 c8689u3 = (C8689U3) this.f36826d;
                    if (c8689u3.f36731n) {
                        this.f36730m = c8689u3.f36730m;
                        m14624F = (InterfaceC8602D0) c8689u3.m14576i();
                    }
                }
                C8689U3 c8689u32 = (C8689U3) this.f36826d;
                long j8 = c8689u32.f36730m;
                C8689U3 c8689u33 = (C8689U3) this.f36827e;
                this.f36730m = j8 + c8689u33.f36730m;
                if (c8689u32.f36730m == 0) {
                    m14624F = (InterfaceC8602D0) c8689u33.m14576i();
                } else if (c8689u33.f36730m == 0) {
                    m14624F = (InterfaceC8602D0) c8689u32.m14576i();
                } else {
                    m14624F = AbstractC8808s1.m14624F(this.f36727j.mo14559H(), (InterfaceC8602D0) ((C8689U3) this.f36826d).m14576i(), (InterfaceC8602D0) ((C8689U3) this.f36827e).m14576i());
                }
            }
            mo14574d(m14624F);
        }
        this.f36732o = true;
        super.onCompletion(countedCompleter);
    }

    public C8689U3(AbstractC8715a abstractC8715a, AbstractC8715a abstractC8715a2, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC8715a2, spliterator);
        this.f36727j = abstractC8715a;
        this.f36728k = intFunction;
        this.f36729l = EnumC8693V2.ORDERED.m14545t(abstractC8715a2.f36797f);
    }

    public C8689U3(C8689U3 c8689u3, Spliterator spliterator) {
        super(c8689u3, spliterator);
        this.f36727j = c8689u3.f36727j;
        this.f36728k = c8689u3.f36728k;
        this.f36729l = c8689u3.f36729l;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public final AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8689U3(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8721b
    /* renamed from: h */
    public final Object mo14503h() {
        return AbstractC8808s1.m14626H(this.f36727j.mo14559H());
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: a */
    public final Object mo14501a() {
        InterfaceC8822v0 mo14560I = this.f36823a.mo14560I(-1L, this.f36728k);
        InterfaceC8754h2 mo14472M = this.f36727j.mo14472M(this.f36823a.f36797f, mo14560I);
        AbstractC8715a abstractC8715a = this.f36823a;
        boolean m14563A = abstractC8715a.m14563A(this.f36824b, abstractC8715a.m14571R(mo14472M));
        this.f36731n = m14563A;
        if (m14563A) {
            m14575g();
        }
        InterfaceC8602D0 mo14527a = mo14560I.mo14527a();
        this.f36730m = mo14527a.count();
        return mo14527a;
    }
}
