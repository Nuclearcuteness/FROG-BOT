package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p442z0.AbstractC12295c;

/* renamed from: androidx.datastore.preferences.protobuf.r */
/* loaded from: classes.dex */
public final class C6162r {

    /* renamed from: c */
    public static final /* synthetic */ int f24739c = 0;

    /* renamed from: a */
    public final C6133c0 f24740a = C6133c0.m10409g();

    /* renamed from: b */
    public boolean f24741b;

    static {
        new C6162r(0);
    }

    public C6162r() {
    }

    /* renamed from: b */
    public static void m10542b(C6150l c6150l, EnumC6173w0 enumC6173w0, int i8, Object obj) {
        if (enumC6173w0 == EnumC6173w0.f24753p) {
            c6150l.m10511m0(i8, 3);
            ((AbstractC6128a) obj).mo10378b(c6150l);
            c6150l.m10511m0(i8, 4);
        }
        c6150l.m10511m0(i8, enumC6173w0.f24757n);
        switch (enumC6173w0.ordinal()) {
            case 0:
                c6150l.m10505g0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c6150l.m10503e0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c6150l.m10515q0(((Long) obj).longValue());
                break;
            case 3:
                c6150l.m10515q0(((Long) obj).longValue());
                break;
            case 4:
                c6150l.m10507i0(((Integer) obj).intValue());
                break;
            case 5:
                c6150l.m10505g0(((Long) obj).longValue());
                break;
            case 6:
                c6150l.m10503e0(((Integer) obj).intValue());
                break;
            case 7:
                c6150l.m10497Y(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C6140g)) {
                    c6150l.m10510l0((String) obj);
                    break;
                } else {
                    c6150l.m10501c0((C6140g) obj);
                    break;
                }
            case 9:
                ((AbstractC6128a) obj).mo10378b(c6150l);
                break;
            case 10:
                AbstractC6128a abstractC6128a = (AbstractC6128a) obj;
                c6150l.getClass();
                c6150l.m10513o0(((AbstractC6174x) abstractC6128a).mo10377a(null));
                abstractC6128a.mo10378b(c6150l);
                break;
            case 11:
                if (!(obj instanceof C6140g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c6150l.m10513o0(length);
                    c6150l.m10498Z(bArr, 0, length);
                    break;
                } else {
                    c6150l.m10501c0((C6140g) obj);
                    break;
                }
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                c6150l.m10513o0(((Integer) obj).intValue());
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                c6150l.m10507i0(((Integer) obj).intValue());
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                c6150l.m10503e0(((Integer) obj).intValue());
                break;
            case AbstractC12295c.f51960e /* 15 */:
                c6150l.m10505g0(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c6150l.m10513o0((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c6150l.m10515q0((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    /* renamed from: a */
    public final void m10543a() {
        if (this.f24741b) {
            return;
        }
        C6133c0 c6133c0 = this.f24740a;
        int size = c6133c0.f24675m.size();
        for (int i8 = 0; i8 < size; i8++) {
            Map.Entry m10412d = c6133c0.m10412d(i8);
            if (m10412d.getValue() instanceof AbstractC6174x) {
                AbstractC6174x abstractC6174x = (AbstractC6174x) m10412d.getValue();
                abstractC6174x.getClass();
                C6125X c6125x = C6125X.f24658c;
                c6125x.getClass();
                c6125x.m10372a(abstractC6174x.getClass()).mo10353e(abstractC6174x);
                abstractC6174x.m10553h();
            }
        }
        if (!c6133c0.f24677o) {
            if (c6133c0.f24675m.size() > 0) {
                c6133c0.m10412d(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c6133c0.m10413e().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c6133c0.f24677o) {
            c6133c0.f24676n = c6133c0.f24676n.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c6133c0.f24676n);
            c6133c0.f24679q = c6133c0.f24679q.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c6133c0.f24679q);
            c6133c0.f24677o = true;
        }
        this.f24741b = true;
    }

    public final Object clone() {
        C6162r c6162r = new C6162r();
        C6133c0 c6133c0 = this.f24740a;
        if (c6133c0.f24675m.size() > 0) {
            Map.Entry m10412d = c6133c0.m10412d(0);
            AbstractC0203L.m524y(m10412d.getKey());
            m10412d.getValue();
            throw null;
        }
        Iterator it = c6133c0.m10413e().iterator();
        if (!it.hasNext()) {
            return c6162r;
        }
        Map.Entry entry = (Map.Entry) it.next();
        AbstractC0203L.m524y(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6162r) {
            return this.f24740a.equals(((C6162r) obj).f24740a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24740a.hashCode();
    }

    public C6162r(int i8) {
        m10543a();
        m10543a();
    }
}
