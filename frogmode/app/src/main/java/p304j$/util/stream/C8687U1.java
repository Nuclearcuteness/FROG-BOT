package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.U1 */
/* loaded from: classes2.dex */
public final class C8687U1 extends AbstractC8731d {

    /* renamed from: h */
    public final AbstractC8808s1 f36724h;

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC8731d abstractC8731d = this.f36826d;
        if (abstractC8731d != null) {
            InterfaceC8653N1 interfaceC8653N1 = (InterfaceC8653N1) ((C8687U1) abstractC8731d).f36828f;
            interfaceC8653N1.mo14465h((InterfaceC8653N1) ((C8687U1) this.f36827e).f36828f);
            this.f36828f = interfaceC8653N1;
        }
        super.onCompletion(countedCompleter);
    }

    public C8687U1(AbstractC8808s1 abstractC8808s1, AbstractC8715a abstractC8715a, Spliterator spliterator) {
        super(abstractC8715a, spliterator);
        this.f36724h = abstractC8808s1;
    }

    public C8687U1(C8687U1 c8687u1, Spliterator spliterator) {
        super(c8687u1, spliterator);
        this.f36724h = c8687u1.f36724h;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public final AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8687U1(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: a */
    public final Object mo14501a() {
        AbstractC8715a abstractC8715a = this.f36823a;
        InterfaceC8653N1 mo14482Y = this.f36724h.mo14482Y();
        abstractC8715a.m14570Q(this.f36824b, mo14482Y);
        return mo14482Y;
    }
}
