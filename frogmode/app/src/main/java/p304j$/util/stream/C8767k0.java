package p304j$.util.stream;

import java.util.function.Supplier;

/* renamed from: j$.util.stream.k0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8767k0 implements Supplier {

    /* renamed from: a */
    public final /* synthetic */ int f36870a;

    /* renamed from: b */
    public final /* synthetic */ EnumC8797q0 f36871b;

    public /* synthetic */ C8767k0(EnumC8797q0 enumC8797q0, int i8) {
        this.f36870a = i8;
        this.f36871b = enumC8797q0;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f36870a) {
            case 0:
                return new C8782n0(this.f36871b);
            case 1:
                return new C8777m0(this.f36871b);
            default:
                return new C8787o0(this.f36871b);
        }
    }
}
