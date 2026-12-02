package p236b2;

import java.io.File;
import p159S4.AbstractC4069E1;

/* renamed from: b2.k */
/* loaded from: classes3.dex */
public abstract class AbstractC6325k implements Comparable {

    /* renamed from: m */
    public final String f25546m;

    /* renamed from: n */
    public final long f25547n;

    /* renamed from: o */
    public final long f25548o;

    /* renamed from: p */
    public final boolean f25549p;

    /* renamed from: q */
    public final File f25550q;

    /* renamed from: r */
    public final long f25551r;

    public AbstractC6325k(String str, long j8, long j9, long j10, File file) {
        this.f25546m = str;
        this.f25547n = j8;
        this.f25548o = j9;
        this.f25549p = file != null;
        this.f25550q = file;
        this.f25551r = j10;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC6325k abstractC6325k) {
        String str = abstractC6325k.f25546m;
        String str2 = this.f25546m;
        if (!str2.equals(str)) {
            return str2.compareTo(abstractC6325k.f25546m);
        }
        long j8 = this.f25547n - abstractC6325k.f25547n;
        if (j8 == 0) {
            return 0;
        }
        return j8 < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.f25547n);
        sb.append(", ");
        return AbstractC4069E1.m7230p(this.f25548o, "]", sb);
    }
}
