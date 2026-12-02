package p009B0;

import java.util.ArrayList;
import java.util.List;
import p008B.C0199J;
import p050F6.C1157z;
import p350o0.C10333c;

/* renamed from: B0.v */
/* loaded from: classes3.dex */
public final class C0305v {

    /* renamed from: a */
    public final long f973a;

    /* renamed from: b */
    public final long f974b;

    /* renamed from: c */
    public final long f975c;

    /* renamed from: d */
    public final boolean f976d;

    /* renamed from: e */
    public final float f977e;

    /* renamed from: f */
    public final long f978f;

    /* renamed from: g */
    public final long f979g;

    /* renamed from: h */
    public final boolean f980h;

    /* renamed from: i */
    public final int f981i;

    /* renamed from: j */
    public final long f982j;

    /* renamed from: k */
    public final List f983k;

    /* renamed from: l */
    public final long f984l;

    /* renamed from: m */
    public C0199J f985m;

    public C0305v(long j8, long j9, long j10, boolean z8, float f8, long j11, long j12, boolean z9, boolean z10, int i8, long j13) {
        this.f973a = j8;
        this.f974b = j9;
        this.f975c = j10;
        this.f976d = z8;
        this.f977e = f8;
        this.f978f = j11;
        this.f979g = j12;
        this.f980h = z9;
        this.f981i = i8;
        this.f982j = j13;
        this.f984l = 0L;
        C0199J c0199j = new C0199J();
        c0199j.f694a = z10;
        c0199j.f695b = z10;
        this.f985m = c0199j;
    }

    /* renamed from: b */
    public static C0305v m694b(C0305v c0305v, long j8, long j9, ArrayList arrayList) {
        C0305v c0305v2 = new C0305v(c0305v.f973a, c0305v.f974b, j8, c0305v.f976d, c0305v.f977e, c0305v.f978f, j9, c0305v.f980h, c0305v.f981i, arrayList, c0305v.f982j, c0305v.f984l);
        c0305v2.f985m = c0305v.f985m;
        return c0305v2;
    }

    /* renamed from: a */
    public final void m695a() {
        C0199J c0199j = this.f985m;
        c0199j.f695b = true;
        c0199j.f694a = true;
    }

    /* renamed from: c */
    public final List m696c() {
        List list = this.f983k;
        return list == null ? C1157z.f3959m : list;
    }

    /* renamed from: d */
    public final long m697d() {
        return this.f973a;
    }

    /* renamed from: e */
    public final long m698e() {
        return this.f975c;
    }

    /* renamed from: f */
    public final boolean m699f() {
        return this.f976d;
    }

    /* renamed from: g */
    public final float m700g() {
        return this.f977e;
    }

    /* renamed from: h */
    public final long m701h() {
        return this.f979g;
    }

    /* renamed from: i */
    public final boolean m702i() {
        return this.f980h;
    }

    /* renamed from: j */
    public final long m703j() {
        return this.f982j;
    }

    /* renamed from: k */
    public final int m704k() {
        return this.f981i;
    }

    /* renamed from: l */
    public final long m705l() {
        return this.f974b;
    }

    /* renamed from: m */
    public final boolean m706m() {
        C0199J c0199j = this.f985m;
        return c0199j.f695b || c0199j.f694a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) C0304u.m693b(this.f973a));
        sb.append(", uptimeMillis=");
        sb.append(this.f974b);
        sb.append(", position=");
        sb.append((Object) C10333c.m16539l(this.f975c));
        sb.append(", pressed=");
        sb.append(this.f976d);
        sb.append(", pressure=");
        sb.append(this.f977e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f978f);
        sb.append(", previousPosition=");
        sb.append((Object) C10333c.m16539l(this.f979g));
        sb.append(", previousPressed=");
        sb.append(this.f980h);
        sb.append(", isConsumed=");
        sb.append(m706m());
        sb.append(", type=");
        int i8 = this.f981i;
        sb.append((Object) (i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", historical=");
        sb.append(m696c());
        sb.append(",scrollDelta=");
        sb.append((Object) C10333c.m16539l(this.f982j));
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ C0305v(long j8, long j9, long j10, float f8, long j11, long j12, boolean z8, boolean z9) {
        this(j8, j9, j10, false, f8, j11, j12, z8, z9, 1, 0L);
    }

    public C0305v(long j8, long j9, long j10, boolean z8, float f8, long j11, long j12, boolean z9, int i8, List list, long j13, long j14) {
        this(j8, j9, j10, z8, f8, j11, j12, z9, false, i8, j13);
        this.f983k = list;
        this.f984l = j14;
    }
}
