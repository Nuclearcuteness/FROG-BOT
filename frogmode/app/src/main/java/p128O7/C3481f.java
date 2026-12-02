package p128O7;

import java.io.IOException;
import p034D7.AbstractC0640a;
import p042E7.C0937j;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O7.f */
/* loaded from: classes.dex */
public final class C3481f extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ int f12602e = 0;

    /* renamed from: f */
    public final /* synthetic */ C3483h f12603f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3481f(C3483h c3483h, String str) {
        super(str, true);
        this.f12603f = c3483h;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        switch (this.f12602e) {
            case 0:
                C3483h c3483h = this.f12603f;
                try {
                    if (c3483h.m6292j()) {
                    }
                } catch (IOException e3) {
                    c3483h.m6285c(e3, null);
                    break;
                }
                break;
            default:
                C0937j c0937j = this.f12603f.f12613g;
                AbstractC5444k.m9025e(c0937j);
                c0937j.m2008d();
                break;
        }
        return -1L;
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3481f(C3483h c3483h) {
        super(AbstractC5147m.m8448s(new StringBuilder(), c3483h.f12618l, " writer"), true);
        this.f12603f = c3483h;
    }
}
