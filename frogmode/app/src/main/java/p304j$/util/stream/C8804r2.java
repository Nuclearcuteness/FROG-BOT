package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.r2 */
/* loaded from: classes2.dex */
public final class C8804r2 extends AbstractC8721b {

    /* renamed from: j */
    public final AbstractC8715a f36927j;

    /* renamed from: k */
    public final IntFunction f36928k;

    /* renamed from: l */
    public final long f36929l;

    /* renamed from: m */
    public final long f36930m;

    /* renamed from: n */
    public long f36931n;

    /* renamed from: o */
    public volatile boolean f36932o;

    @Override // p304j$.util.stream.AbstractC8721b
    /* renamed from: f */
    public final void mo14540f() {
        this.f36810i = true;
        if (this.f36932o) {
            mo14574d(AbstractC8808s1.m14626H(this.f36927j.mo14559H()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ea, code lost:
    
        if (r2 >= r0) goto L52;
     */
    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        C8804r2 c8804r2;
        InterfaceC8602D0 m14626H;
        AbstractC8731d abstractC8731d = this.f36826d;
        if (!(abstractC8731d == null)) {
            this.f36931n = ((C8804r2) abstractC8731d).f36931n + ((C8804r2) this.f36827e).f36931n;
            if (this.f36810i) {
                this.f36931n = 0L;
                m14626H = AbstractC8808s1.m14626H(this.f36927j.mo14559H());
            } else {
                m14626H = this.f36931n == 0 ? AbstractC8808s1.m14626H(this.f36927j.mo14559H()) : ((C8804r2) this.f36826d).f36931n == 0 ? (InterfaceC8602D0) ((C8804r2) this.f36827e).m14576i() : AbstractC8808s1.m14624F(this.f36927j.mo14559H(), (InterfaceC8602D0) ((C8804r2) this.f36826d).m14576i(), (InterfaceC8602D0) ((C8804r2) this.f36827e).m14576i());
            }
            InterfaceC8602D0 interfaceC8602D0 = m14626H;
            if (m14578b()) {
                interfaceC8602D0 = interfaceC8602D0.mo14490i(this.f36929l, this.f36930m >= 0 ? Math.min(interfaceC8602D0.count(), this.f36929l + this.f36930m) : this.f36931n, this.f36928k);
            }
            mo14574d(interfaceC8602D0);
            this.f36932o = true;
        }
        if (this.f36930m >= 0 && !m14578b()) {
            long j8 = this.f36929l + this.f36930m;
            long m14615j = this.f36932o ? this.f36931n : m14615j(j8);
            if (m14615j < j8) {
                C8804r2 c8804r22 = (C8804r2) ((AbstractC8731d) getCompleter());
                C8804r2 c8804r23 = this;
                while (true) {
                    if (c8804r22 != null) {
                        if (c8804r23 == c8804r22.f36827e && (c8804r2 = (C8804r2) c8804r22.f36826d) != null) {
                            long m14615j2 = c8804r2.m14615j(j8) + m14615j;
                            if (m14615j2 >= j8) {
                                break;
                            } else {
                                m14615j = m14615j2;
                            }
                        }
                        c8804r23 = c8804r22;
                        c8804r22 = (C8804r2) ((AbstractC8731d) c8804r22.getCompleter());
                    }
                }
            }
            m14575g();
        }
        super.onCompletion(countedCompleter);
    }

    public C8804r2(AbstractC8715a abstractC8715a, AbstractC8715a abstractC8715a2, Spliterator spliterator, IntFunction intFunction, long j8, long j9) {
        super(abstractC8715a2, spliterator);
        this.f36927j = abstractC8715a;
        this.f36928k = intFunction;
        this.f36929l = j8;
        this.f36930m = j9;
    }

    public C8804r2(C8804r2 c8804r2, Spliterator spliterator) {
        super(c8804r2, spliterator);
        this.f36927j = c8804r2.f36927j;
        this.f36928k = c8804r2.f36928k;
        this.f36929l = c8804r2.f36929l;
        this.f36930m = c8804r2.f36930m;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public final AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8804r2(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8721b
    /* renamed from: h */
    public final Object mo14503h() {
        return AbstractC8808s1.m14626H(this.f36927j.mo14559H());
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: a */
    public final Object mo14501a() {
        if (m14578b()) {
            EnumC8693V2 enumC8693V2 = EnumC8693V2.SIZED;
            AbstractC8715a abstractC8715a = this.f36927j;
            int i8 = abstractC8715a.f36794c;
            int i9 = enumC8693V2.f36759e;
            InterfaceC8822v0 mo14560I = this.f36927j.mo14560I((i8 & i9) == i9 ? abstractC8715a.m14567F(this.f36824b) : -1L, this.f36928k);
            InterfaceC8754h2 mo14472M = this.f36927j.mo14472M(this.f36823a.f36797f, mo14560I);
            AbstractC8715a abstractC8715a2 = this.f36823a;
            abstractC8715a2.m14563A(this.f36824b, abstractC8715a2.m14571R(mo14472M));
            return mo14560I.mo14527a();
        }
        InterfaceC8822v0 mo14560I2 = this.f36927j.mo14560I(-1L, this.f36928k);
        if (this.f36929l == 0) {
            InterfaceC8754h2 mo14472M2 = this.f36927j.mo14472M(this.f36823a.f36797f, mo14560I2);
            AbstractC8715a abstractC8715a3 = this.f36823a;
            abstractC8715a3.m14563A(this.f36824b, abstractC8715a3.m14571R(mo14472M2));
        } else {
            this.f36823a.m14570Q(this.f36824b, mo14560I2);
        }
        InterfaceC8602D0 mo14527a = mo14560I2.mo14527a();
        this.f36931n = mo14527a.count();
        this.f36932o = true;
        this.f36824b = null;
        return mo14527a;
    }

    /* renamed from: j */
    public final long m14615j(long j8) {
        if (this.f36932o) {
            return this.f36931n;
        }
        C8804r2 c8804r2 = (C8804r2) this.f36826d;
        C8804r2 c8804r22 = (C8804r2) this.f36827e;
        if (c8804r2 == null || c8804r22 == null) {
            return this.f36931n;
        }
        long m14615j = c8804r2.m14615j(j8);
        return m14615j >= j8 ? m14615j : c8804r22.m14615j(j8) + m14615j;
    }
}
