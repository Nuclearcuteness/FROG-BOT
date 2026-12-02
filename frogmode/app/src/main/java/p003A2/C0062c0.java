package p003A2;

/* renamed from: A2.c0 */
/* loaded from: classes3.dex */
public final class C0062c0 {

    /* renamed from: a */
    public final int f157a;

    /* renamed from: b */
    public final boolean f158b;

    public C0062c0(int i8, boolean z8) {
        this.f157a = i8;
        this.f158b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0062c0.class != obj.getClass()) {
            return false;
        }
        C0062c0 c0062c0 = (C0062c0) obj;
        return this.f157a == c0062c0.f157a && this.f158b == c0062c0.f158b;
    }

    public final int hashCode() {
        return (this.f157a * 31) + (this.f158b ? 1 : 0);
    }
}
