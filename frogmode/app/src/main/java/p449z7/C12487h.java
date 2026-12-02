package p449z7;

import java.util.concurrent.TimeUnit;
import p195W6.AbstractC5444k;

/* renamed from: z7.h */
/* loaded from: classes.dex */
public final class C12487h {

    /* renamed from: n */
    public static final C12487h f52655n = new C12487h(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* renamed from: o */
    public static final C12487h f52656o;

    /* renamed from: a */
    public final boolean f52657a;

    /* renamed from: b */
    public final boolean f52658b;

    /* renamed from: c */
    public final int f52659c;

    /* renamed from: d */
    public final int f52660d;

    /* renamed from: e */
    public final boolean f52661e;

    /* renamed from: f */
    public final boolean f52662f;

    /* renamed from: g */
    public final boolean f52663g;

    /* renamed from: h */
    public final int f52664h;

    /* renamed from: i */
    public final int f52665i;

    /* renamed from: j */
    public final boolean f52666j;

    /* renamed from: k */
    public final boolean f52667k;

    /* renamed from: l */
    public final boolean f52668l;

    /* renamed from: m */
    public String f52669m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        AbstractC5444k.m9028h(timeUnit, "timeUnit");
        long seconds = timeUnit.toSeconds(Integer.MAX_VALUE);
        f52656o = new C12487h(false, false, -1, -1, false, false, false, seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds, -1, true, false, false, null);
    }

    public C12487h(boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, int i10, int i11, boolean z13, boolean z14, boolean z15, String str) {
        this.f52657a = z8;
        this.f52658b = z9;
        this.f52659c = i8;
        this.f52660d = i9;
        this.f52661e = z10;
        this.f52662f = z11;
        this.f52663g = z12;
        this.f52664h = i10;
        this.f52665i = i11;
        this.f52666j = z13;
        this.f52667k = z14;
        this.f52668l = z15;
        this.f52669m = str;
    }

    public final String toString() {
        String str = this.f52669m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f52657a) {
            sb.append("no-cache, ");
        }
        if (this.f52658b) {
            sb.append("no-store, ");
        }
        int i8 = this.f52659c;
        if (i8 != -1) {
            sb.append("max-age=");
            sb.append(i8);
            sb.append(", ");
        }
        int i9 = this.f52660d;
        if (i9 != -1) {
            sb.append("s-maxage=");
            sb.append(i9);
            sb.append(", ");
        }
        if (this.f52661e) {
            sb.append("private, ");
        }
        if (this.f52662f) {
            sb.append("public, ");
        }
        if (this.f52663g) {
            sb.append("must-revalidate, ");
        }
        int i10 = this.f52664h;
        if (i10 != -1) {
            sb.append("max-stale=");
            sb.append(i10);
            sb.append(", ");
        }
        int i11 = this.f52665i;
        if (i11 != -1) {
            sb.append("min-fresh=");
            sb.append(i11);
            sb.append(", ");
        }
        if (this.f52666j) {
            sb.append("only-if-cached, ");
        }
        if (this.f52667k) {
            sb.append("no-transform, ");
        }
        if (this.f52668l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        this.f52669m = sb2;
        return sb2;
    }
}
