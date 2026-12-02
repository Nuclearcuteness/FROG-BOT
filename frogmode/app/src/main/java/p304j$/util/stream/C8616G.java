package p304j$.util.stream;

import p304j$.util.Optional;

/* renamed from: j$.util.stream.G */
/* loaded from: classes2.dex */
public final class C8616G extends AbstractC8621H {

    /* renamed from: c */
    public static final C8596C f36625c;

    /* renamed from: d */
    public static final C8596C f36626d;

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f36635a) {
            return new Optional(this.f36636b);
        }
        return null;
    }

    static {
        EnumC8698W2 enumC8698W2 = EnumC8698W2.REFERENCE;
        Optional optional = Optional.f36405b;
        f36625c = new C8596C(true, enumC8698W2, optional, new C8781n(17), new C8781n(18));
        f36626d = new C8596C(false, enumC8698W2, optional, new C8781n(17), new C8781n(18));
    }
}
