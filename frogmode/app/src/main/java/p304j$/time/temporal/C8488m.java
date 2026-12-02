package p304j$.time.temporal;

/* renamed from: j$.time.temporal.m */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8488m implements InterfaceC8487l {

    /* renamed from: a */
    public final /* synthetic */ int f36330a;

    /* renamed from: b */
    public final /* synthetic */ int f36331b;

    public /* synthetic */ C8488m(int i8, int i9) {
        this.f36330a = i9;
        this.f36331b = i8;
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        switch (this.f36330a) {
            case 0:
                int mo14079q = temporal.mo14079q(EnumC8476a.DAY_OF_WEEK);
                int i8 = this.f36331b;
                if (mo14079q == i8) {
                    return temporal;
                }
                return temporal.mo14090e(mo14079q - i8 >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            default:
                int mo14079q2 = temporal.mo14079q(EnumC8476a.DAY_OF_WEEK);
                int i9 = this.f36331b;
                if (mo14079q2 == i9) {
                    return temporal;
                }
                return temporal.mo14092o(i9 - mo14079q2 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }
    }
}
