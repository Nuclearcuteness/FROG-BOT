package p028D1;

import java.nio.ByteBuffer;
import p036E1.C0716a;
import p036E1.C0717b;
import p247c4.C6502k;

/* renamed from: D1.B */
/* loaded from: classes.dex */
public final class C0522B {

    /* renamed from: d */
    public static final ThreadLocal f1873d = new ThreadLocal();

    /* renamed from: a */
    public final int f1874a;

    /* renamed from: b */
    public final C6502k f1875b;

    /* renamed from: c */
    public volatile int f1876c = 0;

    public C0522B(C6502k c6502k, int i8) {
        this.f1875b = c6502k;
        this.f1874a = i8;
    }

    /* renamed from: a */
    public final int m1278a(int i8) {
        C0716a m1279b = m1279b();
        int m1578a = m1279b.m1578a(16);
        if (m1578a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) m1279b.f2508p;
        int i9 = m1578a + m1279b.f2505m;
        return byteBuffer.getInt((i8 * 4) + byteBuffer.getInt(i9) + i9 + 4);
    }

    /* renamed from: b */
    public final C0716a m1279b() {
        ThreadLocal threadLocal = f1873d;
        C0716a c0716a = (C0716a) threadLocal.get();
        if (c0716a == null) {
            c0716a = new C0716a();
            threadLocal.set(c0716a);
        }
        C0717b c0717b = (C0717b) this.f1875b.f26237m;
        int m1578a = c0717b.m1578a(6);
        if (m1578a != 0) {
            int i8 = m1578a + c0717b.f2505m;
            int i9 = (this.f1874a * 4) + ((ByteBuffer) c0717b.f2508p).getInt(i8) + i8 + 4;
            int i10 = ((ByteBuffer) c0717b.f2508p).getInt(i9) + i9;
            ByteBuffer byteBuffer = (ByteBuffer) c0717b.f2508p;
            c0716a.f2508p = byteBuffer;
            if (byteBuffer != null) {
                c0716a.f2505m = i10;
                int i11 = i10 - byteBuffer.getInt(i10);
                c0716a.f2506n = i11;
                c0716a.f2507o = ((ByteBuffer) c0716a.f2508p).getShort(i11);
                return c0716a;
            }
            c0716a.f2505m = 0;
            c0716a.f2506n = 0;
            c0716a.f2507o = 0;
        }
        return c0716a;
    }

    public final String toString() {
        int i8;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C0716a m1279b = m1279b();
        int m1578a = m1279b.m1578a(4);
        sb.append(Integer.toHexString(m1578a != 0 ? ((ByteBuffer) m1279b.f2508p).getInt(m1578a + m1279b.f2505m) : 0));
        sb.append(", codepoints:");
        C0716a m1279b2 = m1279b();
        int m1578a2 = m1279b2.m1578a(16);
        if (m1578a2 != 0) {
            int i9 = m1578a2 + m1279b2.f2505m;
            i8 = ((ByteBuffer) m1279b2.f2508p).getInt(((ByteBuffer) m1279b2.f2508p).getInt(i9) + i9);
        } else {
            i8 = 0;
        }
        for (int i10 = 0; i10 < i8; i10++) {
            sb.append(Integer.toHexString(m1278a(i10)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
