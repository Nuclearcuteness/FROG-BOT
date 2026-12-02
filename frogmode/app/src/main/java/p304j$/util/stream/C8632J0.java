package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.J0 */
/* loaded from: classes2.dex */
public class C8632J0 extends AbstractC8731d {

    /* renamed from: h */
    public final AbstractC8715a f36659h;

    /* renamed from: i */
    public final LongFunction f36660i;

    /* renamed from: j */
    public final BinaryOperator f36661j;

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC8731d abstractC8731d = this.f36826d;
        if (abstractC8731d != null) {
            this.f36828f = (InterfaceC8602D0) this.f36661j.apply((InterfaceC8602D0) ((C8632J0) abstractC8731d).f36828f, (InterfaceC8602D0) ((C8632J0) this.f36827e).f36828f);
        }
        super.onCompletion(countedCompleter);
    }

    public C8632J0(AbstractC8715a abstractC8715a, Spliterator spliterator, LongFunction longFunction, BinaryOperator binaryOperator) {
        super(abstractC8715a, spliterator);
        this.f36659h = abstractC8715a;
        this.f36660i = longFunction;
        this.f36661j = binaryOperator;
    }

    public C8632J0(C8632J0 c8632j0, Spliterator spliterator) {
        super(c8632j0, spliterator);
        this.f36659h = c8632j0.f36659h;
        this.f36660i = c8632j0.f36660i;
        this.f36661j = c8632j0.f36661j;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8632J0(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final InterfaceC8602D0 mo14501a() {
        InterfaceC8822v0 interfaceC8822v0 = (InterfaceC8822v0) this.f36660i.apply(this.f36659h.m14567F(this.f36824b));
        this.f36659h.m14570Q(this.f36824b, interfaceC8822v0);
        return interfaceC8822v0.mo14527a();
    }
}
