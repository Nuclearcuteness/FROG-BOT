package p449z7;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import p016B7.AbstractC0387c;
import p136P7.C3567C;
import p136P7.C3588j;
import p195W6.AbstractC5444k;

/* renamed from: z7.v */
/* loaded from: classes3.dex */
public final class C12501v extends AbstractC12474H {

    /* renamed from: c */
    public static final C12468B f52715c;

    /* renamed from: a */
    public final List f52716a;

    /* renamed from: b */
    public final List f52717b;

    static {
        Pattern pattern = C12468B.f52508d;
        f52715c = AbstractC12474H.m19727g("application/x-www-form-urlencoded");
    }

    public C12501v(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC5444k.m9028h(arrayList, "encodedNames");
        AbstractC5444k.m9028h(arrayList2, "encodedValues");
        this.f52716a = AbstractC0387c.m955y(arrayList);
        this.f52717b = AbstractC0387c.m955y(arrayList2);
    }

    @Override // p449z7.AbstractC12474H
    /* renamed from: c */
    public final long mo19720c() {
        return m19766o(null, true);
    }

    @Override // p449z7.AbstractC12474H
    /* renamed from: d */
    public final C12468B mo19721d() {
        return f52715c;
    }

    @Override // p449z7.AbstractC12474H
    /* renamed from: n */
    public final void mo19722n(C3567C c3567c) {
        m19766o(c3567c, false);
    }

    /* renamed from: o */
    public final long m19766o(C3567C c3567c, boolean z8) {
        C3588j c3588j;
        if (z8) {
            c3588j = new C3588j();
        } else {
            AbstractC5444k.m9025e(c3567c);
            c3588j = c3567c.f12938n;
        }
        List list = this.f52716a;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 > 0) {
                c3588j.m6657Z(38);
            }
            c3588j.m6666f0((String) list.get(i8));
            c3588j.m6657Z(61);
            c3588j.m6666f0((String) this.f52717b.get(i8));
        }
        if (!z8) {
            return 0L;
        }
        long j8 = c3588j.f12991n;
        c3588j.m6659b();
        return j8;
    }
}
