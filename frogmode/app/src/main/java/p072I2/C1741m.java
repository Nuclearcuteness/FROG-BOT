package p072I2;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p003A2.C0061c;
import p003A2.C0095t;
import p026D.C0482E;
import p080J2.C1901a;
import p085J7.AbstractC1957d;
import p089K2.C1977b;
import p098L2.C2790a;
import p107M2.C2999a;
import p115N2.C3168b;
import p123O2.C3241b;
import p194W5.C5429g;
import p199X1.C5615E;
import p226a3.C5906d;
import p237b3.C6341d;
import p246c3.C6479i;
import p246c3.C6482l;
import p255d3.C6827d;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p362p3.C10583D;
import p362p3.C10587a;
import p362p3.C10589c;
import p362p3.C10590d;
import p362p3.C10612z;
import p371q3.C10696d;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: I2.m */
/* loaded from: classes3.dex */
public final class C1741m implements InterfaceC1746r {

    /* renamed from: q */
    public static final int[] f6228q = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* renamed from: r */
    public static final C11272S f6229r = new C11272S(new C0061c(8));

    /* renamed from: s */
    public static final C11272S f6230s = new C11272S(new C0061c(9));

    /* renamed from: m */
    public C8354n0 f6231m;

    /* renamed from: p */
    public int f6234p;

    /* renamed from: o */
    public C5429g f6233o = new C5429g(15);

    /* renamed from: n */
    public boolean f6232n = true;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m3826a(int i8, ArrayList arrayList) {
        switch (i8) {
            case 0:
                arrayList.add(new C10587a());
                break;
            case 1:
                arrayList.add(new C10589c());
                break;
            case 2:
                arrayList.add(new C10590d());
                break;
            case 3:
                arrayList.add(new C1901a());
                break;
            case 4:
                InterfaceC1743o m18502I = f6229r.m18502I(0);
                if (m18502I == null) {
                    arrayList.add(new C3168b());
                    break;
                } else {
                    arrayList.add(m18502I);
                    break;
                }
            case 5:
                arrayList.add(new C3241b());
                break;
            case 6:
                arrayList.add(new C5906d(this.f6233o, this.f6232n ? 0 : 2));
                break;
            case 7:
                arrayList.add(new C6341d());
                break;
            case 8:
                arrayList.add(new C6479i(this.f6233o, this.f6232n ? 0 : 32));
                arrayList.add(new C6482l(this.f6233o, (this.f6232n ? 0 : 16) | 0));
                break;
            case 9:
                arrayList.add(new C6827d());
                break;
            case 10:
                arrayList.add(new C10612z());
                break;
            case 11:
                if (this.f6231m == null) {
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    this.f6231m = C8354n0.f35980q;
                }
                arrayList.add(new C10583D(1, !this.f6232n ? 1 : 0, this.f6233o, new C5615E(0L), new C0482E(0, 7, this.f6231m)));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C10696d c10696d = new C10696d();
                c10696d.f45568c = 0;
                c10696d.f45569d = -1L;
                c10696d.f45571f = -1;
                c10696d.f45572g = -1L;
                arrayList.add(c10696d);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                arrayList.add(new C0095t(this.f6234p));
                break;
            case AbstractC12295c.f51960e /* 15 */:
                InterfaceC1743o m18502I2 = f6230s.m18502I(new Object[0]);
                if (m18502I2 != null) {
                    arrayList.add(m18502I2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new C1977b(!this.f6232n ? 1 : 0, this.f6233o));
                break;
            case 17:
                arrayList.add(new C2999a(1));
                break;
            case 18:
                arrayList.add(new C2790a(2));
                break;
            case 19:
                arrayList.add(new C2999a(0));
                break;
            case 20:
                if ((0 & 2) == 0 && (0 & 4) == 0) {
                    arrayList.add(new C2790a(1));
                    break;
                }
                break;
            case 21:
                arrayList.add(new C2790a(0));
                break;
        }
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: b */
    public final InterfaceC1746r mo182b() {
        synchronized (this) {
        }
        return this;
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: e */
    public final InterfaceC1746r mo185e(C5429g c5429g) {
        synchronized (this) {
            this.f6233o = c5429g;
        }
        return this;
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: k */
    public final InterfaceC1746r mo191k(boolean z8) {
        synchronized (this) {
            this.f6232n = z8;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001c, B:9:0x0024, B:11:0x002b, B:12:0x002e, B:15:0x0036, B:18:0x003c, B:21:0x0042, B:23:0x0045, B:27:0x004a), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001c, B:9:0x0024, B:11:0x002b, B:12:0x002e, B:15:0x0036, B:18:0x003c, B:21:0x0042, B:23:0x0045, B:27:0x004a), top: B:2:0x0001 }] */
    @Override // p072I2.InterfaceC1746r
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized InterfaceC1743o[] mo192m(Uri uri, Map map) {
        ArrayList arrayList;
        String str;
        int m4040A;
        int m4041B;
        int i8;
        try {
            int[] iArr = f6228q;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
                m4040A = AbstractC1957d.m4040A(str);
                if (m4040A != -1) {
                    m3826a(m4040A, arrayList);
                }
                m4041B = AbstractC1957d.m4041B(uri);
                if (m4041B != -1 && m4041B != m4040A) {
                    m3826a(m4041B, arrayList);
                }
                for (i8 = 0; i8 < 21; i8++) {
                    int i9 = iArr[i8];
                    if (i9 != m4040A && i9 != m4041B) {
                        m3826a(i9, arrayList);
                    }
                }
            }
            str = null;
            m4040A = AbstractC1957d.m4040A(str);
            if (m4040A != -1) {
            }
            m4041B = AbstractC1957d.m4041B(uri);
            if (m4041B != -1) {
                m3826a(m4041B, arrayList);
            }
            while (i8 < 21) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return (InterfaceC1743o[]) arrayList.toArray(new InterfaceC1743o[0]);
    }
}
