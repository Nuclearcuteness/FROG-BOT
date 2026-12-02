package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.H */
/* loaded from: classes2.dex */
public abstract class AbstractC8621H implements InterfaceC8600C3 {

    /* renamed from: a */
    public boolean f36635a;

    /* renamed from: b */
    public Object f36636b;

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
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

    @Override // java.util.function.Consumer
    /* renamed from: accept, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m14499q(Object obj) {
        if (this.f36635a) {
            return;
        }
        this.f36635a = true;
        this.f36636b = obj;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return this.f36635a;
    }
}
