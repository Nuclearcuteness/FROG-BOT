package p288h2;

import p003A2.C0039H;
import p172U1.AbstractC4706p0;
import p172U1.C4704o0;

/* renamed from: h2.i */
/* loaded from: classes3.dex */
public final class C7548i {

    /* renamed from: a */
    public final String f31061a;

    /* renamed from: b */
    public int f31062b;

    /* renamed from: c */
    public long f31063c;

    /* renamed from: d */
    public final C0039H f31064d;

    /* renamed from: e */
    public boolean f31065e;

    /* renamed from: f */
    public boolean f31066f;

    /* renamed from: g */
    public final /* synthetic */ C7549j f31067g;

    public C7548i(C7549j c7549j, String str, int i8, C0039H c0039h) {
        this.f31067g = c7549j;
        this.f31061a = str;
        this.f31062b = i8;
        this.f31063c = c0039h == null ? -1L : c0039h.f80d;
        if (c0039h == null || !c0039h.m85b()) {
            return;
        }
        this.f31064d = c0039h;
    }

    /* renamed from: a */
    public final boolean m13075a(int i8, C0039H c0039h) {
        if (c0039h == null) {
            return i8 == this.f31062b;
        }
        long j8 = c0039h.f80d;
        C0039H c0039h2 = this.f31064d;
        return c0039h2 == null ? !c0039h.m85b() && j8 == this.f31063c : j8 == c0039h2.f80d && c0039h.f78b == c0039h2.f78b && c0039h.f79c == c0039h2.f79c;
    }

    /* renamed from: b */
    public final boolean m13076b(C7540a c7540a) {
        C0039H c0039h = c7540a.f31032d;
        if (c0039h == null) {
            return this.f31062b != c7540a.f31031c;
        }
        long j8 = this.f31063c;
        if (j8 == -1) {
            return false;
        }
        if (c0039h.f80d > j8) {
            return true;
        }
        C0039H c0039h2 = this.f31064d;
        if (c0039h2 == null) {
            return false;
        }
        AbstractC4706p0 abstractC4706p0 = c7540a.f31030b;
        int mo37b = abstractC4706p0.mo37b(c0039h.f77a);
        int mo37b2 = abstractC4706p0.mo37b(c0039h2.f77a);
        if (c0039h.f80d < c0039h2.f80d || mo37b < mo37b2) {
            return false;
        }
        if (mo37b > mo37b2) {
            return true;
        }
        boolean m85b = c0039h.m85b();
        int i8 = c0039h2.f78b;
        if (!m85b) {
            int i9 = c0039h.f81e;
            return i9 == -1 || i9 > i8;
        }
        int i10 = c0039h.f78b;
        if (i10 > i8) {
            return true;
        }
        if (i10 == i8) {
            return c0039h.f79c > c0039h2.f79c;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r0 != (-1)) goto L13;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13077c(int i8, C0039H c0039h) {
        long j8;
        if (this.f31063c == -1 && i8 == this.f31062b && c0039h != null) {
            C7549j c7549j = this.f31067g;
            C7548i c7548i = (C7548i) c7549j.f31072c.get(c7549j.f31075f);
            if (c7548i != null) {
                j8 = c7548i.f31063c;
            }
            j8 = c7549j.f31076g + 1;
            long j9 = c0039h.f80d;
            if (j9 >= j8) {
                this.f31063c = j9;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.mo42o()) goto L15;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13078d(AbstractC4706p0 abstractC4706p0, AbstractC4706p0 abstractC4706p02) {
        C0039H c0039h;
        int i8 = this.f31062b;
        if (i8 < abstractC4706p0.mo42o()) {
            C7549j c7549j = this.f31067g;
            abstractC4706p0.m7796n(i8, c7549j.f31070a);
            C4704o0 c4704o0 = c7549j.f31070a;
            for (int i9 = c4704o0.f18439n; i9 <= c4704o0.f18440o; i9++) {
                int mo37b = abstractC4706p02.mo37b(abstractC4706p0.mo39l(i9));
                if (mo37b != -1) {
                    i8 = abstractC4706p02.mo38f(mo37b, c7549j.f31071b, false).f18397c;
                    break;
                }
            }
            i8 = -1;
        }
        this.f31062b = i8;
        return i8 != -1 && ((c0039h = this.f31064d) == null || abstractC4706p02.mo37b(c0039h.f77a) != -1);
    }
}
