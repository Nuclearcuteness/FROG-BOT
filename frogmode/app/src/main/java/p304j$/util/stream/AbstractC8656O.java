package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.Spliterator;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.O */
/* loaded from: classes2.dex */
public abstract class AbstractC8656O implements InterfaceC8595B3, InterfaceC8600C3 {

    /* renamed from: a */
    public final boolean f36684a;

    public /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    public /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    public /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final /* synthetic */ void mo14467m(long j8) {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    public AbstractC8656O(boolean z8) {
        this.f36684a = z8;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: d */
    public final int mo14449d() {
        if (this.f36684a) {
            return 0;
        }
        return EnumC8693V2.f36750r;
    }

    /* renamed from: e */
    public final void m14525e(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        if (this.f36684a) {
            new C8661P(abstractC8715a, spliterator, this).invoke();
        } else {
            new C8666Q(abstractC8715a, spliterator, abstractC8715a.m14571R(this)).invoke();
        }
    }
}
