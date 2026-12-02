package p125O4;

import android.os.SystemClock;
import p297i2.C7776z;

/* renamed from: O4.Y */
/* loaded from: classes3.dex */
public final class C3345Y {

    /* renamed from: a */
    public long f12036a = -9223372036854775807L;

    /* renamed from: b */
    public long f12037b = -9223372036854775807L;

    /* renamed from: c */
    public Object f12038c;

    /* renamed from: a */
    public void m5933a(Exception exc) {
        boolean z8;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f12038c) == null) {
            this.f12038c = exc;
        }
        if (this.f12036a == -9223372036854775807L) {
            synchronized (C7776z.f31809o0) {
                z8 = C7776z.f31811q0 > 0;
            }
            if (!z8) {
                this.f12036a = 200 + elapsedRealtime;
            }
        }
        long j8 = this.f12036a;
        if (j8 == -9223372036854775807L || elapsedRealtime < j8) {
            this.f12037b = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.f12038c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.f12038c;
        this.f12038c = null;
        this.f12036a = -9223372036854775807L;
        this.f12037b = -9223372036854775807L;
        throw exc3;
    }
}
