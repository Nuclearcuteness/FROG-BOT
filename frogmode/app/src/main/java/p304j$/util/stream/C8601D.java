package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8577k;

/* renamed from: j$.util.stream.D */
/* loaded from: classes2.dex */
public final class C8601D extends AbstractC8621H implements InterfaceC8739e2 {

    /* renamed from: c */
    public static final C8596C f36594c;

    /* renamed from: d */
    public static final C8596C f36595d;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8621H, p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        m14499q(Double.valueOf(d8));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f36635a) {
            return new C8577k(((Double) this.f36636b).doubleValue());
        }
        return null;
    }

    static {
        EnumC8698W2 enumC8698W2 = EnumC8698W2.DOUBLE_VALUE;
        C8577k c8577k = C8577k.f36555c;
        f36594c = new C8596C(true, enumC8698W2, c8577k, new C8781n(11), new C8781n(12));
        f36595d = new C8596C(false, enumC8698W2, c8577k, new C8781n(11), new C8781n(12));
    }
}
