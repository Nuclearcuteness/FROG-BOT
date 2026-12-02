package p196W7;

/* renamed from: W7.y */
/* loaded from: classes3.dex */
public enum C5572y extends EnumC5462B {
    public C5572y() {
        super("Text", 7);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (abstractC5497T.f22216a == 5) {
            c5514b.m9180v((C5480K) abstractC5497T, false);
            return true;
        }
        if (!abstractC5497T.m9090c()) {
            if (!abstractC5497T.m9091d()) {
                return true;
            }
            c5514b.m9146G();
            c5514b.f22283l = c5514b.f22284m;
            return true;
        }
        c5514b.m9169k(this);
        c5514b.m9146G();
        EnumC5462B enumC5462B = c5514b.f22284m;
        c5514b.f22283l = enumC5462B;
        if (enumC5462B == EnumC5462B.f22171t) {
            c5514b.f22283l = EnumC5462B.f22170s;
        }
        return c5514b.m9149J(abstractC5497T);
    }
}
