package p304j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.stream.InterfaceC8754h2;

/* renamed from: j$.util.n */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8580n implements DoubleConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f36564a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f36565b;

    public /* synthetic */ C8580n(Consumer consumer, int i8) {
        this.f36564a = i8;
        this.f36565b = consumer;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d8) {
        switch (this.f36564a) {
            case 0:
                this.f36565b.accept(Double.valueOf(d8));
                break;
            default:
                ((InterfaceC8754h2) this.f36565b).accept(d8);
                break;
        }
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f36564a) {
        }
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }
}
