package p361p2;

import android.net.Uri;
import java.util.ArrayList;
import p029D2.C0562c;
import p129P.AbstractC3489c;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: p2.f */
/* loaded from: classes3.dex */
public final class C10565f {

    /* renamed from: a */
    public final String f44785a;

    /* renamed from: b */
    public final Uri f44786b;

    /* renamed from: c */
    public final Uri f44787c;

    /* renamed from: d */
    public final long f44788d;

    /* renamed from: e */
    public final long f44789e;

    /* renamed from: f */
    public final long f44790f;

    /* renamed from: g */
    public final long f44791g;

    /* renamed from: h */
    public final ArrayList f44792h;

    /* renamed from: i */
    public final boolean f44793i;

    /* renamed from: j */
    public final long f44794j;

    /* renamed from: k */
    public final long f44795k;

    /* renamed from: l */
    public final AbstractC8318Q f44796l;

    /* renamed from: m */
    public final AbstractC8318Q f44797m;

    /* renamed from: n */
    public final C8354n0 f44798n;

    /* renamed from: o */
    public final boolean f44799o;

    /* renamed from: p */
    public final String f44800p;

    /* renamed from: q */
    public final String f44801q;

    public C10565f(String str, Uri uri, Uri uri2, long j8, long j9, long j10, long j11, ArrayList arrayList, boolean z8, long j12, long j13, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z9, String str2, String str3) {
        AbstractC3489c.m6489z((uri == null || uri2 == null) && !(uri == null && uri2 == null));
        this.f44785a = str;
        this.f44786b = uri;
        this.f44787c = uri2;
        this.f44788d = j8;
        this.f44789e = j9;
        this.f44790f = j10;
        this.f44791g = j11;
        this.f44792h = arrayList;
        this.f44793i = z8;
        this.f44794j = j12;
        this.f44795k = j13;
        this.f44796l = AbstractC8318Q.m13922p(arrayList2);
        this.f44797m = AbstractC8318Q.m13922p(arrayList3);
        this.f44798n = AbstractC8318Q.m13927w(new C0562c(19), arrayList4);
        this.f44799o = z9;
        this.f44800p = str2;
        this.f44801q = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10565f)) {
            return false;
        }
        C10565f c10565f = (C10565f) obj;
        return this.f44788d == c10565f.f44788d && this.f44789e == c10565f.f44789e && this.f44790f == c10565f.f44790f && this.f44791g == c10565f.f44791g && this.f44793i == c10565f.f44793i && this.f44794j == c10565f.f44794j && this.f44795k == c10565f.f44795k && this.f44799o == c10565f.f44799o && Objects.equals(this.f44785a, c10565f.f44785a) && Objects.equals(this.f44786b, c10565f.f44786b) && Objects.equals(this.f44787c, c10565f.f44787c) && Objects.equals(this.f44792h, c10565f.f44792h) && Objects.equals(this.f44796l, c10565f.f44796l) && Objects.equals(this.f44797m, c10565f.f44797m) && Objects.equals(this.f44798n, c10565f.f44798n) && Objects.equals(this.f44800p, c10565f.f44800p) && Objects.equals(this.f44801q, c10565f.f44801q);
    }

    public final int hashCode() {
        Long valueOf = Long.valueOf(this.f44788d);
        Long valueOf2 = Long.valueOf(this.f44789e);
        Long valueOf3 = Long.valueOf(this.f44790f);
        Long valueOf4 = Long.valueOf(this.f44791g);
        Boolean valueOf5 = Boolean.valueOf(this.f44793i);
        Long valueOf6 = Long.valueOf(this.f44794j);
        Long valueOf7 = Long.valueOf(this.f44795k);
        Boolean valueOf8 = Boolean.valueOf(this.f44799o);
        return Objects.hash(this.f44785a, this.f44786b, this.f44787c, valueOf, valueOf2, valueOf3, valueOf4, this.f44792h, valueOf5, valueOf6, valueOf7, this.f44796l, this.f44797m, this.f44798n, valueOf8, this.f44800p, this.f44801q);
    }
}
