package p304j$.util;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.stream.InterfaceC8754h2;

/* renamed from: j$.util.v */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8848v implements LongConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f36990a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f36991b;

    public /* synthetic */ C8848v(Consumer consumer, int i8) {
        this.f36990a = i8;
        this.f36991b = consumer;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j8) {
        switch (this.f36990a) {
            case 0:
                this.f36991b.accept(Long.valueOf(j8));
                break;
            default:
                ((InterfaceC8754h2) this.f36991b).accept(j8);
                break;
        }
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f36990a) {
        }
        return AbstractC8385a.m14043d(this, longConsumer);
    }
}
