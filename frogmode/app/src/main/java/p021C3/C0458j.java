package p021C3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import p304j$.util.Objects;

/* renamed from: C3.j */
/* loaded from: classes.dex */
public final class C0458j {

    /* renamed from: a */
    public final int f1601a;

    /* renamed from: b */
    public final int f1602b;

    /* renamed from: c */
    public final long f1603c;

    /* renamed from: d */
    public final long f1604d;

    public C0458j(int i8, int i9, long j8, long j9) {
        this.f1601a = i8;
        this.f1602b = i9;
        this.f1603c = j8;
        this.f1604d = j9;
    }

    /* renamed from: a */
    public static C0458j m1158a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C0458j c0458j = new C0458j(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c0458j;
        } finally {
        }
    }

    /* renamed from: b */
    public final void m1159b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f1601a);
            dataOutputStream.writeInt(this.f1602b);
            dataOutputStream.writeLong(this.f1603c);
            dataOutputStream.writeLong(this.f1604d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C0458j)) {
            C0458j c0458j = (C0458j) obj;
            if (this.f1602b == c0458j.f1602b && this.f1603c == c0458j.f1603c && this.f1601a == c0458j.f1601a && this.f1604d == c0458j.f1604d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1602b), Long.valueOf(this.f1603c), Integer.valueOf(this.f1601a), Long.valueOf(this.f1604d));
    }
}
