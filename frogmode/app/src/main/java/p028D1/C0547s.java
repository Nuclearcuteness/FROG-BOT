package p028D1;

/* renamed from: D1.s */
/* loaded from: classes3.dex */
public final class C0547s implements InterfaceC0546r {

    /* renamed from: m */
    public final int f1915m;

    /* renamed from: n */
    public int f1916n = -1;

    /* renamed from: o */
    public int f1917o = -1;

    public C0547s(int i8) {
        this.f1915m = i8;
    }

    @Override // p028D1.InterfaceC0546r
    /* renamed from: j */
    public final boolean mo1358j(CharSequence charSequence, int i8, int i9, C0522B c0522b) {
        int i10 = this.f1915m;
        if (i8 > i10 || i10 >= i9) {
            return i9 <= i10;
        }
        this.f1916n = i8;
        this.f1917o = i9;
        return false;
    }

    @Override // p028D1.InterfaceC0546r
    /* renamed from: a */
    public final Object mo1357a() {
        return this;
    }
}
