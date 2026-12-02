package p272f4;

import android.database.Cursor;
import android.os.Build;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import p047F3.C1079r;
import p050F6.AbstractC1147p;
import p129P.AbstractC3487a;
import p166T3.C4521v;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p247c4.C6500i;
import p247c4.C6502k;
import p247c4.C6505n;
import p247c4.C6510s;
import p442z0.AbstractC12295c;

/* renamed from: f4.l */
/* loaded from: classes3.dex */
public abstract class AbstractC7183l {

    /* renamed from: a */
    public static final String f28895a;

    static {
        String m7576g = C4521v.m7576g("DiagnosticsWrkr");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f28895a = m7576g;
    }

    /* renamed from: a */
    public static final String m12536a(C6505n c6505n, C6491A c6491a, C6502k c6502k, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n Id \t Class Name\t " + (Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id") + "\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C6510s c6510s = (C6510s) obj;
            C6500i m11351a = c6502k.m11351a(AbstractC3487a.m6309N(c6510s));
            Integer valueOf = m11351a != null ? Integer.valueOf(m11351a.f26235c) : null;
            c6505n.getClass();
            C1079r m2161c = C1079r.m2161c(1, "SELECT name FROM workname WHERE work_spec_id=?");
            String str = c6510s.f26274a;
            m2161c.mo2166h(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c6505n.f26245m;
            workDatabase_Impl.m10812b();
            Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
            try {
                ArrayList arrayList2 = new ArrayList(m19516K.getCount());
                while (m19516K.moveToNext()) {
                    arrayList2.add(m19516K.getString(0));
                }
                m19516K.close();
                m2161c.m2167i();
                String m2306R0 = AbstractC1147p.m2306R0(arrayList2, ",", null, null, 0, null, null, 62);
                String m2306R02 = AbstractC1147p.m2306R0(c6491a.m11271C(str), ",", null, null, 0, null, null, 62);
                StringBuilder m8452w = AbstractC5147m.m8452w("\n", str, "\t ");
                m8452w.append(c6510s.f26276c);
                m8452w.append("\t ");
                m8452w.append(valueOf);
                m8452w.append("\t ");
                m8452w.append(c6510s.f26275b.name());
                m8452w.append("\t ");
                m8452w.append(m2306R0);
                m8452w.append("\t ");
                m8452w.append(m2306R02);
                m8452w.append('\t');
                sb.append(m8452w.toString());
            } catch (Throwable th) {
                m19516K.close();
                m2161c.m2167i();
                throw th;
            }
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
