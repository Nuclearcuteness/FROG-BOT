package p050F6;

/* renamed from: F6.J */
/* loaded from: classes3.dex */
public final class C1128J extends AbstractC1133b {

    /* renamed from: o */
    public int f3922o;

    /* renamed from: p */
    public int f3923p;

    /* renamed from: q */
    public final /* synthetic */ C1129K f3924q;

    public C1128J(C1129K c1129k) {
        this.f3924q = c1129k;
        this.f3922o = c1129k.f3928p;
        this.f3923p = c1129k.f3927o;
    }

    @Override // p050F6.AbstractC1133b
    /* renamed from: a */
    public final void mo2238a() {
        int i8 = this.f3922o;
        if (i8 == 0) {
            this.f3937m = 2;
            return;
        }
        C1129K c1129k = this.f3924q;
        Object[] objArr = c1129k.f3925m;
        int i9 = this.f3923p;
        this.f3938n = objArr[i9];
        this.f3937m = 1;
        this.f3923p = (i9 + 1) % c1129k.f3926n;
        this.f3922o = i8 - 1;
    }
}
