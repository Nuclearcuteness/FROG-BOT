package p058G5;

import android.net.Uri;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p040E5.C0890r;
import p070I0.C1557L0;
import p129P.AbstractC3489c;
import p134P5.AbstractC3556s;
import p172U1.C4642A;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4650E;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4665P;
import p220Z5.HandlerC5847e;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: G5.c */
/* loaded from: classes3.dex */
public final class C1300c {

    /* renamed from: b */
    public Object f4445b;

    /* renamed from: c */
    public Object f4446c;

    /* renamed from: d */
    public Serializable f4447d;

    /* renamed from: h */
    public Serializable f4451h;

    /* renamed from: j */
    public Object f4453j;

    /* renamed from: k */
    public Object f4454k;

    /* renamed from: e */
    public Object f4448e = new C4644B();

    /* renamed from: f */
    public Object f4449f = new C1557L0();

    /* renamed from: g */
    public Object f4450g = Collections.EMPTY_LIST;

    /* renamed from: i */
    public Object f4452i = C8354n0.f35980q;

    /* renamed from: l */
    public Object f4455l = new C4652F();

    /* renamed from: m */
    public Object f4456m = C4658I.f18085d;

    /* renamed from: a */
    public long f4444a = -9223372036854775807L;

    /* renamed from: h */
    public static void m2678h(C1300c c1300c) {
        synchronized (((Set) c1300c.f4456m)) {
            try {
                Iterator it = ((Set) c1300c.f4456m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public static /* bridge */ /* synthetic */ void m2679i(C1300c c1300c) {
        ((SparseIntArray) c1300c.f4449f).clear();
        for (int i8 = 0; i8 < ((ArrayList) c1300c.f4447d).size(); i8++) {
            ((SparseIntArray) c1300c.f4449f).put(((Integer) ((ArrayList) c1300c.f4447d).get(i8)).intValue(), i8);
        }
    }

    /* renamed from: a */
    public C4662M m2680a() {
        C4656H c4656h;
        C1557L0 c1557l0 = (C1557L0) this.f4449f;
        AbstractC3489c.m6426F(((Uri) c1557l0.f5498e) == null || ((UUID) c1557l0.f5497d) != null);
        Uri uri = (Uri) this.f4446c;
        if (uri != null) {
            String str = (String) this.f4447d;
            C1557L0 c1557l02 = (C1557L0) this.f4449f;
            c4656h = new C4656H(uri, str, ((UUID) c1557l02.f5497d) != null ? new C4650E(c1557l02) : null, (C4642A) this.f4453j, (List) this.f4450g, (String) this.f4451h, (AbstractC8318Q) this.f4452i, this.f4444a);
        } else {
            c4656h = null;
        }
        String str2 = (String) this.f4445b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        C4644B c4644b = (C4644B) this.f4448e;
        c4644b.getClass();
        C4648D c4648d = new C4648D(c4644b);
        C4652F c4652f = (C4652F) this.f4455l;
        c4652f.getClass();
        C4654G c4654g = new C4654G(c4652f);
        C4665P c4665p = (C4665P) this.f4454k;
        if (c4665p == null) {
            c4665p = C4665P.f18163K;
        }
        return new C4662M(str3, c4648d, c4656h, c4654g, c4665p, (C4658I) this.f4456m);
    }

    /* renamed from: b */
    public void m2681b(String str) {
        this.f4451h = str;
    }

    /* renamed from: c */
    public void m2682c(String str) {
        str.getClass();
        this.f4445b = str;
    }

    /* renamed from: d */
    public void m2683d() {
        this.f4447d = "application/x-mpegURL";
    }

    /* renamed from: e */
    public void m2684e(List list) {
        this.f4450g = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: f */
    public void m2685f(Uri uri) {
        this.f4446c = uri;
    }

    /* renamed from: g */
    public void m2686g(String str) {
        this.f4446c = str == null ? null : Uri.parse(str);
    }

    /* renamed from: j */
    public void m2687j() {
        m2692o();
        ((ArrayList) this.f4447d).clear();
        ((SparseIntArray) this.f4449f).clear();
        ((C1322y) this.f4450g).evictAll();
        ((ArrayList) this.f4448e).clear();
        ((HandlerC5847e) this.f4452i).removeCallbacks((C1318u) this.f4453j);
        ((ArrayDeque) this.f4451h).clear();
        BasePendingResult basePendingResult = (BasePendingResult) this.f4455l;
        if (basePendingResult != null) {
            basePendingResult.m11610S();
            this.f4455l = null;
        }
        BasePendingResult basePendingResult2 = (BasePendingResult) this.f4454k;
        if (basePendingResult2 != null) {
            basePendingResult2.m11610S();
            this.f4454k = null;
        }
        m2691n();
        m2690m();
    }

    /* renamed from: k */
    public void m2688k() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        AbstractC3556s.m6541b();
        if (this.f4444a != 0 && (basePendingResult = (BasePendingResult) this.f4455l) == null) {
            if (basePendingResult != null) {
                basePendingResult.m11610S();
                this.f4455l = null;
            }
            BasePendingResult basePendingResult3 = (BasePendingResult) this.f4454k;
            if (basePendingResult3 != null) {
                basePendingResult3.m11610S();
                this.f4454k = null;
            }
            C1305h c1305h = (C1305h) this.f4446c;
            c1305h.getClass();
            AbstractC3556s.m6541b();
            if (c1305h.m2776x()) {
                C1306i c1306i = new C1306i(c1305h);
                C1305h.m2753y(c1306i);
                basePendingResult2 = c1306i;
            } else {
                basePendingResult2 = C1305h.m2752s();
            }
            this.f4455l = basePendingResult2;
            basePendingResult2.m11615Y(new C1321x(this, 0));
        }
    }

    /* renamed from: l */
    public long m2689l() {
        C0890r m2757d = ((C1305h) this.f4446c).m2757d();
        if (m2757d == null) {
            return 0L;
        }
        MediaInfo mediaInfo = m2757d.f3208m;
        int i8 = mediaInfo == null ? -1 : mediaInfo.f26649n;
        int i9 = m2757d.f3212q;
        int i10 = m2757d.f3213r;
        int i11 = m2757d.f3219x;
        if (i9 == 1) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return 0L;
                    }
                } else if (i8 != 2) {
                    return 0L;
                }
            }
            if (i11 == 0) {
                return 0L;
            }
        }
        return m2757d.f3209n;
    }

    /* renamed from: m */
    public void m2690m() {
        synchronized (((Set) this.f4456m)) {
            try {
                Iterator it = ((Set) this.f4456m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: n */
    public void m2691n() {
        synchronized (((Set) this.f4456m)) {
            try {
                Iterator it = ((Set) this.f4456m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: o */
    public void m2692o() {
        synchronized (((Set) this.f4456m)) {
            try {
                Iterator it = ((Set) this.f4456m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
