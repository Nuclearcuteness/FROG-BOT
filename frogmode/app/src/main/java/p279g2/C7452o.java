package p279g2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import p003A2.C0039H;
import p129P.AbstractC3489c;
import p172U1.C4672X;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: g2.o */
/* loaded from: classes3.dex */
public final class C7452o extends C4672X {

    /* renamed from: A */
    public final C0039H f30703A;

    /* renamed from: B */
    public final boolean f30704B;

    /* renamed from: v */
    public final int f30705v;

    /* renamed from: w */
    public final String f30706w;

    /* renamed from: x */
    public final int f30707x;

    /* renamed from: y */
    public final C4711s f30708y;

    /* renamed from: z */
    public final int f30709z;

    public C7452o(int i8, Exception exc, int i9) {
        this(i8, exc, i9, null, -1, null, 4, null, false);
    }

    @Override // p172U1.C4672X
    /* renamed from: a */
    public final boolean mo7748a(C4672X c4672x) {
        if (!super.mo7748a(c4672x)) {
            return false;
        }
        String str = AbstractC5617G.f22445a;
        C7452o c7452o = (C7452o) c4672x;
        return this.f30705v == c7452o.f30705v && Objects.equals(this.f30706w, c7452o.f30706w) && this.f30707x == c7452o.f30707x && Objects.equals(this.f30708y, c7452o.f30708y) && this.f30709z == c7452o.f30709z && Objects.equals(this.f30703A, c7452o.f30703A) && this.f30704B == c7452o.f30704B;
    }

    /* renamed from: c */
    public final C7452o m12962c(C0039H c0039h) {
        String message = getMessage();
        String str = AbstractC5617G.f22445a;
        return new C7452o(message, getCause(), this.f18252m, this.f30705v, this.f30706w, this.f30707x, this.f30708y, this.f30709z, c0039h, this.f18253n, this.f30704B);
    }

    public C7452o(String str, Throwable th, int i8, int i9, String str2, int i10, C4711s c4711s, int i11, C0039H c0039h, long j8, boolean z8) {
        super(str, th, i8, Bundle.EMPTY, j8);
        AbstractC3489c.m6489z(!z8 || i9 == 1);
        AbstractC3489c.m6489z(th != null || i9 == 3);
        this.f30705v = i9;
        this.f30706w = str2;
        this.f30707x = i10;
        this.f30708y = c4711s;
        this.f30709z = i11;
        this.f30703A = c0039h;
        this.f30704B = z8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7452o(int i8, Exception exc, int i9, String str, int i10, C4711s c4711s, int i11, C0039H c0039h, boolean z8) {
        this(TextUtils.isEmpty(null) ? r0 : AbstractC5147m.m8442m(r0, ": null"), exc, i9, i8, r5, r6, r7, i11, c0039h, SystemClock.elapsedRealtime(), z8);
        String str2;
        int i12;
        C4711s c4711s2;
        String str3;
        if (i8 == 0) {
            str2 = str;
            i12 = i10;
            c4711s2 = c4711s;
            str3 = "Source error";
        } else if (i8 != 1) {
            if (i8 != 3) {
                str3 = "Unexpected runtime error";
            } else {
                str3 = "Remote error";
            }
            str2 = str;
            i12 = i10;
            c4711s2 = c4711s;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i12 = i10;
            sb.append(i12);
            sb.append(", format=");
            c4711s2 = c4711s;
            sb.append(c4711s2);
            sb.append(", format_supported=");
            sb.append(AbstractC5617G.m9259D(i11));
            str3 = sb.toString();
        }
    }
}
