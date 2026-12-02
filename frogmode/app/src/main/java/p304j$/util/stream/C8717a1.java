package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.a1 */
/* loaded from: classes2.dex */
public final class C8717a1 extends C8649M2 implements InterfaceC8842z0, InterfaceC8812t0 {
    @Override // p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8602D0 mo14527a() {
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8812t0, p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8842z0 mo14527a() {
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14660u(this, j8, j9);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final /* synthetic */ Object[] mo14492p(IntFunction intFunction) {
        return AbstractC8808s1.m14652m(this, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final /* synthetic */ int mo14493r() {
        return 0;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC8602D0 mo14483b(int i8) {
        mo14483b(i8);
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8597C0, p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8597C0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final /* synthetic */ void mo14491j(Object[] objArr, int i8) {
        AbstractC8808s1.m14654o(this, (Integer[]) objArr, i8);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2, p304j$.util.stream.InterfaceC8597C0
    /* renamed from: d */
    public final void mo14485d(Object obj, int i8) {
        super.mo14485d((int[]) obj, i8);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2, p304j$.util.stream.InterfaceC8597C0
    /* renamed from: f */
    public final void mo14487f(Object obj) {
        super.mo14487f((IntConsumer) obj);
    }

    @Override // p304j$.util.stream.C8649M2, p304j$.util.stream.AbstractC8669Q2, java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    public final InterfaceC8518M spliterator() {
        return super.spliterator();
    }

    @Override // p304j$.util.stream.C8649M2, p304j$.util.stream.AbstractC8669Q2, java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    public final Spliterator spliterator() {
        return super.spliterator();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        clear();
        m14529v(j8);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2, p304j$.util.stream.InterfaceC8597C0
    /* renamed from: e */
    public final Object mo14486e() {
        return (int[]) super.mo14486e();
    }
}
