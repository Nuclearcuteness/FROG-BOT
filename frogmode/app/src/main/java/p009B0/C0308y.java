package p009B0;

import java.util.ArrayList;
import java.util.List;
import p271f3.AbstractC7166j;
import p350o0.C10333c;
import p395t2.AbstractC10980c;

/* renamed from: B0.y */
/* loaded from: classes3.dex */
public final class C0308y {

    /* renamed from: a */
    public final long f991a;

    /* renamed from: b */
    public final long f992b;

    /* renamed from: c */
    public final long f993c;

    /* renamed from: d */
    public final long f994d;

    /* renamed from: e */
    public final boolean f995e;

    /* renamed from: f */
    public final float f996f;

    /* renamed from: g */
    public final int f997g;

    /* renamed from: h */
    public final boolean f998h;

    /* renamed from: i */
    public final ArrayList f999i;

    /* renamed from: j */
    public final long f1000j;

    /* renamed from: k */
    public final long f1001k;

    public C0308y(long j8, long j9, long j10, long j11, boolean z8, float f8, int i8, boolean z9, ArrayList arrayList, long j12, long j13) {
        this.f991a = j8;
        this.f992b = j9;
        this.f993c = j10;
        this.f994d = j11;
        this.f995e = z8;
        this.f996f = f8;
        this.f997g = i8;
        this.f998h = z9;
        this.f999i = arrayList;
        this.f1000j = j12;
        this.f1001k = j13;
    }

    /* renamed from: a */
    public final boolean m748a() {
        return this.f998h;
    }

    /* renamed from: b */
    public final boolean m749b() {
        return this.f995e;
    }

    /* renamed from: c */
    public final List m750c() {
        return this.f999i;
    }

    /* renamed from: d */
    public final long m751d() {
        return this.f991a;
    }

    /* renamed from: e */
    public final long m752e() {
        return this.f1001k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0308y)) {
            return false;
        }
        C0308y c0308y = (C0308y) obj;
        return C0304u.m692a(this.f991a, c0308y.f991a) && this.f992b == c0308y.f992b && C10333c.m16530c(this.f993c, c0308y.f993c) && C10333c.m16530c(this.f994d, c0308y.f994d) && this.f995e == c0308y.f995e && Float.compare(this.f996f, c0308y.f996f) == 0 && this.f997g == c0308y.f997g && this.f998h == c0308y.f998h && this.f999i.equals(c0308y.f999i) && C10333c.m16530c(this.f1000j, c0308y.f1000j) && C10333c.m16530c(this.f1001k, c0308y.f1001k);
    }

    /* renamed from: f */
    public final long m753f() {
        return this.f994d;
    }

    /* renamed from: g */
    public final long m754g() {
        return this.f993c;
    }

    /* renamed from: h */
    public final float m755h() {
        return this.f996f;
    }

    public final int hashCode() {
        long j8 = this.f991a;
        long j9 = this.f992b;
        return AbstractC7166j.m12518l(this.f1001k) + ((AbstractC7166j.m12518l(this.f1000j) + ((this.f999i.hashCode() + ((((AbstractC10980c.m17928j(this.f996f, (((AbstractC7166j.m12518l(this.f994d) + ((AbstractC7166j.m12518l(this.f993c) + (((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31)) * 31)) * 31) + (this.f995e ? 1231 : 1237)) * 31, 31) + this.f997g) * 31) + (this.f998h ? 1231 : 1237)) * 31)) * 31)) * 31);
    }

    /* renamed from: i */
    public final long m756i() {
        return this.f1000j;
    }

    /* renamed from: j */
    public final int m757j() {
        return this.f997g;
    }

    /* renamed from: k */
    public final long m758k() {
        return this.f992b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) C0304u.m693b(this.f991a));
        sb.append(", uptime=");
        sb.append(this.f992b);
        sb.append(", positionOnScreen=");
        sb.append((Object) C10333c.m16539l(this.f993c));
        sb.append(", position=");
        sb.append((Object) C10333c.m16539l(this.f994d));
        sb.append(", down=");
        sb.append(this.f995e);
        sb.append(", pressure=");
        sb.append(this.f996f);
        sb.append(", type=");
        int i8 = this.f997g;
        sb.append((Object) (i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", activeHover=");
        sb.append(this.f998h);
        sb.append(", historical=");
        sb.append(this.f999i);
        sb.append(", scrollDelta=");
        sb.append((Object) C10333c.m16539l(this.f1000j));
        sb.append(", originalEventPosition=");
        sb.append((Object) C10333c.m16539l(this.f1001k));
        sb.append(')');
        return sb.toString();
    }
}
