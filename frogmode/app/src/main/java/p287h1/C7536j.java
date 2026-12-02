package p287h1;

/* renamed from: h1.j */
/* loaded from: classes.dex */
public final class C7536j extends AbstractC7533g {

    /* renamed from: t */
    public final /* synthetic */ C7537k f31024t;

    public C7536j(C7537k c7537k) {
        this.f31024t = c7537k;
    }

    @Override // p287h1.AbstractC7533g
    /* renamed from: g */
    public final String mo13046g() {
        C7534h c7534h = (C7534h) this.f31024t.f31025m.get();
        if (c7534h == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c7534h.f31020a + "]";
    }
}
