package p209Y2;

import java.util.Collections;
import java.util.List;
import p159S4.AbstractC4069E1;
import p199X1.C5642y;

/* renamed from: Y2.a */
/* loaded from: classes3.dex */
public final class C5740a extends AbstractC5741b {

    /* renamed from: a */
    public final /* synthetic */ int f22748a;

    /* renamed from: b */
    public final long f22749b;

    /* renamed from: c */
    public final long f22750c;

    public C5740a(int i8, long j8, long j9) {
        this.f22748a = i8;
        switch (i8) {
            case 2:
                this.f22749b = j8;
                this.f22750c = j9;
                break;
            default:
                this.f22749b = j9;
                this.f22750c = j8;
                break;
        }
    }

    /* renamed from: d */
    public static long m9546d(long j8, C5642y c5642y) {
        long m9396B = c5642y.m9396B();
        if ((128 & m9396B) != 0) {
            return 8589934591L & ((((m9396B & 1) << 32) | c5642y.m9398D()) + j8);
        }
        return -9223372036854775807L;
    }

    @Override // p209Y2.AbstractC5741b
    public final String toString() {
        switch (this.f22748a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.f22749b);
                sb.append(", identifier= ");
                return AbstractC4069E1.m7230p(this.f22750c, " }", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
                sb2.append(this.f22749b);
                sb2.append(", programSplicePlaybackPositionUs= ");
                return AbstractC4069E1.m7230p(this.f22750c, " }", sb2);
            default:
                StringBuilder sb3 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb3.append(this.f22749b);
                sb3.append(", playbackPositionUs= ");
                return AbstractC4069E1.m7230p(this.f22750c, " }", sb3);
        }
    }

    public C5740a(long j8, long j9, List list) {
        this.f22748a = 1;
        this.f22749b = j8;
        this.f22750c = j9;
        Collections.unmodifiableList(list);
    }
}
