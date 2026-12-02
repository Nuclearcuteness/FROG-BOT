package p310j4;

import android.os.StatFs;
import java.io.File;
import p129P.AbstractC3487a;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p136P7.C3601w;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;

/* renamed from: j4.a */
/* loaded from: classes.dex */
public final class C8931a {

    /* renamed from: a */
    public C3565A f37423a;

    /* renamed from: f */
    public long f37428f;

    /* renamed from: b */
    public final C3601w f37424b = AbstractC3594p.f13007a;

    /* renamed from: c */
    public double f37425c = 0.02d;

    /* renamed from: d */
    public final long f37426d = 10485760;

    /* renamed from: e */
    public final long f37427e = 262144000;

    /* renamed from: g */
    public final ExecutorC10362d f37429g = AbstractC7655P.f31476b;

    /* renamed from: a */
    public final C8938h m14890a() {
        long j8;
        C3565A c3565a = this.f37423a;
        if (c3565a == null) {
            throw new IllegalStateException("directory == null");
        }
        if (this.f37425c > 0.0d) {
            try {
                File m6553e = c3565a.m6553e();
                m6553e.mkdir();
                StatFs statFs = new StatFs(m6553e.getAbsolutePath());
                j8 = AbstractC3487a.m6303G((long) (this.f37425c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f37426d, this.f37427e);
            } catch (Exception unused) {
                j8 = this.f37426d;
            }
        } else {
            j8 = this.f37428f;
        }
        return new C8938h(j8, this.f37424b, c3565a, this.f37429g);
    }
}
