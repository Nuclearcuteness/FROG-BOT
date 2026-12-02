package p304j$.time.format;

import java.util.ArrayList;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.LocalDate;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.time.format.p */
/* loaded from: classes2.dex */
public final class C8451p extends C8445j {

    /* renamed from: h */
    public static final LocalDate f36236h = LocalDate.m14100of(2000, 1, 1);

    /* renamed from: g */
    public final LocalDate f36237g;

    @Override // p304j$.time.format.C8445j
    /* renamed from: b */
    public final boolean mo14290b(C8458w c8458w) {
        if (c8458w.f36265c) {
            return super.mo14290b(c8458w);
        }
        return false;
    }

    public C8451p(InterfaceC8490o interfaceC8490o, int i8, int i9, LocalDate localDate, int i10) {
        super(interfaceC8490o, i8, i9, EnumC8434G.NOT_NEGATIVE, i10);
        this.f36237g = localDate;
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: a */
    public final long mo14296a(C8461z c8461z, long j8) {
        long abs = Math.abs(j8);
        LocalDate localDate = this.f36237g;
        long mo14079q = localDate != null ? AbstractC8385a.m14027M(c8461z.f36272a).mo14223r(localDate).mo14079q(this.f36212a) : 0;
        long[] jArr = C8445j.f36211f;
        if (j8 >= mo14079q) {
            long j9 = jArr[this.f36213b];
            if (j8 < mo14079q + j9) {
                return abs % j9;
            }
        }
        return abs % jArr[this.f36214c];
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: c */
    public final int mo14297c(C8458w c8458w, long j8, int i8, int i9) {
        final C8451p c8451p;
        final C8458w c8458w2;
        final long j9;
        final int i10;
        final int i11;
        int i12;
        long j10;
        LocalDate localDate = this.f36237g;
        if (localDate != null) {
            i12 = c8458w.m14332d().mo14223r(localDate).mo14079q(this.f36212a);
            c8451p = this;
            c8458w2 = c8458w;
            j9 = j8;
            i10 = i8;
            i11 = i9;
            Consumer consumer = new Consumer() { // from class: j$.time.format.o
                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                    return Consumer$CC.$default$andThen(this, consumer2);
                }

                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void m14499q(Object obj) {
                    C8451p.this.mo14297c(c8458w2, j9, i10, i11);
                }
            };
            if (c8458w2.f36267e == null) {
                c8458w2.f36267e = new ArrayList();
            }
            c8458w2.f36267e.add(consumer);
        } else {
            c8451p = this;
            c8458w2 = c8458w;
            j9 = j8;
            i10 = i8;
            i11 = i9;
            i12 = 0;
        }
        int i13 = i11 - i10;
        int i14 = c8451p.f36213b;
        if (i13 != i14 || j9 < 0) {
            j10 = j9;
        } else {
            long j11 = C8445j.f36211f[i14];
            long j12 = i12;
            long j13 = j12 - (j12 % j11);
            long j14 = i12 > 0 ? j13 + j9 : j13 - j9;
            j10 = j14 < j12 ? j11 + j14 : j14;
        }
        return c8458w2.m14335g(c8451p.f36212a, j10, i10, i11);
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: d */
    public final C8445j mo14291d() {
        if (this.f36216e == -1) {
            return this;
        }
        return new C8451p(this.f36212a, this.f36213b, this.f36214c, this.f36237g, -1);
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: e */
    public final C8445j mo14292e(int i8) {
        int i9 = this.f36216e + i8;
        return new C8451p(this.f36212a, this.f36213b, this.f36214c, this.f36237g, i9);
    }

    @Override // p304j$.time.format.C8445j
    public final String toString() {
        Object obj = this.f36237g;
        return "ReducedValue(" + this.f36212a + "," + this.f36213b + "," + this.f36214c + "," + (obj != null ? obj : 0) + ")";
    }
}
