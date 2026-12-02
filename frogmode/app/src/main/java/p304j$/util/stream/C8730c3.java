package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.c3 */
/* loaded from: classes2.dex */
public final class C8730c3 extends AbstractC8735d3 implements Consumer {

    /* renamed from: b */
    public final Object[] f36821b;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public C8730c3(int i8) {
        this.f36821b = new Object[i8];
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i8 = this.f36832a;
        this.f36832a = i8 + 1;
        this.f36821b[i8] = obj;
    }
}
