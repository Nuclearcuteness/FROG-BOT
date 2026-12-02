package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8578l;

/* renamed from: j$.util.stream.E */
/* loaded from: classes2.dex */
public final class C8606E extends AbstractC8621H implements InterfaceC8744f2 {

    /* renamed from: c */
    public static final C8596C f36601c;

    /* renamed from: d */
    public static final C8596C f36602d;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8621H, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        m14499q(Integer.valueOf(i8));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f36635a) {
            return new C8578l(((Integer) this.f36636b).intValue());
        }
        return null;
    }

    static {
        EnumC8698W2 enumC8698W2 = EnumC8698W2.INT_VALUE;
        C8578l c8578l = C8578l.f36558c;
        f36601c = new C8596C(true, enumC8698W2, c8578l, new C8781n(13), new C8781n(14));
        f36602d = new C8596C(false, enumC8698W2, c8578l, new C8781n(13), new C8781n(14));
    }
}
