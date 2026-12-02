package p304j$.util;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.stream.InterfaceC8754h2;

/* renamed from: j$.util.r */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8584r implements IntConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f36568a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f36569b;

    public /* synthetic */ C8584r(Consumer consumer, int i8) {
        this.f36568a = i8;
        this.f36569b = consumer;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        switch (this.f36568a) {
            case 0:
                this.f36569b.accept(Integer.valueOf(i8));
                break;
            default:
                ((InterfaceC8754h2) this.f36569b).accept(i8);
                break;
        }
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f36568a) {
        }
        return AbstractC8385a.m14042c(this, intConsumer);
    }
}
