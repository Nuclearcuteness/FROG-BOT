package p090K3;

import android.database.sqlite.SQLiteProgram;
import p081J3.InterfaceC1905d;
import p195W6.AbstractC5444k;

/* renamed from: K3.h */
/* loaded from: classes.dex */
public class C1991h implements InterfaceC1905d, AutoCloseable {

    /* renamed from: m */
    public final SQLiteProgram f7194m;

    public C1991h(SQLiteProgram sQLiteProgram) {
        AbstractC5444k.m9028h(sQLiteProgram, "delegate");
        this.f7194m = sQLiteProgram;
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: C */
    public final void mo2162C(int i8, long j8) {
        this.f7194m.bindLong(i8, j8);
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: I */
    public final void mo2163I(int i8, byte[] bArr) {
        this.f7194m.bindBlob(i8, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7194m.close();
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: h */
    public final void mo2166h(int i8, String str) {
        AbstractC5444k.m9028h(str, "value");
        this.f7194m.bindString(i8, str);
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: k */
    public final void mo2168k(double d8, int i8) {
        this.f7194m.bindDouble(i8, d8);
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: n */
    public final void mo2169n(int i8) {
        this.f7194m.bindNull(i8);
    }
}
