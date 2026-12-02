package p205X7;

import p187V7.AbstractC5065q;

/* renamed from: X7.s */
/* loaded from: classes3.dex */
public final class C5696s extends AbstractC5697t {

    /* renamed from: a */
    public final Class f22609a;

    /* renamed from: b */
    public final String f22610b;

    public C5696s(Class cls, String str) {
        this.f22609a = cls;
        this.f22610b = "::".concat(str);
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return 1;
    }

    @Override // p205X7.AbstractC5697t
    /* renamed from: i */
    public final boolean mo9486i(AbstractC5065q abstractC5065q) {
        return this.f22609a.isInstance(abstractC5065q);
    }

    public final String toString() {
        return this.f22610b;
    }
}
