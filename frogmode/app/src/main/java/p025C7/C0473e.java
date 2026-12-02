package p025C7;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import p016B7.AbstractC0387c;
import p136P7.AbstractC3580b;
import p136P7.C3583e;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;

/* renamed from: C7.e */
/* loaded from: classes.dex */
public final class C0473e {

    /* renamed from: a */
    public final String f1656a;

    /* renamed from: b */
    public final long[] f1657b;

    /* renamed from: c */
    public final ArrayList f1658c;

    /* renamed from: d */
    public final ArrayList f1659d;

    /* renamed from: e */
    public boolean f1660e;

    /* renamed from: f */
    public boolean f1661f;

    /* renamed from: g */
    public C0471c f1662g;

    /* renamed from: h */
    public int f1663h;

    /* renamed from: i */
    public long f1664i;

    /* renamed from: j */
    public final /* synthetic */ C0476h f1665j;

    public C0473e(C0476h c0476h, String str) {
        AbstractC5444k.m9028h(str, "key");
        this.f1665j = c0476h;
        this.f1656a = str;
        c0476h.getClass();
        this.f1657b = new long[2];
        this.f1658c = new ArrayList();
        this.f1659d = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i8 = 0; i8 < 2; i8++) {
            sb.append(i8);
            this.f1658c.add(new File(this.f1665j.f1681m, sb.toString()));
            sb.append(".tmp");
            this.f1659d.add(new File(this.f1665j.f1681m, sb.toString()));
            sb.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [C7.d] */
    /* renamed from: a */
    public final C0474f m1189a() {
        byte[] bArr = AbstractC0387c.f1313a;
        if (!this.f1660e) {
            return null;
        }
        C0476h c0476h = this.f1665j;
        if (!c0476h.f1691w && (this.f1662g != null || this.f1661f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.f1657b.clone();
        int i8 = 0;
        for (int i9 = 0; i9 < 2; i9++) {
            try {
                File file = (File) this.f1658c.get(i9);
                AbstractC5444k.m9028h(file, "file");
                C3583e m6632j = AbstractC3580b.m6632j(file);
                if (!c0476h.f1691w) {
                    this.f1663h++;
                    m6632j = new C0472d(m6632j, c0476h, this);
                }
                arrayList.add(m6632j);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    AbstractC0387c.m934d((InterfaceC3575K) obj);
                }
                try {
                    c0476h.m1196B(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new C0474f(this.f1665j, this.f1656a, this.f1664i, arrayList, jArr);
    }
}
