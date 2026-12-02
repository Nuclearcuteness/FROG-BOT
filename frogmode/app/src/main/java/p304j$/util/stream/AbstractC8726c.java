package p304j$.util.stream;

/* renamed from: j$.util.stream.c */
/* loaded from: classes2.dex */
public abstract class AbstractC8726c {

    /* renamed from: a */
    public final int f36813a;

    /* renamed from: b */
    public int f36814b;

    /* renamed from: c */
    public int f36815c;

    /* renamed from: d */
    public long[] f36816d;

    public abstract void clear();

    public AbstractC8726c() {
        this.f36813a = 4;
    }

    public AbstractC8726c(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i8);
        }
        this.f36813a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i8 - 1));
    }

    public final long count() {
        int i8 = this.f36815c;
        if (i8 == 0) {
            return this.f36814b;
        }
        return this.f36816d[i8] + this.f36814b;
    }
}
