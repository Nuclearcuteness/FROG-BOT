package p411v3;

import android.hardware.DataSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.MediaItemInfo;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseIntArray;
import java.util.ArrayList;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.C8354n0;
import p379r2.AbstractC10749a;
import p395t2.AbstractC10980c;

/* renamed from: v3.D */
/* loaded from: classes3.dex */
public final class C11468D {

    /* renamed from: d */
    public static final SparseIntArray f48701d;

    /* renamed from: e */
    public static final SparseIntArray f48702e;

    /* renamed from: f */
    public static final SparseIntArray f48703f;

    /* renamed from: g */
    public static final SparseIntArray f48704g;

    /* renamed from: a */
    public final long f48705a = SystemClock.elapsedRealtime();

    /* renamed from: b */
    public final String f48706b;

    /* renamed from: c */
    public final C11467C f48707c;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f48701d = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f48702e = sparseIntArray2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        f48703f = sparseIntArray3;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        f48704g = sparseIntArray4;
        sparseIntArray.put(1000, 1);
        sparseIntArray.put(1001, 2);
        sparseIntArray.put(2000, 3);
        sparseIntArray.put(2001, 4);
        sparseIntArray.put(2002, 5);
        sparseIntArray.put(2003, 3);
        sparseIntArray.put(2004, 6);
        sparseIntArray.put(2005, 7);
        sparseIntArray.put(2006, 8);
        sparseIntArray.put(2007, 9);
        sparseIntArray.put(2008, 10);
        sparseIntArray.put(3001, 11);
        sparseIntArray.put(3002, 12);
        sparseIntArray.put(3003, 13);
        sparseIntArray.put(4001, 14);
        sparseIntArray.put(4002, 15);
        sparseIntArray.put(4003, 16);
        sparseIntArray.put(5001, 17);
        sparseIntArray.put(6001, 18);
        sparseIntArray.put(7001, 19);
        sparseIntArray.put(7002, 2);
        sparseIntArray2.put(-1, 0);
        sparseIntArray2.put(2, 131072);
        sparseIntArray2.put(1, 65536);
        sparseIntArray2.put(6, 393216);
        sparseIntArray3.put(-1, 0);
        sparseIntArray3.put(2, 268435456);
        sparseIntArray3.put(1, 134217728);
        sparseIntArray4.put(-1, 0);
        sparseIntArray4.put(1, 4194304);
        sparseIntArray4.put(3, 12582912);
        sparseIntArray4.put(2, 8388608);
        sparseIntArray4.put(10, 16777216);
        sparseIntArray4.put(6, 29360128);
        sparseIntArray4.put(7, 33554432);
    }

    public C11468D(C11467C c11467c, String str) {
        this.f48707c = c11467c;
        this.f48706b = str;
    }

    /* renamed from: b */
    public static long m18693b(String str) {
        long j8 = AbstractC4668T.m7737l(str) ? 4L : 0L;
        if (AbstractC4668T.m7741p(str)) {
            j8 |= 2;
        }
        return AbstractC4668T.m7739n(str) ? j8 | 1 : j8;
    }

    /* renamed from: c */
    public static ArrayList m18694c(C8354n0 c8354n0) {
        MediaItemInfo build;
        int pack;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c8354n0.f35982p; i8++) {
            C11479O c11479o = (C11479O) c8354n0.get(i8);
            MediaItemInfo.Builder m17223g = AbstractC10749a.m17223g();
            m17223g.setClipDurationMillis(AbstractC5617G.m9307m0(c11479o.f48754a));
            String str = c11479o.f48758e;
            if (str != null) {
                m17223g.addCodecName(str);
            }
            String str2 = c11479o.f48757d;
            if (str2 != null) {
                m17223g.addCodecName(str2);
            }
            C4711s c4711s = c11479o.f48756c;
            if (c4711s != null) {
                String str3 = c4711s.f18563m;
                if (str3 != null) {
                    m17223g.setContainerMimeType(str3);
                }
                String str4 = c4711s.f18564n;
                if (str4 != null) {
                    m17223g.addSampleMimeType(str4);
                    m17223g.addDataType(m18693b(str4));
                }
                float f8 = c4711s.f18575y;
                if (f8 != -1.0f) {
                    m17223g.setVideoFrameRate(f8);
                }
                int i9 = c4711s.f18571u;
                if (i9 == -1) {
                    i9 = -1;
                }
                int i10 = c4711s.f18572v;
                if (i10 == -1) {
                    i10 = -1;
                }
                m17223g.setVideoSize(new Size(i9, i10));
                C4689h c4689h = c4711s.f18538D;
                if (c4689h != null) {
                    pack = DataSpace.pack(f48702e.get(c4689h.f18347a, 0), f48704g.get(c4689h.f18349c, 0), f48703f.get(c4689h.f18348b, 0));
                    m17223g.setVideoDataSpace(pack);
                }
            }
            C4711s c4711s2 = c11479o.f48755b;
            if (c4711s2 != null) {
                String str5 = c4711s2.f18564n;
                if (str5 != null) {
                    m17223g.addSampleMimeType(str5);
                    m17223g.addDataType(m18693b(str5));
                }
                int i11 = c4711s2.f18540F;
                if (i11 != -1) {
                    m17223g.setAudioChannelCount(i11);
                }
                int i12 = c4711s2.f18541G;
                if (i12 != -1) {
                    m17223g.setAudioSampleRateHz(i12);
                }
            }
            build = m17223g.build();
            arrayList.add(build);
        }
        return arrayList;
    }

    /* renamed from: d */
    public static MediaItemInfo m18695d(C11480P c11480p) {
        MediaItemInfo build;
        int pack;
        MediaItemInfo.Builder m17223g = AbstractC10749a.m17223g();
        long j8 = c11480p.f48759a;
        if (j8 != -9223372036854775807L) {
            m17223g.setDurationMillis(j8);
        }
        String str = c11480p.f48765g;
        if (str != null) {
            m17223g.addSampleMimeType(str);
            m17223g.addDataType(m18693b(str));
        }
        String str2 = c11480p.f48772n;
        if (str2 != null) {
            m17223g.addSampleMimeType(str2);
            m17223g.addDataType(m18693b(str2));
        }
        int i8 = c11480p.f48762d;
        if (i8 != -1) {
            m17223g.setAudioChannelCount(i8);
        }
        int i9 = c11480p.f48763e;
        if (i9 != -2147483647) {
            m17223g.setAudioSampleRateHz(i9);
        }
        String str3 = c11480p.f48764f;
        if (str3 != null) {
            m17223g.addCodecName(str3);
        }
        String str4 = c11480p.f48771m;
        if (str4 != null) {
            m17223g.addCodecName(str4);
        }
        m17223g.setVideoSampleCount(c11480p.f48770l);
        int i10 = c11480p.f48769k;
        if (i10 == -1) {
            i10 = -1;
        }
        int i11 = c11480p.f48768j;
        m17223g.setVideoSize(new Size(i10, i11 != -1 ? i11 : -1));
        C4689h c4689h = c11480p.f48767i;
        if (c4689h != null) {
            pack = DataSpace.pack(f48702e.get(c4689h.f18347a, 0), f48704g.get(c4689h.f18349c, 0), f48703f.get(c4689h.f18348b, 0));
            m17223g.setVideoDataSpace(pack);
        }
        build = m17223g.build();
        return build;
    }

    /* renamed from: a */
    public final EditingEndedEvent.Builder m18696a(int i8) {
        EditingEndedEvent.Builder timeSinceCreatedMillis;
        EditingEndedEvent.Builder exporterName;
        timeSinceCreatedMillis = AbstractC10749a.m17218b(i8).setTimeSinceCreatedMillis(SystemClock.elapsedRealtime() - this.f48705a);
        exporterName = timeSinceCreatedMillis.setExporterName("androidx.media3:media3-transformer:1.8.1");
        String str = this.f48706b;
        if (str != null) {
            exporterName.setMuxerName(str);
        }
        return exporterName;
    }

    /* renamed from: e */
    public final void m18697e(int i8) {
        EditingEndedEvent build;
        EditingSession editingSession;
        EditingEndedEvent.Builder m18696a = m18696a(2);
        if (i8 != -1) {
            m18696a.setFinalProgressPercent(i8);
        }
        build = m18696a.build();
        C11467C c11467c = this.f48707c;
        if (!c11467c.f48700n && (editingSession = c11467c.f48699m) != null) {
            editingSession.reportEditingEndedEvent(build);
            c11467c.f48700n = true;
        }
        try {
            AbstractC10980c.m17937s(c11467c);
        } catch (Exception e3) {
            AbstractC5622e.m9358e("EditingMetricsCollector", "error while closing the metrics reporter", e3);
        }
    }
}
