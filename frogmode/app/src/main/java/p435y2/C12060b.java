package p435y2;

import android.net.Uri;
import java.util.ArrayList;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p199X1.AbstractC5619b;

/* renamed from: y2.b */
/* loaded from: classes3.dex */
public final class C12060b {

    /* renamed from: a */
    public final int f50856a;

    /* renamed from: b */
    public final String f50857b;

    /* renamed from: c */
    public final long f50858c;

    /* renamed from: d */
    public final String f50859d;

    /* renamed from: e */
    public final int f50860e;

    /* renamed from: f */
    public final int f50861f;

    /* renamed from: g */
    public final int f50862g;

    /* renamed from: h */
    public final int f50863h;

    /* renamed from: i */
    public final String f50864i;

    /* renamed from: j */
    public final C4711s[] f50865j;

    /* renamed from: k */
    public final int f50866k;

    /* renamed from: l */
    public final String f50867l;

    /* renamed from: m */
    public final String f50868m;

    /* renamed from: n */
    public final ArrayList f50869n;

    /* renamed from: o */
    public final long[] f50870o;

    /* renamed from: p */
    public final long f50871p;

    public C12060b(String str, String str2, int i8, String str3, long j8, String str4, int i9, int i10, int i11, int i12, String str5, C4711s[] c4711sArr, ArrayList arrayList, long[] jArr, long j9) {
        this.f50867l = str;
        this.f50868m = str2;
        this.f50856a = i8;
        this.f50857b = str3;
        this.f50858c = j8;
        this.f50859d = str4;
        this.f50860e = i9;
        this.f50861f = i10;
        this.f50862g = i11;
        this.f50863h = i12;
        this.f50864i = str5;
        this.f50865j = c4711sArr;
        this.f50869n = arrayList;
        this.f50870o = jArr;
        this.f50871p = j9;
        this.f50866k = arrayList.size();
    }

    /* renamed from: a */
    public final Uri m19220a(int i8, int i9) {
        C4711s[] c4711sArr = this.f50865j;
        AbstractC3489c.m6426F(c4711sArr != null);
        ArrayList arrayList = this.f50869n;
        AbstractC3489c.m6426F(arrayList != null);
        AbstractC3489c.m6426F(i9 < arrayList.size());
        String num = Integer.toString(c4711sArr[i8].f18560j);
        String l8 = ((Long) arrayList.get(i9)).toString();
        return AbstractC5619b.m9326F(this.f50867l, this.f50868m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l8).replace("{start_time}", l8));
    }

    /* renamed from: b */
    public final C12060b m19221b(C4711s[] c4711sArr) {
        long[] jArr = this.f50870o;
        return new C12060b(this.f50867l, this.f50868m, this.f50856a, this.f50857b, this.f50858c, this.f50859d, this.f50860e, this.f50861f, this.f50862g, this.f50863h, this.f50864i, c4711sArr, this.f50869n, jArr, this.f50871p);
    }

    /* renamed from: c */
    public final long m19222c(int i8) {
        if (i8 == this.f50866k - 1) {
            return this.f50871p;
        }
        long[] jArr = this.f50870o;
        return jArr[i8 + 1] - jArr[i8];
    }
}
