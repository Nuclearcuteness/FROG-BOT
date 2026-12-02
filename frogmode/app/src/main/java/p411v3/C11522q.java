package p411v3;

import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import p125O4.C3273F2;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p199X1.AbstractC5622e;
import p241b7.AbstractC6437i;
import p300i5.C8213r2;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p379r2.AbstractC10773y;
import p379r2.C10757i;
import p379r2.C10762n;
import p379r2.C10768t;
import p379r2.C10770v;

/* renamed from: v3.q */
/* loaded from: classes3.dex */
public final class C11522q {

    /* renamed from: a */
    public final Context f49066a;

    /* renamed from: b */
    public final C11472H f49067b;

    /* renamed from: c */
    public final int f49068c;

    /* renamed from: d */
    public final C10757i f49069d;

    public C11522q(Context context) {
        this.f49066a = context.getApplicationContext();
        this.f49067b = new C11472H();
        this.f49068c = -2000;
        this.f49069d = C10757i.f45752b;
    }

    /* renamed from: b */
    public static C11478N m18803b(C4711s c4711s, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String c4711s2 = c4711s.toString();
        String str2 = c4711s.f18564n;
        str2.getClass();
        return C11478N.m18734c(illegalArgumentException, 3003, new C8213r2(c4711s2, null, AbstractC4668T.m7741p(str2), true));
    }

    /* renamed from: a */
    public C11520p m18804a(MediaFormat mediaFormat, C4711s c4711s, Surface surface, boolean z8, LogSessionId logSessionId) {
        int i8 = 0;
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        c4711s.f18564n.getClass();
        try {
            ArrayList arrayList = new ArrayList(AbstractC10773y.m17332f(this.f49069d, c4711s, false, false));
            Collections.sort(arrayList, new C3273F2(2, new C10768t(i8, c4711s)));
            if (arrayList.isEmpty()) {
                throw m18803b(c4711s, "No decoders for format");
            }
            if (z8) {
                ArrayList arrayList2 = new ArrayList();
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    C10762n c10762n = (C10762n) arrayList.get(i9);
                    if (!c10762n.f45760g) {
                        arrayList2.add(c10762n);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31 && ((C10762n) arrayList.get(0)).f45756c.equals("video/dolby-vision")) {
                mediaFormat.setInteger("color-transfer-request", 7);
            }
            if (i10 >= 35 && logSessionId != null) {
                AbstractC6437i.m11024N(mediaFormat, logSessionId);
            }
            ArrayList arrayList3 = new ArrayList();
            Context context = this.f49066a;
            for (C10762n c10762n2 : arrayList.subList(0, 1)) {
                mediaFormat.setString("mime", c10762n2.f45756c);
                try {
                    C11520p c11520p = new C11520p(context, c4711s, mediaFormat, c10762n2.f45754a, true, surface);
                    c11520p.m18794c();
                    this.f49067b.getClass();
                    return c11520p;
                } catch (C11478N e3) {
                    arrayList3.add(e3);
                }
            }
            throw ((C11478N) arrayList3.get(0));
        } catch (C10770v e8) {
            AbstractC5622e.m9358e("DefaultDecoderFactory", "Error querying decoders", e8);
            throw m18803b(c4711s, "Querying codecs failed");
        }
    }

    public C11522q(C11522q c11522q) {
        this.f49066a = c11522q.f49066a;
        this.f49067b = c11522q.f49067b;
        this.f49068c = c11522q.f49068c;
        this.f49069d = c11522q.f49069d;
    }
}
